package hx;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Links the app itself received earlier, read out of its own storage.
 *
 * The catalogue is the only thing that can mint a signed link, and it mints them per answer, not
 * per film: the download list for one subject came back with two rows while a 1080p file of the
 * same film was fetched by hand the same day. The official app has been talking to that catalogue
 * for months, and everything it received is still on this device - an OkHttp cache entry for the
 * `/resource/v2` answer that carried a 1080p row, a downloader row holding the URL of a task that
 * finished, a prefs blob with the last play-info. Our code runs inside that app, with its UID, so
 * all of it is readable.
 *
 * This class reads those files once, in the background, and keeps the signed mp4 links it finds,
 * tagged with the quality the file itself names (`-1080P.mp4`) and with the subjectId that appears
 * in the same file. A link is only ever offered for a subject it was stored next to, because the
 * wrong film's bytes under the right name is the exact failure this project keeps paying for.
 *
 * Nothing here talks to the network and nothing here writes: it is a read of what the app already
 * has, bounded to a few hundred small files and a few seconds, on a daemon thread.
 */
final class LearnedLinks {

    /** One signed link, with what the surrounding bytes said about it. */
    static final class Found {
        final String url;
        final int quality;
        final String subjectId;

        Found(String url, int quality, String subjectId) {
            this.url = url;
            this.quality = quality;
            this.subjectId = subjectId;
        }

        String brief() {
            return quality + "p " + (subjectId.isEmpty() ? "-" : subjectId) + " "
                    + DownloadResourceDoor.describe(url);
        }
    }

    private static final int MAX_FILES = 1200;
    private static final long MAX_BYTES = 32L * 1024L * 1024L;

    private static final Map<String, Found> FOUND = new LinkedHashMap<String, Found>();
    private static volatile boolean scanned;
    private static volatile String summary = "not read yet";

    private LearnedLinks() {}

    static String summary() { return summary; }

    static int size() {
        synchronized (FOUND) { return FOUND.size(); }
    }

    /** Everything found for one subject at one height, newest URL first (the map keeps order). */
    static List<Found> find(String subjectId, int height) {
        List<Found> out = new ArrayList<Found>();
        if (subjectId == null || subjectId.isEmpty()) return out;
        synchronized (FOUND) {
            for (Found found : FOUND.values()) {
                if (!subjectId.equals(found.subjectId)) continue;
                if (height > 0 && found.quality != height) continue;
                out.add(found);
            }
        }
        return out;
    }

    /**
     * Read the app's own files once, in the background.
     *
     * @param context the app context; null means "not available yet", and the next call tries again.
     */
    static void harvestAsync(Object context) {
        if (context == null || scanned) return;
        Thread worker = new Thread(new Runnable() {
            @Override public void run() { harvest(null); }
        }, "mb-learned-links");
        worker.setDaemon(true);
        worker.start();
    }

    static void harvest(java.util.List<File> roots) {
        if (scanned) return;
        List<File> dirs = roots != null ? roots : defaultRoots();
        int files = 0;
        int kept = 0;
        for (File dir : dirs) {
            if (dir == null || !dir.isDirectory()) continue;
            java.util.ArrayDeque<File> queue = new java.util.ArrayDeque<File>();
            queue.add(dir);
            while (!queue.isEmpty() && files < MAX_FILES) {
                File current = queue.poll();
                if (current == null) continue;
                File[] children = current.listFiles();
                if (children == null) continue;
                for (File child : children) {
                    if (files >= MAX_FILES) break;
                    if (child.isDirectory()) {
                        String name = child.getName();
                        if (name.startsWith(".") || name.equals("lib") || name.equals("cache_")) continue;
                        queue.add(child);
                        continue;
                    }
                    if (!child.isFile() || child.length() <= 0 || child.length() > MAX_BYTES) continue;
                    files++;
                    kept += readFile(child);
                }
            }
        }
        scanned = true;
        summary = kept + " link(s) in " + files + " file(s)"
                + (kept == 0 ? " (nothing in plain sight: bodies are compressed or the database is"
                        + " not a text format - use the in-app capture lines instead)" : "");
        try {
            DashServer.logI("DashServer learned links: " + summary);
        } catch (Throwable ignored) {
        }
    }

    private static List<File> defaultRoots() {
        List<File> roots = new ArrayList<File>();
        try {
            android.content.Context context = DownloadHistoryManager.getAppContext();
            if (context == null) return roots;
            roots.add(context.getFilesDir());
            roots.add(context.getCacheDir());
            roots.add(context.getNoBackupFilesDir());
            File data = context.getFilesDir() != null ? context.getFilesDir().getParentFile() : null;
            if (data != null) {
                roots.add(new File(data, "databases"));
                roots.add(new File(data, "shared_prefs"));
            }
        } catch (Throwable ignored) {
        }
        return roots;
    }

    private static int readFile(File file) {
        byte[] bytes = new byte[(int) Math.min(file.length(), MAX_BYTES)];
        int read = 0;
        FileInputStream in = null;
        try {
            in = new FileInputStream(file);
            int got;
            while (read < bytes.length && (got = in.read(bytes, read, bytes.length - read)) > 0) {
                read += got;
            }
        } catch (Throwable ignored) {
            return 0;
        } finally {
            try { if (in != null) in.close(); } catch (Throwable ignored) { }
        }
        if (read <= 0) return 0;
        String text = new String(bytes, 0, read, java.nio.charset.Charset.forName("ISO-8859-1"))
                .replace("\\/", "/");
        return collect(text);
    }

    /** Pure: pull every signed mp4 link and the qualities named beside it out of one blob. */
    static int collect(String text) {
        if (text == null || text.isEmpty()) return 0;
        List<String> urls = extractUrls(text);
        if (urls.isEmpty()) return 0;
        int firstQuality = qualityOf(text);
        if (firstQuality == 0) firstQuality = qualityFromJson(text);
        String subject = subjectIdIn(text);
        int kept = 0;
        for (String url : urls) {
            String key = url;
            synchronized (FOUND) {
                if (FOUND.containsKey(key)) continue;
            }
            // A blob that names exactly one quality tells us what its links are; a blob that names
            // several does not, and an untagged link is stored without a height rather than guessed.
            int quality = urls.size() == 1 ? firstQuality : 0;
            Found found = new Found(url, quality, subject);
            synchronized (FOUND) {
                if (FOUND.put(found.url, found) == null) kept++;
            }
        }
        return kept;
    }

    /** Signed h265 mp4 links, in the order they appear. */
    static List<String> extractUrls(String text) {
        List<String> out = new ArrayList<String>();
        int at = 0;
        while (true) {
            int start = text.indexOf("http", at);
            if (start < 0) break;
            int end = start;
            while (end < text.length() && isUrlChar(text.charAt(end))) end++;
            String url = text.substring(start, end);
            at = end > start ? end : start + 4;
            // Any signed mp4 the catalogue served, not just the /resource/h265/ shape: the Land
            // Shark 1080P row the official app downloaded (2026-12-10 12:00) is
            // bcdn.hakunaymatata.com/Search-Youtube/de25ffdd….mp4?sign=…
            if (!url.contains(".mp4")) continue;
            if (!url.contains("sign=")) continue;
            if (DownloadResourceDoor.looksLikeAnImage(url)) continue;
            if (!out.contains(url)) out.add(url);
        }
        return out;
    }

    private static boolean isUrlChar(char c) {
        return c > ' ' && c != '"' && c != '\'' && c != '<' && c != '>' && c != '\\' && c != ')'
                && c != ',' && c != ']' && c != '}';
    }

    /** The height named by a filename like `San Andreas-1080P.mp4`, or 0. */
    static int qualityOf(String text) {
        if (text == null) return 0;
        java.util.regex.Matcher matcher = java.util.regex.Pattern
                .compile("(?i)[-_ ](2160|1440|1080|720|480|360|240)p?\\.mp4").matcher(text);
        int best = 0;
        while (matcher.find()) {
            try {
                int value = Integer.parseInt(matcher.group(1));
                if (best != 0 && best != value) return 0;   // several qualities named: no answer
                best = value;
            } catch (NumberFormatException ignored) {
            }
        }
        return best;
    }

    /** The height a cached answer names in its own JSON (`"resolution":1080`), or 0. */
    static int qualityFromJson(String text) {
        if (text == null) return 0;
        java.util.regex.Matcher matcher = java.util.regex.Pattern
                .compile("\"resolution\"\\s*:\\s*(2160|1440|1080|720|480|360)").matcher(text);
        int best = 0;
        while (matcher.find()) {
            int value = Integer.parseInt(matcher.group(1));
            if (best != 0 && best != value) return 0;
            best = value;
        }
        return best;
    }

    /** A subjectId that appears in the same bytes as the link, or "". */
    static String subjectIdIn(String text) {
        if (text == null) return "";
        java.util.regex.Matcher matcher = java.util.regex.Pattern
                .compile("\"(?:subjectId|subject_id)\"\\s*:?\\s*\"?(\\d{10,25})").matcher(text);
        String found = "";
        while (matcher.find()) {
            String candidate = matcher.group(1);
            if (found.isEmpty()) found = candidate;
            else if (!found.equals(candidate)) return "";   // ambiguous: do not guess a subject
        }
        return found;
    }

    /** A link the app itself received for this subject at this height, or null. */
    static Found best(String subjectId, int height) {
        for (Found found : find(subjectId, height)) return found;
        return null;
    }

    /** Used by tests. */
    static void clear() {
        synchronized (FOUND) { FOUND.clear(); }
        scanned = false;
        summary = "not read yet";
    }

    /** Unused JSON helpers kept out of the way; JSON in these blobs is often truncated. */
    static JSONArray parseList(String body) {
        try {
            JSONObject root = new JSONObject(body);
            JSONObject data = root.optJSONObject("data");
            return data != null ? data.optJSONArray("list") : null;
        } catch (Throwable t) {
            return null;
        }
    }
}
