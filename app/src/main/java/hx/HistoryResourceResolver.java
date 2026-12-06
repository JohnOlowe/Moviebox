package hx;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/** Resolves a selection without ever substituting an average size or another episode/quality. */
public final class HistoryResourceResolver {
    // MovieBox /subject-api/resource rejects perPage > 20 or range > 20 with HTTP 400 "exceed limit".
    public static final int PAGE_SIZE = 20;
    private static final int MAX_PAGES = 250;

    public interface Source {
        HistoryResources.Page fetch(String subjectId, int quality, String page, int startPosition);
        boolean cancelled();
    }

    public static final class Result {
        public final Map<String, HistoryResources.Resource> resources =
                new LinkedHashMap<String, HistoryResources.Resource>();
        public boolean complete;
        public String message = "Catalog resources unavailable; will retry.";
        /**
         * A well-formed, successful response that declared no downloadable files at all
         * (an empty "list" with no qualities, or an explicit hasResource:false). This is
         * evidence that the subject is a trailer-only entry, not a network failure.
         */
        public boolean catalogEmpty;
    }

    private HistoryResourceResolver() {}

    public static Result resolve(String subjectId, List<int[]> episodes, int historicalQuality,
                                 boolean series, Source source) {
        Result result = new Result();
        if (episodes == null || episodes.isEmpty() || source.cancelled()) return result;
        if (!series && historicalQuality <= 0) {
            result.message = "Select the movie's original download quality first.";
            return result;
        }
        // A movie's explicit quality is enough to ask for its exact file. Quality=0 discovery
        // can fail even when the card already displayed valid 480p/720p choices.
        HistoryResources.Page first = source.fetch(subjectId, series ? 0 : historicalQuality, "1", 1);
        if (first == null || !first.valid || source.cancelled()) return result;
        if (first.catalogEmpty) {
            result.catalogEmpty = true;
            result.message = "This catalog entry has a trailer but no downloadable files.";
            return result;
        }

        if (series && !first.qualitiesKnown) {
            result.message = "Quality catalog unavailable; cannot prove the highest quality yet. Retry Sync.";
            return result;
        }
        Set<Integer> qualities = new TreeSet<Integer>(java.util.Collections.reverseOrder());
        qualities.addAll(first.qualities);
        if (!series && historicalQuality > 0) {
            qualities.clear();
            qualities.add(Integer.valueOf(historicalQuality));
        }
        if (qualities.isEmpty()) return result;

        boolean allResponsesComplete = !series || first.qualitiesKnown;
        for (Integer quality : qualities) {
            if (source.cancelled()) return result;
            // The first response often already contains every movie quality or all selected episodes.
            collect(result, first.resources, subjectId, episodes, quality.intValue());
            if (HistoryResourceResolver.allSized(result.resources, episodes.size())) break;
            if (result.resources.size() == episodes.size()) break;

            String pageToken = "1";
            boolean exhausted = false;
            for (int pageIndex = 0; pageIndex < MAX_PAGES; pageIndex++) {
                if (source.cancelled()) return result;
                HistoryResources.Page page = !series && pageIndex == 0 ? first
                        : source.fetch(subjectId, quality.intValue(), pageToken, pageIndex * PAGE_SIZE + 1);
                if (page == null || !page.valid) {
                    allResponsesComplete = false;
                    break;
                }
                collect(result, page.resources, subjectId, episodes, quality.intValue());
                if (HistoryResourceResolver.allSized(result.resources, episodes.size())) {
                    exhausted = true;
                    break;
                }
                if (page.malformedResources) { allResponsesComplete = false; break; }
                if (page.pagingKnown && !page.hasMore) {
                    exhausted = true;
                    break;
                }
                if (!page.pagingKnown && page.resources.size() < PAGE_SIZE) {
                    // Without exhaustion evidence, a lower-quality result is not proof it is the highest.
                    allResponsesComplete = false;
                    break;
                }
                if (page.resources.isEmpty()) {
                    allResponsesComplete = false;
                    break;
                }
                // In pagerMode=1, live /subject-api/resource slices by startPosition..endPosition
                // while returning nextPage="1" on every page; advance numerically when nextPage
                // repeats the current token so >20-episode series continue to startPosition=21, 41...
                String next = (page.nextPage.isEmpty() || page.nextPage.equals(pageToken))
                        ? String.valueOf(pageIndex + 2) : page.nextPage;
                pageToken = next;
            }
            if (!exhausted) { allResponsesComplete = false; break; }
            if (HistoryResourceResolver.allSized(result.resources, episodes.size())) break;
            // Every episode already has the exact file the catalog named, only a size is open.
            // Asking the next quality down cannot help: it is by definition a different file.
            if (result.resources.size() == episodes.size()) break;
        }
        result.complete = HistoryResourceResolver.allSized(result.resources, episodes.size())
                && allResponsesComplete && !source.cancelled();
        int sized = 0;
        for (HistoryResources.Resource r : result.resources.values()) if (r.size > 0) sized++;
        result.message = result.complete
                ? "Native download identities and sizes synced."
                : "Synced " + sized + "/" + episodes.size() + " sizes (" + result.resources.size()
                    + " files); retry Sync to finish the rest.";
        return result;
    }

    private static void collect(Result out, List<HistoryResources.Resource> candidates, String subjectId,
                                List<int[]> episodes, int quality) {
        List<HistoryResources.Resource> exactQuality = new ArrayList<HistoryResources.Resource>();
        for (HistoryResources.Resource r : candidates) {
            if (r.resolution == quality) exactQuality.add(r);
        }
        for (int[] pair : episodes) {
            String key = HistoryResources.key(pair[0], pair[1]);
            HistoryResources.Resource existing = out.resources.get(key);
            // Higher qualities were visited first, but a sized file always beats an unsized one:
            // the row can only show a size it actually has.
            if (existing != null && existing.size > 0) continue;
            HistoryResources.Resource r = HistoryResources.choose(exactQuality, subjectId,
                    pair[0], pair[1], quality, false);
            if (r == null) r = chooseUnsized(exactQuality, subjectId, pair[0], pair[1]);
            if (r != null) out.resources.put(key, r);
        }
    }

    /**
     * The catalog named this exact episode's file but not its byte count. Keeping the identity
     * means the next Sync only has to finish the size, and the row can say "syncing" instead of
     * showing a bare 0 B forever.
     */
    private static HistoryResources.Resource chooseUnsized(List<HistoryResources.Resource> candidates,
                                                           String subjectId, int se, int ep) {
        HistoryResources.Resource best = null;
        if (candidates == null) return null;
        for (HistoryResources.Resource r : candidates) {
            if (r == null || !r.isResolvedWithoutSize() || !subjectId.equals(r.subjectId)) continue;
            if (r.se != se || r.ep != ep) continue;
            if (best == null || r.resolution > best.resolution) best = r;
        }
        return best;
    }

    /**
     * A selection is only complete when every episode has a file <em>and</em> a byte count.
     * A file whose size probe timed out is still worth keeping (it names the right file and the
     * next Sync can finish it), but it must not be counted as resolved.
     */
    public static boolean allSized(Map<String, HistoryResources.Resource> resources, int expected) {
        if (resources == null || resources.size() < expected) return false;
        for (HistoryResources.Resource r : resources.values()) {
            if (r == null || r.size <= 0) return false;
        }
        return true;
    }
}
