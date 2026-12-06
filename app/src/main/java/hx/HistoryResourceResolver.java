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
                if (result.resources.size() == episodes.size()) {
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
            if (result.resources.size() == episodes.size()) break;
        }
        result.complete = result.resources.size() == episodes.size() && allResponsesComplete
                && !source.cancelled();
        result.message = result.complete
                ? "Native download identities and sizes synced."
                : "Synced " + result.resources.size() + "/" + episodes.size()
                    + " resources; highest-quality check incomplete. Retry Sync.";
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
            if (out.resources.containsKey(key)) continue; // Higher qualities were visited first.
            HistoryResources.Resource r = HistoryResources.choose(exactQuality, subjectId,
                    pair[0], pair[1], quality, false);
            if (r != null) out.resources.put(key, r);
        }
    }
}
