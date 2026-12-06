package hx;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * Recognises the anti-mod notice file without needing to know its hash in advance.
 *
 * The server answers a blocked client with the same MP4 at every coordinate: one URL,
 * one byte count, but genuine per-episode durations. A real catalog never does that —
 * different episodes and different qualities are different files. That combination is
 * the tell, so a new notice URL is caught the moment it appears instead of being
 * compared against a list that has to be updated by hand.
 *
 * A single-item response (a movie) cannot be judged this way and stays unjudged;
 * {@link #looksLikeNotice(String, long, long)} covers that case using a known size.
 */
final class NoticeSignature {
    /** Below this many items there is not enough evidence to call it a notice. */
    static final int MIN_SAMPLES = 3;

    private NoticeSignature() {}

    /** Outcome of looking at one resource list. */
    static final class Verdict {
        /** True when every item is provably the same file at different coordinates. */
        final boolean notice;
        /** Distinct resource links seen; 1 for a notice, equal to the item count for a real list. */
        final int distinctLinks;
        /** Distinct sizes seen. A real list has one size per file. */
        final int distinctSizes;
        final int items;
        /** Per-item distinct sizes are only possible when items carry their own size. */
        final boolean sizesKnown;

        Verdict(boolean notice, int distinctLinks, int distinctSizes, int items, boolean sizesKnown) {
            this.notice = notice;
            this.distinctLinks = distinctLinks;
            this.distinctSizes = distinctSizes;
            this.items = items;
            this.sizesKnown = sizesKnown;
        }

        String describe() {
            return "items=" + items + " links=" + distinctLinks + " sizes=" + distinctSizes
                    + (sizesKnown ? "" : " (sizes unknown)") + (notice ? " -> NOTICE" : "");
        }
    }

    /**
     * Judge a resource list. Returns a non-notice verdict when there is not enough
     * evidence, so an unusual-but-real catalog is never rejected.
     */
    static Verdict inspect(JSONObject data) {
        if (data == null) return new Verdict(false, 0, 0, 0, false);
        JSONArray list = data.optJSONArray("list");
        if (list == null || list.length() < MIN_SAMPLES) {
            int n = list == null ? 0 : list.length();
            return new Verdict(false, n, n, n, false);
        }
        List<String> links = new ArrayList<String>();
        List<Long> sizes = new ArrayList<Long>();
        boolean sizesKnown = true;
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.optJSONObject(i);
            if (item == null) return new Verdict(false, 0, 0, list.length(), false);
            String link = firstNonEmpty(item, "resourceLink", "downloadUrl", "url");
            if (link.isEmpty()) return new Verdict(false, 0, 0, list.length(), false);
            if (!links.contains(link)) links.add(link);
            long size = item.optLong("size", -1L);
            if (size <= 0) sizesKnown = false;
            else if (!sizes.contains(Long.valueOf(size))) sizes.add(Long.valueOf(size));
        }
        boolean notice = links.size() == 1 && sizesKnown && sizes.size() == 1;
        return new Verdict(notice, links.size(), sizes.size(), list.length(), sizesKnown);
    }

    /**
     * Judge a single file against a size already known to belong to the notice.
     * Used for movies, where there is no second item to compare against.
     */
    static boolean looksLikeNotice(String link, long size, long knownNoticeSize) {
        return knownNoticeSize > 1 && size == knownNoticeSize
                && link != null && !link.isEmpty();
    }

    private static String firstNonEmpty(JSONObject item, String... names) {
        for (String name : names) {
            String value = item.optString(name, "");
            if (value != null && !value.isEmpty()) return value;
        }
        return "";
    }
}
