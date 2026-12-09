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
        boolean catalogEmpty;
    }
    private static final HistoryMatcherCache<SearchResult> SEARCH = new HistoryMatcherCache<SearchResult>(64, 180000L);
    private static final HistoryMatcherCache<Details> DETAILS = new HistoryMatcherCache<Details>(128, 300000L);

    private static final java.util.concurrent.atomic.AtomicInteger INTERACTIVE = new java.util.concurrent.atomic.AtomicInteger();
    static void beginInteractive() { INTERACTIVE.incrementAndGet(); DownloadHistoryManager.pauseBackgroundCatalogWork(); }
    static void endInteractive() { if (INTERACTIVE.decrementAndGet() < 0) INTERACTIVE.set(0); }
    static boolean interactive() { return INTERACTIVE.get() > 0; }

    private HistoryMatcherCatalog() {}
    private static String key(String sid) { return HistoryMatcherRequests.namespace() + "|" + sid; }

    private static final java.util.regex.Pattern TRAILING_QUERY_YEAR =
            java.util.regex.Pattern.compile("^(.*?)\\s*[\\(\\[]?(19\\d{2}|20\\d{2})[\\)\\]]?\\s*$");

    static SearchResult search(String query, int type, String fallback, HistoryMatcherRequests.Operation operation, boolean refresh) {
        return search(query, type, type, fallback, operation, refresh);
    }

    static SearchResult search(String query, int type, int preferredSubjectType, String fallback,
            HistoryMatcherRequests.Operation operation, boolean refresh) {
        String clean = query == null ? "" : query.trim();
        if (clean.isEmpty() || operation.isCancelled()) return new SearchResult(new ArrayList<DownloadHistoryManager.CandidateSubject>(), false, false);
        String key = key("search:" + type + ":" + preferredSubjectType + ":" + clean.toLowerCase(Locale.ROOT) + ":" + (fallback == null ? "" : fallback));
        if (refresh) SEARCH.invalidate(key);
        SearchResult cached = SEARCH.get(key);
        if (cached != null) return copy(cached, true);
        HistoryMatcherRequests.Budget budget = new HistoryMatcherRequests.Budget(operation, 45000L);
        List<DownloadHistoryManager.CandidateSubject> out = new ArrayList<DownloadHistoryManager.CandidateSubject>();
        HashSet<String> ids = new HashSet<String>();
        boolean valid = false;

        int queryYear = 0;
        String yearStrippedTitle = "";
        java.util.regex.Matcher ym = TRAILING_QUERY_YEAR.matcher(clean);
        if (ym.matches()) {
            String baseCandidate = ym.group(1) != null ? ym.group(1).trim() : "";
            if (baseCandidate.length() >= 2) {
                yearStrippedTitle = baseCandidate;
                try { queryYear = Integer.parseInt(ym.group(2)); } catch (NumberFormatException ignored) {}
            }
        }

        List<String> queries = new ArrayList<String>(); queries.add(clean);
        if (!yearStrippedTitle.isEmpty() && !containsIgnoreCase(queries, yearStrippedTitle)) {
            queries.add(yearStrippedTitle);
        }
        if (fallback != null && !fallback.trim().isEmpty() && !containsIgnoreCase(queries, fallback.trim())) {
            queries.add(fallback.trim());
        }
        String simplified = DownloadHistoryManager.simplifySearchQuery(clean);
        if (!simplified.isEmpty() && !containsIgnoreCase(queries, simplified)) queries.add(simplified);

        for (String keyword : queries) {
            for (int api = 0; api < 3 && budget.remainingMillis() > 0; api++) {
                String route = api == 0 ? "Search v2" : api == 1 ? "Search v1" : "Search suggestions";
                String raw = api == 2 ? HistoryMatcherRequests.suggest(keyword, budget)
                        : HistoryMatcherRequests.search(keyword, type, api == 0, 1, budget);
                if (operation.isCancelled()) return new SearchResult(new ArrayList<DownloadHistoryManager.CandidateSubject>(), false, false);
                boolean truncatedFirstPage = false;
                if (validResponse(raw)) {
                    int before = out.size();
                    DownloadHistoryManager.parseSearchResponseInto(raw, out, ids);
                    boolean recognized = out.size() > before || searchEnvelope(raw) || HistoryMatchPolicy.pageState(raw) >= 0;
                    valid |= recognized;
                    if (!recognized) budget.failure(route, "unrecognized catalog response");
                    truncatedFirstPage = (api == 0 || api == 1) && hasExplicitMorePages(raw);
                } else if (raw != null) {
                    budget.failure(route, responseProblem(raw));
                }

                // When Search v2/v1 explicitly truncates a multi-hit title (e.g. "Countdown" where
                // group[0].showMore == true and the 1968 NASA film sits on page 2), fetch follow-up pages.
                if (truncatedFirstPage && budget.remainingMillis() > 0) {
                    for (int page = 2; page <= 3 && budget.remainingMillis() > 0; page++) {
                        String pageRaw = HistoryMatcherRequests.search(keyword, type, api == 0, page, budget);
                        if (operation.isCancelled()) return new SearchResult(new ArrayList<DownloadHistoryManager.CandidateSubject>(), false, false);
                        if (!validResponse(pageRaw)) break;
                        int beforePage = out.size();
                        DownloadHistoryManager.parseSearchResponseInto(pageRaw, out, ids);
                        if (out.size() == beforePage || !hasExplicitMorePages(pageRaw)) break;
                    }
                    // Also supplement truncated Search v2 with Search v1 page 1 (perPage=20) when needed
                    if (api == 0 && budget.remainingMillis() > 0) {
                        int targetType = preferredSubjectType > 0 ? preferredSubjectType : type;
                        String v1Raw = HistoryMatcherRequests.search(keyword, targetType, false, 1, budget);
                        if (operation.isCancelled()) return new SearchResult(new ArrayList<DownloadHistoryManager.CandidateSubject>(), false, false);
                        if (validResponse(v1Raw)) {
                            DownloadHistoryManager.parseSearchResponseInto(v1Raw, out, ids);
                        }
                    }
                }

                if (!out.isEmpty()) break;
            }
            if (!out.isEmpty()) {
                // If user typed a year (e.g. "Countdown 1967") and the raw query missed a ±1 year match,
                // keep going so the stripped title ("Countdown") also runs!
                if (queryYear > 0 && keyword.equalsIgnoreCase(clean)
                        && !hasNearYearMatch(out, yearStrippedTitle, queryYear)) {
                    continue;
                }
                break;
            }
            if (budget.remainingMillis() <= 0) break;
        }

        rankCandidates(out, clean, yearStrippedTitle, queryYear, preferredSubjectType);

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

    private static boolean containsIgnoreCase(List<String> list, String value) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equalsIgnoreCase(value)) return true;
        }
        return false;
    }

    private static boolean hasExplicitMorePages(String raw) {
        try {
            JSONObject root = new JSONObject(raw);
            JSONObject data = root.optJSONObject("data");
            if (data == null) data = root;
            org.json.JSONArray groups = data.optJSONArray("results");
            if (groups != null) {
                for (int i = 0; i < groups.length(); i++) {
                    JSONObject g = groups.optJSONObject(i);
                    if (g != null && Boolean.TRUE.equals(g.opt("showMore"))) {
                        org.json.JSONArray subs = g.optJSONArray("subjects");
                        String tab = g.optString("moreTabId", "");
                        if ((subs != null && subs.length() >= 10) || "MovieTV".equalsIgnoreCase(tab)) {
                            return true;
                        }
                    }
                }
            }
            JSONObject pager = data.optJSONObject("pager");
            if (pager != null) {
                if (Boolean.TRUE.equals(pager.opt("hasMore"))) return true;
                String next = pager.optString("nextPage", "");
                if (!next.isEmpty() && !"1".equals(next) && !"0".equals(next)) {
                    org.json.JSONArray items = data.optJSONArray("items");
                    if (items != null && items.length() >= 10) return true;
                }
            }
        } catch (Exception ignored) {}
        return false;
    }

    private static boolean hasNearYearMatch(
            List<DownloadHistoryManager.CandidateSubject> list,
            String baseTitle,
            int queryYear) {
        String normBase = HistoryMatchPolicy.normalize(baseTitle);
        for (int i = 0; i < list.size(); i++) {
            DownloadHistoryManager.CandidateSubject c = list.get(i);
            if (c == null) continue;
            int cy = parseYearInt(c.getYear());
            if (cy > 0 && Math.abs(cy - queryYear) <= 1) {
                if (normBase.isEmpty() || normBase.equals(HistoryMatchPolicy.normalize(c.title))) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int parseYearInt(String yearStr) {
        if (yearStr == null || yearStr.length() != 4) return 0;
        try { return Integer.parseInt(yearStr); } catch (NumberFormatException e) { return 0; }
    }

    private static void rankCandidates(
            List<DownloadHistoryManager.CandidateSubject> list,
            String rawQuery,
            String yearStrippedTitle,
            final int queryYear,
            final int preferredSubjectType) {
        if (list == null || list.size() <= 1) return;
        final String normRaw = HistoryMatchPolicy.normalize(rawQuery);
        final String normBase = !yearStrippedTitle.isEmpty()
                ? HistoryMatchPolicy.normalize(yearStrippedTitle)
                : normRaw;
        Collections.sort(list, new java.util.Comparator<DownloadHistoryManager.CandidateSubject>() {
            @Override
            public int compare(DownloadHistoryManager.CandidateSubject a, DownloadHistoryManager.CandidateSubject b) {
                return candidatePriority(a) - candidatePriority(b);
            }

            private int candidatePriority(DownloadHistoryManager.CandidateSubject c) {
                if (c == null) return 99;
                String normTitle = HistoryMatchPolicy.normalize(c.title);
                boolean exactTitle = (!normBase.isEmpty() && normBase.equals(normTitle))
                        || (!normRaw.isEmpty() && normRaw.equals(normTitle));
                int cy = parseYearInt(c.getYear());
                boolean typeMatches = preferredSubjectType > 0
                        && c.subjectTypeKnown && c.subjectType == preferredSubjectType;
                if (queryYear > 0 && exactTitle && cy > 0) {
                    int diff = Math.abs(cy - queryYear);
                    if (diff == 0) return typeMatches ? 0 : 1;
                    if (diff == 1) return typeMatches ? 2 : 3;
                }
                if (queryYear > 0 && cy > 0 && Math.abs(cy - queryYear) <= 1) {
                    return typeMatches ? 4 : 5;
                }
                if (exactTitle && typeMatches) return 6;
                if (exactTitle) return 7;
                return 10;
            }
        });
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
                            int declared = CatalogSubjectCapability.parseHasResource(raw);
                            if (declared == CatalogSubjectCapability.NO_RESOURCES) details.catalogEmpty = true;
                            if (!subject.has("subjectId")) subject.put("subjectId", sid);
                            details.subject = DownloadHistoryManager.parseCandidateFromSubjectJson(subject);
                            details.qualities = HistoryCatalogQualities.parse(raw, sid);
                            DownloadResourceMetadata.observeSubject(raw, sid);
                            SynopsisManager.captureSubjectGetResponse(raw);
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
                        // A successful resource response that lists nothing is proof that this
                        // subject owns only a trailer; surface it before the user picks it.
                        HistoryResources.Page page = HistoryResources.parse(details.resourceRaw, candidate.subjectId);
                        if (page.valid && page.catalogEmpty) {
                            details.catalogEmpty = true;
                        }
                    }
                }
                // The detail response's own hasResource flag is checked first: the resource query
                // below is only issued when qualities are missing, so a series would otherwise
                // never be measured.
                if (details.catalogEmpty) candidate.catalogCapability = CatalogSubjectCapability.NO_RESOURCES;
                else if (candidate.catalogCapability == CatalogSubjectCapability.UNKNOWN) {
                    int declared = CatalogSubjectCapability.parseHasResource(raw);
                    if (declared != CatalogSubjectCapability.UNKNOWN) candidate.catalogCapability = declared;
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
