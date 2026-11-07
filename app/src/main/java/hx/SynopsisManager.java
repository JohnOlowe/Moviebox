package hx;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Manages movie-only synopsis + cast JSON files inside "<outputDir>/synopsis/<video_stem>.json"
 * (alongside "d", "subtitle", and "subtitle_zip"), supporting:
 *   1. Passive metadata capture from /wefeed-mobile-bff/subject-api/get
 *   2. Automatic synopsis JSON saving when a new movie download resolves its video filename
 *   3. Per-movie and batch "Download Remaining" buttons with live %, downloaded, and remaining
 *      counts in History Matcher.
 */
public final class SynopsisManager {

    public static final String SYNOPSIS_FOLDER_NAME = "synopsis";

    public static final class MovieSynopsisInfo {
        public final String subjectId;
        public final int subjectType; // 1 = Movie, 2 = TV Series
        public final String title;
        public final String releaseDate;
        public final String synopsis;
        public final List<String> actors;

        public MovieSynopsisInfo(
                String subjectId,
                int subjectType,
                String title,
                String releaseDate,
                String synopsis,
                List<String> actors) {
            this.subjectId = subjectId != null ? subjectId : "";
            this.subjectType = subjectType;
            this.title = title != null ? title : "";
            this.releaseDate = releaseDate != null ? releaseDate : "";
            this.synopsis = synopsis != null ? synopsis : "";
            this.actors = Collections.unmodifiableList(new ArrayList<String>(actors));
        }

        public boolean isMovie() {
            return subjectType != 2;
        }
    }

    public static final class SynopsisStats {
        public final int totalMovies;
        public final int matchedMovies;
        public final int downloadedCount;
        public final int remainingCount;
        public final int unmatchedMovies;
        public final int percent;

        public SynopsisStats(
                int totalMovies,
                int matchedMovies,
                int downloadedCount,
                int remainingCount,
                int unmatchedMovies) {
            this.totalMovies = totalMovies;
            this.matchedMovies = matchedMovies;
            this.downloadedCount = downloadedCount;
            this.remainingCount = remainingCount;
            this.unmatchedMovies = unmatchedMovies;
            this.percent = matchedMovies <= 0
                    ? 0
                    : Math.min(100, Math.max(0, (int) Math.round((downloadedCount * 100.0) / matchedMovies)));
        }
    }

    public interface SingleCallback {
        void onComplete(boolean success, File file, String message);
    }

    public interface BatchCallback {
        void onProgress(SynopsisStats stats, String lastTitle, int failedCount, boolean finished, boolean cancelled);
    }

    public static final class BatchHandle {
        private final AtomicBoolean cancelled = new AtomicBoolean(false);
        private final HistoryMatcherRequests.Operation netOp = new HistoryMatcherRequests.Operation();

        public void cancel() {
            cancelled.set(true);
            netOp.cancel();
        }

        public boolean isCancelled() {
            return cancelled.get();
        }
    }

    private static final Map<String, MovieSynopsisInfo> INFO_CACHE =
            new ConcurrentHashMap<String, MovieSynopsisInfo>();
    private static final Set<String> IN_FLIGHT_AUTO =
            Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());

    private static final ExecutorService SYNOPSIS_POOL = Executors.newFixedThreadPool(2, new ThreadFactory() {
        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(r, "mb-synopsis-io");
            t.setDaemon(true);
            return t;
        }
    });

    private static volatile String testOverrideBaseDir;

    private SynopsisManager() {}

    static void setTestOverrideBaseDir(String dir) {
        testOverrideBaseDir = dir;
    }

    static void clearCacheForTesting() {
        INFO_CACHE.clear();
        IN_FLIGHT_AUTO.clear();
        testOverrideBaseDir = null;
    }

    public static File getSynopsisDir(Context context) {
        String override = testOverrideBaseDir;
        String base = (override != null && !override.isEmpty())
                ? override
                : DownloadPathInputView.getCurrentOutputDir(context);
        if (base == null || base.isEmpty()) return null;
        File dir = new File(base, SYNOPSIS_FOLDER_NAME);
        try {
            dir.mkdirs();
        } catch (Throwable ignored) {}
        return dir;
    }

    public static String cleanSubjectId(String rawSid) {
        if (rawSid == null) return "";
        String s = CloudFrontPlayInfoClient.stripRankSuffix(rawSid.trim());
        if (s == null) return "";
        s = s.trim();
        if (s.isEmpty() || "null".equalsIgnoreCase(s) || s.startsWith("ported_")) return "";
        return s;
    }

    /**
     * Passively captures movie synopsis & ordered cast whenever /subject-api/get passes through AppPatch.
     */
    public static void captureSubjectGetResponse(String rawBody) {
        MovieSynopsisInfo info = parseSubjectGetJson(rawBody, "");
        if (info != null && !info.subjectId.isEmpty() && info.isMovie()) {
            INFO_CACHE.put(info.subjectId, info);
        }
    }

    /**
     * Parses a /wefeed-mobile-bff/subject-api/get JSON payload into MovieSynopsisInfo.
     */
    public static MovieSynopsisInfo parseSubjectGetJson(String rawBody, String fallbackSubjectId) {
        if (rawBody == null || rawBody.isEmpty()) return null;
        try {
            JSONObject root = new JSONObject(rawBody);
            if (root.has("code") && !"0".equals(root.optString("code", ""))) {
                return null;
            }
            JSONObject data = root.optJSONObject("data");
            if (data == null) data = root;
            JSONObject subject = data.optJSONObject("subject");
            if (subject == null) subject = data;

            String sid = cleanSubjectId(subject.optString("subjectId",
                    data.optString("subjectId", fallbackSubjectId != null ? fallbackSubjectId : "")));
            int subjectType = subject.optInt("subjectType", data.optInt("subjectType", 0));
            String title = subject.optString("title", "").trim();
            String releaseDate = subject.optString("releaseDate", "").trim();
            String description = subject.optString("description", "").trim();
            if ("null".equalsIgnoreCase(description)) description = "";

            Set<String> orderedActors = new LinkedHashSet<String>();
            JSONArray staffArr = subject.optJSONArray("staffList");
            if (staffArr == null) {
                staffArr = data.optJSONArray("staffList");
            }
            if (staffArr == null) {
                staffArr = subject.optJSONArray(" casts");
                if (staffArr == null) staffArr = subject.optJSONArray("casts");
            }
            if (staffArr != null) {
                for (int i = 0; i < staffArr.length(); i++) {
                    JSONObject staff = staffArr.optJSONObject(i);
                    if (staff == null) continue;
                    int staffType = staff.optInt("staffType", 0);
                    String character = staff.optString("character", "").trim();
                    // In MovieBox catalog: staffType == 1 is Actor/Actress; 2 = Director; 3 = Writer.
                    boolean isActor;
                    if (staffType > 0) {
                        isActor = (staffType == 1);
                    } else {
                        isActor = !"director".equalsIgnoreCase(character)
                                && !"writer".equalsIgnoreCase(character)
                                && !"producer".equalsIgnoreCase(character);
                    }
                    if (!isActor) continue;
                    String name = staff.optString("name", "").trim();
                    if (!name.isEmpty() && !"null".equalsIgnoreCase(name)) {
                        orderedActors.add(name);
                    }
                }
            }

            if (sid.isEmpty() && title.isEmpty() && description.isEmpty() && orderedActors.isEmpty()) {
                return null;
            }
            return new MovieSynopsisInfo(sid, subjectType, title, releaseDate, description,
                    new ArrayList<String>(orderedActors));
        } catch (Throwable ignored) {
            return null;
        }
    }

    /**
     * Deterministically serializes the synopsis JSON with "synopsis" FIRST and "actors" SECOND.
     */
    public static String serializeSynopsisJson(String synopsis, List<String> actors) {
        String cleanSynopsis = synopsis != null ? synopsis : "";
        List<String> safeActors = actors != null ? actors : Collections.<String>emptyList();
        StringBuilder sb = new StringBuilder(cleanSynopsis.length() + safeActors.size() * 24 + 48);
        sb.append("{\n");
        sb.append("  \"synopsis\": ");
        appendJsonString(sb, cleanSynopsis);
        sb.append(",\n");
        sb.append("  \"actors\": [");
        if (!safeActors.isEmpty()) {
            sb.append('\n');
            for (int i = 0; i < safeActors.size(); i++) {
                sb.append("    ");
                String actor = safeActors.get(i);
                appendJsonString(sb, actor != null ? actor : "");
                if (i + 1 < safeActors.size()) {
                    sb.append(',');
                }
                sb.append('\n');
            }
            sb.append("  ");
        }
        sb.append("]\n");
        sb.append("}\n");
        return sb.toString();
    }

    private static void appendJsonString(StringBuilder sb, String value) {
        sb.append('"');
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '"':
                    sb.append("\\\"");
                    break;
                case '\\':
                    sb.append("\\\\");
                    break;
                case '\b':
                    sb.append("\\b");
                    break;
                case '\f':
                    sb.append("\\f");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
                case '\t':
                    sb.append("\\t");
                    break;
                default:
                    if (c < 0x20) {
                        sb.append(String.format(java.util.Locale.US, "\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
                    break;
            }
        }
        sb.append('"');
    }

    public static String stripVideoExtension(String nameOrStem) {
        if (nameOrStem == null) return "";
        String s = nameOrStem.trim();
        if (s.isEmpty()) return "";
        int slash = Math.max(s.lastIndexOf('/'), s.lastIndexOf('\\'));
        if (slash >= 0) s = s.substring(slash + 1);
        String lower = s.toLowerCase(java.util.Locale.US);
        for (String ext : new String[]{".mp4", ".mkv", ".webm", ".avi", ".mov", ".json"}) {
            if (lower.endsWith(ext) && s.length() > ext.length()) {
                s = s.substring(0, s.length() - ext.length());
                break;
            }
        }
        return s.trim();
    }

    public static File writeSynopsisFile(File synopsisDir, String videoStem, MovieSynopsisInfo info) {
        if (synopsisDir == null || info == null || !info.isMovie()) return null;
        String stem = stripVideoExtension(videoStem);
        if (stem.isEmpty()) return null;
        try {
            synopsisDir.mkdirs();
            File target = new File(synopsisDir, stem + ".json");
            File tmp = new File(synopsisDir, stem + ".json.tmp");
            byte[] payload = serializeSynopsisJson(info.synopsis, info.actors).getBytes(StandardCharsets.UTF_8);
            FileOutputStream fos = new FileOutputStream(tmp);
            try {
                fos.write(payload);
                fos.getFD().sync();
            } finally {
                fos.close();
            }
            if (!tmp.renameTo(target)) {
                FileOutputStream direct = new FileOutputStream(target);
                try {
                    direct.write(payload);
                    direct.getFD().sync();
                } finally {
                    direct.close();
                }
                tmp.delete();
            }
            return target.isFile() && target.length() > 0 ? target : null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    /**
     * Triggered automatically when DownloadBean.getFileName() resolves a standalone movie filename.
     */
    public static void onMovieDownloadFileNameResolved(
            final Context context,
            final String rawSubjectId,
            final String rawVideoStem) {
        final String sid = cleanSubjectId(rawSubjectId);
        final String stem = stripVideoExtension(rawVideoStem);
        if (sid.isEmpty() || stem.isEmpty()) return;
        if (context == null && testOverrideBaseDir == null) return;
        final File synDir = getSynopsisDir(context);
        if (synDir == null) return;
        final File target = new File(synDir, stem + ".json");
        if (target.isFile() && target.length() > 2) return;
        final String dedupeKey = sid + "|" + target.getAbsolutePath();
        if (!IN_FLIGHT_AUTO.add(dedupeKey)) return;
        SYNOPSIS_POOL.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    if (target.isFile() && target.length() > 2) return;
                    MovieSynopsisInfo info = fetchOrGetCachedSynopsis(
                            sid, new HistoryMatcherRequests.Operation(), false);
                    if (info != null && info.isMovie()) {
                        writeSynopsisFile(synDir, stem, info);
                    }
                } catch (Throwable ignored) {
                } finally {
                    IN_FLIGHT_AUTO.remove(dedupeKey);
                }
            }
        });
    }

    public static MovieSynopsisInfo fetchOrGetCachedSynopsis(
            String rawSubjectId,
            HistoryMatcherRequests.Operation operation,
            boolean forceRefresh) {
        String sid = cleanSubjectId(rawSubjectId);
        if (sid.isEmpty()) return null;
        if (!forceRefresh) {
            MovieSynopsisInfo cached = INFO_CACHE.get(sid);
            if (cached != null) return cached;
        }
        HistoryMatcherRequests.Operation op = operation != null
                ? operation
                : new HistoryMatcherRequests.Operation();
        HistoryMatcherRequests.Budget budget = new HistoryMatcherRequests.Budget(op, 15000L);
        String raw = HistoryMatcherRequests.metadata(sid, 1, false, budget);
        MovieSynopsisInfo parsed = parseSubjectGetJson(raw, sid);
        if (parsed != null && !parsed.subjectId.isEmpty() && parsed.isMovie()) {
            INFO_CACHE.put(parsed.subjectId, parsed);
            if (!parsed.releaseDate.isEmpty() && !parsed.title.isEmpty()) {
                FileNameHelper.recordMetadata(parsed.subjectId, parsed.title, parsed.releaseDate, null, 0, 0, null);
            }
        }
        return parsed;
    }

    public static boolean isMovieEntry(
            DownloadHistoryManager.HistoryEntry entry,
            DownloadHistoryManager.MatchRecord match) {
        if (entry == null || entry.isSeriesType()) return false;
        if (match != null && match.matchedSubjectType == 2) return false;
        return true;
    }

    public static boolean isMatchedMovieEntry(
            DownloadHistoryManager.HistoryEntry entry,
            DownloadHistoryManager.MatchRecord match) {
        if (!isMovieEntry(entry, match) || match == null || match.markedRemoved) return false;
        return !cleanSubjectId(match.subjectId).isEmpty();
    }

    /**
     * Computes the exact <video_stem> (without .mp4 / .json) for a matched movie in History Matcher,
     * matching the exact naming convention produced by FileNameHelper.formatVideoFileName.
     */
    public static String resolveHistoryMovieStem(
            Context context,
            DownloadHistoryManager.HistoryEntry entry,
            DownloadHistoryManager.MatchRecord match,
            MovieSynopsisInfo infoOverride) {
        if (!isMatchedMovieEntry(entry, match)) return "";
        String sid = cleanSubjectId(match.subjectId);
        HistoryResources.Resource firstRes = null;
        if (!match.nativeResources.isEmpty()) {
            firstRes = match.nativeResources.values().iterator().next();
        }
        int res = match.selectedMovieResolution > 0
                ? match.selectedMovieResolution
                : (firstRes != null && firstRes.resolution > 0
                        ? firstRes.resolution
                        : (entry.resolution > 0 ? entry.resolution : 720));

        String displayTitle = (match.matchedTitle != null && !match.matchedTitle.trim().isEmpty())
                ? match.matchedTitle.trim()
                : (infoOverride != null && !infoOverride.title.isEmpty() ? infoOverride.title : entry.cleanTitle);
        String releaseDate = (match.releaseDate != null && !match.releaseDate.trim().isEmpty())
                ? match.releaseDate.trim()
                : (infoOverride != null && !infoOverride.releaseDate.isEmpty()
                        ? infoOverride.releaseDate
                        : (entry.hintYear != null ? entry.hintYear : ""));
        String nativeTitle = firstRes != null ? firstRes.title : "";
        String resourceId = firstRes != null ? firstRes.resourceId : "";

        String computedStem = FileNameHelper.formatVideoFileName(
                false, 0, 0, 0, res, sid, displayTitle, nativeTitle, releaseDate, resourceId);

        // If an actual .mp4 file already exists in "<baseDir>/d/", prefer its exact stem on disk.
        String baseDir = testOverrideBaseDir != null
                ? testOverrideBaseDir
                : DownloadPathInputView.getCurrentOutputDir(context);
        if (baseDir != null && !baseDir.isEmpty()) {
            File videoDir = new File(baseDir, "d");
            File exactMp4 = new File(videoDir, computedStem + ".mp4");
            if (exactMp4.isFile() && exactMp4.length() > 0) {
                return computedStem;
            }
            // Check if an existing synopsis file was saved under a year-enriched variant cached in INFO_CACHE
            MovieSynopsisInfo cached = infoOverride != null ? infoOverride : INFO_CACHE.get(sid);
            if (cached != null && !cached.releaseDate.isEmpty() && releaseDate.isEmpty()) {
                String enriched = FileNameHelper.formatVideoFileName(
                        false, 0, 0, 0, res, sid, displayTitle, nativeTitle, cached.releaseDate, resourceId);
                if (!enriched.isEmpty()) {
                    return enriched;
                }
            }
        }
        return computedStem;
    }

    public static File getExistingMovieSynopsisFile(
            Context context,
            DownloadHistoryManager.HistoryEntry entry,
            DownloadHistoryManager.MatchRecord match) {
        if (!isMatchedMovieEntry(entry, match)) return null;
        File synDir = getSynopsisDir(context);
        if (synDir == null) return null;
        String stem = resolveHistoryMovieStem(context, entry, match, null);
        if (stem.isEmpty()) return null;
        File f = new File(synDir, stem + ".json");
        return f.isFile() && f.length() > 2 ? f : null;
    }

    public static SynopsisStats computeHistoryStats(
            Context context,
            List<DownloadHistoryManager.HistoryEntry> entries) {
        if (entries == null || entries.isEmpty()) {
            return new SynopsisStats(0, 0, 0, 0, 0);
        }
        File synDir = getSynopsisDir(context);
        int totalMovies = 0;
        int matchedMovies = 0;
        int downloaded = 0;
        int unmatched = 0;
        // Deduplicate by target stem so merged same-movie ranks share one <video_stem>.json cleanly
        Set<String> seenStems = new LinkedHashSet<String>();
        Set<String> downloadedStems = new LinkedHashSet<String>();
        for (int i = 0; i < entries.size(); i++) {
            DownloadHistoryManager.HistoryEntry e = entries.get(i);
            if (e == null || e.isSeriesType()) continue;
            DownloadHistoryManager.MatchRecord m = DownloadHistoryManager.getMatchRecord(e.rank);
            if (m != null && m.matchedSubjectType == 2) continue;
            if (m != null && m.markedRemoved) continue;
            totalMovies++;
            if (!isMatchedMovieEntry(e, m)) {
                unmatched++;
                continue;
            }
            String stem = resolveHistoryMovieStem(context, e, m, null);
            if (stem.isEmpty()) {
                unmatched++;
                continue;
            }
            seenStems.add(stem);
            if (synDir != null) {
                File f = new File(synDir, stem + ".json");
                if (f.isFile() && f.length() > 2) {
                    downloadedStems.add(stem);
                }
            }
        }
        matchedMovies = seenStems.size();
        downloaded = downloadedStems.size();
        int remaining = Math.max(0, matchedMovies - downloaded);
        return new SynopsisStats(totalMovies, matchedMovies, downloaded, remaining, unmatched);
    }

    public static void downloadSingleMovieSynopsisAsync(
            final Context context,
            final DownloadHistoryManager.HistoryEntry entry,
            final DownloadHistoryManager.MatchRecord match,
            final boolean forceRefresh,
            final SingleCallback callback) {
        SYNOPSIS_POOL.execute(new Runnable() {
            @Override
            public void run() {
                if (!isMatchedMovieEntry(entry, match)) {
                    postSingle(callback, false, null, "Match this movie to a catalog item first.");
                    return;
                }
                File synDir = getSynopsisDir(context);
                if (synDir == null) {
                    postSingle(callback, false, null, "Synopsis folder is unavailable.");
                    return;
                }
                String sid = cleanSubjectId(match.subjectId);
                MovieSynopsisInfo info = fetchOrGetCachedSynopsis(
                        sid, new HistoryMatcherRequests.Operation(), forceRefresh);
                if (info == null) {
                    postSingle(callback, false, null, "Could not fetch synopsis from catalog. Retry.");
                    return;
                }
                if (!info.isMovie()) {
                    postSingle(callback, false, null, "Skipped: catalog item is a TV series.");
                    return;
                }
                String stem = resolveHistoryMovieStem(context, entry, match, info);
                File written = writeSynopsisFile(synDir, stem, info);
                if (written != null) {
                    postSingle(callback, true, written, "Saved synopsis/" + written.getName());
                } else {
                    postSingle(callback, false, null, "Failed to write synopsis JSON to storage.");
                }
            }
        });
    }

    public static BatchHandle downloadRemainingSynopsesAsync(
            final Context context,
            final List<DownloadHistoryManager.HistoryEntry> entries,
            final BatchCallback callback) {
        final BatchHandle handle = new BatchHandle();
        SYNOPSIS_POOL.execute(new Runnable() {
            @Override
            public void run() {
                File synDir = getSynopsisDir(context);
                int failed = 0;
                String lastTitle = "";
                if (entries != null && synDir != null) {
                    Set<String> processedStems = new LinkedHashSet<String>();
                    for (int i = 0; i < entries.size(); i++) {
                        if (handle.isCancelled()) break;
                        DownloadHistoryManager.HistoryEntry e = entries.get(i);
                        if (e == null || e.isSeriesType()) continue;
                        DownloadHistoryManager.MatchRecord m = DownloadHistoryManager.getMatchRecord(e.rank);
                        if (!isMatchedMovieEntry(e, m)) continue;
                        String preStem = resolveHistoryMovieStem(context, e, m, null);
                        if (preStem.isEmpty() || !processedStems.add(preStem)) continue;
                        File existing = new File(synDir, preStem + ".json");
                        if (existing.isFile() && existing.length() > 2) continue;

                        String sid = cleanSubjectId(m.subjectId);
                        MovieSynopsisInfo info = fetchOrGetCachedSynopsis(sid, handle.netOp, false);
                        if (handle.isCancelled()) break;
                        if (info != null && info.isMovie()) {
                            String finalStem = resolveHistoryMovieStem(context, e, m, info);
                            processedStems.add(finalStem);
                            File out = writeSynopsisFile(synDir, finalStem, info);
                            if (out != null) {
                                lastTitle = !info.title.isEmpty() ? info.title : e.cleanTitle;
                            } else {
                                failed++;
                            }
                        } else {
                            failed++;
                        }
                        SynopsisStats progressStats = computeHistoryStats(context, entries);
                        postBatch(callback, progressStats, lastTitle, failed, false, false);
                    }
                }
                SynopsisStats finalStats = computeHistoryStats(context, entries);
                postBatch(callback, finalStats, lastTitle, failed, true, handle.isCancelled());
            }
        });
        return handle;
    }

    private static void postToMainOrRun(Runnable r) {
        try {
            Class<?> looperCls = Class.forName("android.os.Looper");
            Object mainLooper = looperCls.getMethod("getMainLooper").invoke(null);
            if (mainLooper != null) {
                Class<?> handlerCls = Class.forName("android.os.Handler");
                Object handler = handlerCls.getConstructor(looperCls).newInstance(mainLooper);
                Boolean posted = (Boolean) handlerCls.getMethod("post", Runnable.class).invoke(handler, r);
                if (Boolean.TRUE.equals(posted)) return;
            }
        } catch (Throwable ignored) {}
        r.run();
    }

    private static void postSingle(
            final SingleCallback cb,
            final boolean ok,
            final File file,
            final String msg) {
        if (cb == null) return;
        postToMainOrRun(new Runnable() {
            @Override
            public void run() {
                cb.onComplete(ok, file, msg);
            }
        });
    }

    private static void postBatch(
            final BatchCallback cb,
            final SynopsisStats stats,
            final String lastTitle,
            final int failed,
            final boolean finished,
            final boolean cancelled) {
        if (cb == null) return;
        postToMainOrRun(new Runnable() {
            @Override
            public void run() {
                cb.onProgress(stats, lastTitle, failed, finished, cancelled);
            }
        });
    }
}
