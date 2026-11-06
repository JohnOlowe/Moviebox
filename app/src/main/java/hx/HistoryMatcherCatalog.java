package hx;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/** Fast suggestions and shared candidate metadata; never used as exhaustive exact-match proof. */
final class HistoryMatcherCatalog {
    static final class SearchResult {
        final List<DownloadHistoryManager.CandidateSubject> candidates;
        final boolean validResponse, cached;
        final String message;
        SearchResult(List<DownloadHistoryManager.CandidateSubject> candidates, boolean validResponse, boolean cached) {
            this(candidates, validResponse, cached, "");
        }
        SearchResult(List<DownloadHistoryManager.CandidateSubject> candidates, boolean validResponse, boolean cached, String message) {
            this.candidates = Collections.unmodifiableList(candidates); this.validResponse = validResponse; this.cached = cached;
            this.message = message;
        }
    }
    private static final class Details {
        DownloadHistoryManager.CandidateSubject subject;
        HistoryCatalogQualities qualities = HistoryCatalogQualities.EMPTY;
        String detailRaw, resourceRaw;
    }
    private static final HistoryMatcherCache<SearchResult> SEARCH = new HistoryMatcherCache<SearchResult>(64, 180000L);
    private static final HistoryMatcherCache<Details> DETAILS = new HistoryMatcherCache<Details>(128, 300000L);

    private static final java.util.concurrent.atomic.AtomicInteger INTERACTIVE = new java.util.concurrent.atomic.AtomicInteger();
    static void beginInteractive() { INTERACTIVE.incrementAndGet(); DownloadHistoryManager.pauseBackgroundCatalogWork(); }
    static void endInteractive() { if (INTERACTIVE.decrementAndGet() < 0) INTERACTIVE.set(0); }
    static boolean interactive() { return INTERACTIVE.get() > 0; }

    private HistoryMatcherCatalog() {}
    private static String key(String sid) { return HistoryMatcherRequests.namespace() + "|" + sid; }

    static SearchResult search(String query, int type, String fallback, HistoryMatcherRequests.Operation operation, boolean refresh) {
        String clean = query == null ? "" : query.trim();
        if (clean.isEmpty() || operation.isCancelled()) return new SearchResult(new ArrayList<DownloadHistoryManager.CandidateSubject>(), false, false);
        String key = key("search:" + type + ":" + clean.toLowerCase(Locale.ROOT) + ":" + (fallback == null ? "" : fallback));
        if (refresh) SEARCH.invalidate(key);
        SearchResult cached = SEARCH.get(key);
        if (cached != null) return copy(cached, true);
        HistoryMatcherRequests.Budget budget = new HistoryMatcherRequests.Budget(operation, 45000L);
        List<DownloadHistoryManager.CandidateSubject> out = new ArrayList<DownloadHistoryManager.CandidateSubject>();
        HashSet<String> ids = new HashSet<String>();
        boolean valid = false;
        List<String> queries = new ArrayList<String>(); queries.add(clean);
        if (fallback != null && !fallback.trim().isEmpty() && !fallback.equalsIgnoreCase(clean)) queries.add(fallback.trim());
        String simplified = DownloadHistoryManager.simplifySearchQuery(clean);
        if (!simplified.isEmpty() && !queries.contains(simplified)) queries.add(simplified);
        for (String keyword : queries) {
            for (int api = 0; api < 3 && budget.remainingMillis() > 0; api++) {
                String route = api == 0 ? "Search v2" : api == 1 ? "Search v1" : "Search suggestions";
                String raw = api == 2 ? HistoryMatcherRequests.suggest(keyword, budget)
                        : HistoryMatcherRequests.search(keyword, type, api == 0, budget);
                if (operation.isCancelled()) return new SearchResult(new ArrayList<DownloadHistoryManager.CandidateSubject>(), false, false);
                if (validResponse(raw)) {
                    int before = out.size();
                    DownloadHistoryManager.parseSearchResponseInto(raw, out, ids);
                    boolean recognized = out.size() > before || searchEnvelope(raw) || HistoryMatchPolicy.pageState(raw) >= 0;
                    valid |= recognized;
                    if (!recognized) budget.failure(route, "unrecognized catalog response");
                } else if (raw != null) {
                    budget.failure(route, responseProblem(raw));
                }
                if (!out.isEmpty()) break;
            }
            if (!out.isEmpty() || budget.remainingMillis() <= 0) break;
        }
        // Reuse observed normal-search data only as suggestions, never as exhaustive proof.
        String message = valid ? "" : budget.failureMessage();
        boolean recent = false;
        if (out.isEmpty() && !valid && !operation.isCancelled()) {
            out.addAll(DownloadHistoryManager.recentSearchCandidates(clean, type));
            recent = !out.isEmpty();
            if (recent) message = "recent normal-search results · live refresh unavailable";
        }
        SearchResult result = new SearchResult(out, valid, false, message);
        if (!operation.isCancelled() && !recent && !out.isEmpty()) SEARCH.put(key, result);
        return copy(result, false);
    }

    private static SearchResult copy(SearchResult source, boolean cached) {
        List<DownloadHistoryManager.CandidateSubject> candidates = new ArrayList<DownloadHistoryManager.CandidateSubject>();
        for (DownloadHistoryManager.CandidateSubject c : source.candidates) {
            DownloadHistoryManager.CandidateSubject item = c.copy();
            apply(item, DETAILS.get(key(item.subjectId)));
            candidates.add(item);
        }
        return new SearchResult(candidates, source.validResponse, cached, source.message);
    }

    static void enrich(final DownloadHistoryManager.CandidateSubject candidate, boolean refresh) {
        if (candidate == null || candidate.subjectId.isEmpty()) return;
        final String key = key(candidate.subjectId);
        if (refresh) DETAILS.invalidate(key);
        Details result = DETAILS.getOrLoad(key, new Callable<Details>() {
            @Override public Details call() {
                HistoryMatcherRequests.Budget budget = new HistoryMatcherRequests.Budget(new HistoryMatcherRequests.Operation(), 14000L);
                Details details = new Details();
                String raw = HistoryMatcherRequests.metadata(candidate.subjectId, candidate.subjectType, false, budget);
                if (validResponse(raw)) {
                    try {
                        JSONObject root = new JSONObject(raw);
                        JSONObject data = root.optJSONObject("data"); if (data == null) data = root;
                        JSONObject subject = data.optJSONObject("subject"); if (subject == null) subject = data;
                        String sid = subject.optString("subjectId", data.optString("subjectId", candidate.subjectId));
                        if (candidate.subjectId.equals(sid)) {
                            details.detailRaw = raw;
                            if (!subject.has("subjectId")) subject.put("subjectId", sid);
                            details.subject = DownloadHistoryManager.parseCandidateFromSubjectJson(subject);
                            details.qualities = HistoryCatalogQualities.parse(raw, sid);
                            DownloadResourceMetadata.observeSubject(raw, sid);
                        }
                    } catch (Exception ignored) {}
                }
                // Detail responses may declare a movie's sole resolution without its file size.
                // In that case query the matching resource endpoint and merge its exact size; a
                // resolution-only label is not enough for the History Size / Catalog Sizes comparison.
                int type = details.subject != null && details.subject.subjectTypeKnown ? details.subject.subjectType : candidate.subjectType;
                boolean needsMovieSizes = type == 1 && details.qualities.hasMissingSizes();
                if ((details.qualities.isEmpty() || needsMovieSizes) && budget.remainingMillis() > 0) {
                    raw = HistoryMatcherRequests.metadata(candidate.subjectId, type, true, budget);
                    if (validResponse(raw)) {
                        details.resourceRaw = sanitizeResources(raw, candidate.subjectId, type);
                        details.qualities = details.qualities.merge(HistoryCatalogQualities.parse(details.resourceRaw, candidate.subjectId));
                    }
                }
                return details.subject != null || !details.qualities.isEmpty() ? details : null;
            }
        });
        apply(candidate, result);
    }

    static HistoryCatalogQualities available(DownloadHistoryManager.CandidateSubject candidate) {
        apply(candidate, DETAILS.get(key(candidate.subjectId)));
        return candidate.catalogQualities;
    }

    /** Reuse complete, quality-specific identities; a size-only choice is not a native resource. */
    static HistoryResources.Page cachedMovieResources(String sid, int quality) {
        Details details = DETAILS.get(key(sid));
        if (details == null) return null;
        for (String raw : new String[]{details.detailRaw, details.resourceRaw}) {
            HistoryResources.Page page = HistoryResources.parse(raw, sid);
            if (page.valid && HistoryResources.choose(page.resources, sid, 0, 0, quality, false) != null) return page;
        }
        return null;
    }

    private static void apply(DownloadHistoryManager.CandidateSubject candidate, Details details) {
        if (details == null) return;
        synchronized (candidate) {
            DownloadHistoryManager.CandidateSubject other = details.subject;
            if (other != null && candidate.subjectId.equals(other.subjectId)) {
                if (candidate.description.isEmpty()) candidate.description = other.description;
                if (candidate.releaseDate.isEmpty()) candidate.releaseDate = other.releaseDate;
                if (candidate.genre.isEmpty()) candidate.genre = other.genre;
                if (candidate.imdbRate.isEmpty()) candidate.imdbRate = other.imdbRate;
                if (candidate.durationSeconds <= 0) candidate.durationSeconds = other.durationSeconds;
                if (candidate.totalEpisodes <= 0) candidate.totalEpisodes = other.totalEpisodes;
                if (candidate.trailerUrl.isEmpty()) candidate.trailerUrl = other.trailerUrl;
                if (candidate.coverUrl.isEmpty()) candidate.coverUrl = other.coverUrl;
                if (candidate.thumbnailUrl.isEmpty()) candidate.thumbnailUrl = other.thumbnailUrl;
                if (other.subjectTypeKnown) { candidate.subjectType = other.subjectType; candidate.subjectTypeKnown = true; }
                for (String url : other.pictureUrls) if (!candidate.pictureUrls.contains(url)) candidate.pictureUrls.add(url);
            }
            candidate.setQualities(details.qualities);
            candidate.detailsLoaded = true;
        }
    }

    private static boolean searchEnvelope(String raw) {
        try {
            JSONObject root = new JSONObject(raw), data = root.optJSONObject("data");
            if (data == null) data = root;
            return data.optJSONArray("results") != null || data.optJSONArray("items") != null
                    || data.optJSONArray("subjects") != null || data.has("accurateSubject");
        } catch (Exception e) { return false; }
    }

    private static boolean validResponse(String raw) {
        if (raw == null || raw.isEmpty()) return false;
        try { JSONObject root = new JSONObject(raw); return !root.has("code") || "0".equals(root.optString("code", "")); }
        catch (Exception e) { return false; }
    }

    private static String responseProblem(String raw) {
        try {
            String code = new JSONObject(raw).optString("code", "");
            return code.matches("[A-Za-z0-9_-]{1,24}") ? "catalog error " + code : "invalid catalog response";
        } catch (Exception e) { return "invalid catalog response"; }
    }

    private static String sanitizeResources(String raw, String sid, int type) {
        try {
            JSONObject root = new JSONObject(raw), data = root.optJSONObject("data");
            if (data == null) return raw;
            if (!sid.equals(data.optString("subjectId", sid))) return null;
            DownloadResourceMetadata.rewriteResources(data, sid, 0, type == 2 ? 1 : 0, type == 2 ? 1 : 0,
                    new DownloadResourceMetadata.Routes() {
                        @Override public long knownLength(String s, int se, int ep, int q) { return DashServer.knownLength(s, se, ep, q); }
                        @Override public String url(String s, int se, int ep, int q, long size, String origin) { return origin; }
                    });
            return root.toString();
        } catch (Exception e) { return null; }
    }

    static void clear() { SEARCH.clear(); DETAILS.clear(); }
}
