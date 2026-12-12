package hx;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * One file per download, held until that download ends.
 *
 * A download is a set of range requests issued by several workers at once. Every worker asks the
 * same question - "give me bytes X..Y of this coordinate" - and all of them must be answered from
 * the same object. If they are not, the workers write one file out of two: the length is right,
 * most of the bytes are right, and the seams are garbage, which is what a player reports as
 * 0.0 B / 0.0 B and what an md5 check reports as "almost".
 *
 * Route F resolves a coordinate through several doors (the resource list, a same-title twin, a
 * link the app learned earlier). Falling through those doors is right when *nothing* has been
 * served yet and wrong the moment something has: door two answers with a different rendition, a
 * different episode, or the same film at a different bitrate, and the downloader has no way to
 * notice. So the first door that serves a byte is pinned, and from then on:
 *
 *   - the pinned URL answers every range, or
 *   - the client gets a retryable 503 and asks again,
 *
 * and it never gets bytes from another source in the middle of a file. A new pin is only taken
 * when the download starts over (a different total, or an explicit release after the app deletes
 * the row and starts again).
 */
final class DownloadPins {

    static final class Pin {
        final String url;
        final long total;
        final int resolution;

        Pin(String url, long total, int resolution) {
            this.url = url;
            this.total = total;
            this.resolution = resolution;
        }

        String describe() {
            return (resolution > 0 ? resolution + "p " : "")
                    + (total > 0 ? total + "B " : "") + shortUrl();
        }

        private String shortUrl() {
            if (url == null) return "no url";
            int query = url.indexOf('?');
            String base = query > 0 ? url.substring(0, query) : url;
            return base.length() <= 72 ? base : base.substring(0, 69) + "...";
        }
    }

    private static final Map<String, Pin> PINS = new ConcurrentHashMap<String, Pin>();
    private static final Map<String, Integer> MISSES = new ConcurrentHashMap<String, Integer>();

    /** How many ranges in a row a pinned source may fail before the pin is dropped. */
    static final int MISS_LIMIT = 6;

    private DownloadPins() {}

    static String key(String subjectId, int se, int ep, int resolution) {
        return (subjectId == null ? "" : subjectId) + ":" + se + ":" + ep + ":" + resolution;
    }

    static Pin get(String key) {
        return key == null ? null : PINS.get(key);
    }

    /**
     * Record the source that just served a byte for this coordinate.
     *
     * First writer wins, because the first byte is the one the rest of the file must match. A
     * second call with the same URL only refreshes the total (the first answer may have carried a
     * size learned from the row rather than from the origin). A call whose total contradicts the
     * pinned total is a *different* file: that is a new download, so it replaces the pin.
     */
    static Pin pin(String key, String url, long total, int resolution) {
        if (key == null || url == null || url.length() == 0) return null;
        synchronized (PINS) {
            Pin existing = PINS.get(key);
            if (existing != null && existing.url.equals(url)) {
                if (total > 1 && total != existing.total) {
                    Pin refreshed = new Pin(url, total, resolution > 0 ? resolution : existing.resolution);
                    PINS.put(key, refreshed);
                    return refreshed;
                }
                return existing;
            }
            if (existing != null && total > 1 && existing.total > 1 && total != existing.total) {
                // Different object for the same coordinate: the download restarted.
                Pin replaced = new Pin(url, total, resolution);
                PINS.put(key, replaced);
                return replaced;
            }
            if (existing != null) return existing;
            Pin created = new Pin(url, total, resolution);
            PINS.put(key, created);
            return created;
        }
    }

    /**
     * Count a range the pinned source failed to answer.
     *
     * A pinned source that is simply dead (expired signature, row deleted upstream) must not trap
     * the download forever, so after {@link #MISS_LIMIT} consecutive failures the pin is dropped
     * and the next range is allowed to resolve the coordinate again. That is a restart, not a
     * mixture: everything already written came from the old file and the caller is told so.
     */
    static boolean miss(String key) {
        if (key == null) return false;
        Integer seen = MISSES.get(key);
        int count = (seen == null ? 0 : seen) + 1;
        if (count >= MISS_LIMIT) {
            MISSES.remove(key);
            PINS.remove(key);
            return true;
        }
        MISSES.put(key, count);
        return false;
    }

    static void release(String key) {
        if (key != null) {
            PINS.remove(key);
            MISSES.remove(key);
        }
    }

    static void clear() {
        PINS.clear();
        MISSES.clear();
    }

    static int size() {
        return PINS.size();
    }
}
