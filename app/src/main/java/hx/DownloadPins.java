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
 * when the download starts over (a different total), or after the pinned source has proved itself
 * dead ({@link #MISS_LIMIT} misses in a row) - and even then only a source of the same length may
 * take the coordinate over, because a file whose bytes come from two objects is exactly what this
 * class exists to prevent.
 *
 * Two smaller rules keep that guarantee from turning into a hang:
 *
 *   - a success clears the miss count ({@link #hit}), so an origin that hiccups once every few
 *     hundred ranges is never dropped for it;
 *   - a pin nobody has used for {@link #PIN_TTL_MS} is forgotten, so a signature that expired
 *     hours ago cannot hold a coordinate (or a player's range request) hostage.
 *
 * And one rule makes the pin itself race-free: workers start together, so the first range of a
 * download arrives as eight requests at once. {@link #claim} lets exactly one of them choose the
 * source while the others wait for the answer instead of resolving independently and picking
 * eight different files.
 */
final class DownloadPins {

    static final class Pin {
        final String url;
        final long total;
        final int resolution;
        volatile long lastUsed;

        Pin(String url, long total, int resolution) {
            this.url = url;
            this.total = total;
            this.resolution = resolution;
            this.lastUsed = System.currentTimeMillis();
        }

        void touch() {
            lastUsed = System.currentTimeMillis();
        }

        String describe() {
            return (resolution > 0 ? resolution + " p " : "")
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
    private static final Map<String, Long> CLAIMS = new ConcurrentHashMap<String, Long>();

    /** How many ranges in a row a pinned source may fail before the pin is dropped. */
    static final int MISS_LIMIT = 6;

    /** How long a pin may sit unused before it is treated as gone. Signed CDN links do expire. */
    static final long PIN_TTL_MS = 3L * 60L * 60L * 1000L;

    /** How long a claim may be held before another worker may take it (a thread that died). */
    static final long CLAIM_TTL_MS = 30_000L;

    private DownloadPins() {}

    static String key(String subjectId, int se, int ep, int resolution) {
        return (subjectId == null ? "" : subjectId) + ":" + se + ":" + ep + ":" + resolution;
    }

    static Pin get(String key) {
        if (key == null) return null;
        Pin pin = PINS.get(key);
        if (pin == null) return null;
        if (expired(pin)) {
            PINS.remove(key, pin);
            MISSES.remove(key);
            return null;
        }
        pin.touch();
        return pin;
    }

    private static boolean expired(Pin pin) {
        return System.currentTimeMillis() - pin.lastUsed > PIN_TTL_MS;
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
            if (existing != null && expired(existing)) {
                PINS.remove(key);
                MISSES.remove(key);
                existing = null;
            }
            if (existing != null && existing.url.equals(url)) {
                if (total > 1 && total != existing.total) {
                    Pin refreshed = new Pin(url, total, resolution > 0 ? resolution : existing.resolution);
                    PINS.put(key, refreshed);
                    return refreshed;
                }
                existing.touch();
                return existing;
            }
            if (existing != null && total > 1 && existing.total > 1 && total != existing.total) {
                // Different object for the same coordinate: the download restarted.
                Pin replaced = new Pin(url, total, resolution);
                PINS.put(key, replaced);
                MISSES.remove(key);
                return replaced;
            }
            if (existing != null) return existing;
            Pin created = new Pin(url, total, resolution);
            PINS.put(key, created);
            return created;
        }
    }

    /** The pinned source answered: this is not a miss, and the run of misses is over. */
    static void hit(String key) {
        if (key == null) return;
        MISSES.remove(key);
        Pin pin = PINS.get(key);
        if (pin != null) pin.touch();
    }

    /**
     * Count a range the pinned source failed to answer.
     *
     * A pinned source that is simply dead (expired signature, row deleted upstream) must not trap
     * the download forever, so after {@link #MISS_LIMIT} consecutive failures the pin is dropped
     * and the next range is allowed to resolve the coordinate again. That is a restart, not a
     * mixture: everything already written came from the old file, so the caller is told to look for
     * a source of the same length before it serves another byte.
     */
    static boolean miss(String key) {
        if (key == null) return false;
        Pin pin = PINS.get(key);
        if (pin != null && expired(pin)) {
            PINS.remove(key);
            MISSES.remove(key);
            return true;
        }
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

    /** How many misses this coordinate has taken in a row (0 when the pin is healthy). */
    static int misses(String key) {
        Integer seen = key == null ? null : MISSES.get(key);
        return seen == null ? 0 : seen;
    }

    static void release(String key) {
        if (key != null) {
            PINS.remove(key);
            MISSES.remove(key);
            CLAIMS.remove(key);
        }
    }

    static void clear() {
        PINS.clear();
        MISSES.clear();
        CLAIMS.clear();
    }

    static int size() {
        return PINS.size();
    }

    /**
     * Try to be the worker that chooses this coordinate's source.
     *
     * Returns true when the caller now owns the choice and must {@link #unclaim} in a finally
     * block. A claim left behind by a thread that died is taken over after {@link #CLAIM_TTL_MS}.
     */
    static boolean claim(String key) {
        if (key == null) return false;
        long now = System.currentTimeMillis();
        Long holder = CLAIMS.putIfAbsent(key, now);
        if (holder == null) return true;
        if (now - holder > CLAIM_TTL_MS) {
            return CLAIMS.replace(key, holder, now);
        }
        return false;
    }

    static void unclaim(String key) {
        if (key != null) CLAIMS.remove(key);
    }

    static boolean claimed(String key) {
        return key != null && CLAIMS.containsKey(key);
    }

    /**
     * Wait for whoever holds the claim to pin a source, and return it.
     *
     * A worker that arrives while another is resolving must not resolve on its own: it would pick
     * a different door and poison the file. It waits here instead, and if the claimer dies without
     * pinning anything the caller gets null and answers a retryable 503.
     */
    static Pin awaitPin(String key, long timeoutMs) {
        if (key == null) return null;
        long deadline = System.currentTimeMillis() + Math.max(0L, timeoutMs);
        while (true) {
            Pin pin = get(key);
            if (pin != null) return pin;
            if (!claimed(key)) return get(key);
            if (System.currentTimeMillis() >= deadline) return null;
            try {
                Thread.sleep(10L);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                return null;
            }
        }
    }
}
