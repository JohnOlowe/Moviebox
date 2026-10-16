package hx;

import android.app.Activity;
import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Manages porting the 485-entry download history from assets/download_history.json
 * into MovieBox's Room database (oneroom-db -> download_table), preserving scroll
 * position in DownloadedListFragment, and linking entries to exact MovieBox catalog
 * Subjects (via background cover sync and interactive user selection with pictures & trailers).
 */
public final class DownloadHistoryManager {

    private static final String TAG = "MovieBoxHistory";
    private static final String PREFS_NAME = "hx_download_history_matches_v1";
    private static final String KEY_SEEDED = "seeded_485_v1";
    private static final long BASE_TIMESTAMP_MS = 1792170000000L; // 2026-10-16T17:00:00Z
    private static final Pattern PAREN_SUFFIX = Pattern.compile("^(.*?)\\s*\\(([^()]+)\\)\\s*$");
    private static final Pattern YEAR_PATTERN = Pattern.compile("\\b(19\\d{2}|20\\d{2})\\b");
    private static final Pattern WATCHED_PCT = Pattern.compile("(\\d+)%");
    private static final Pattern SE_EP_PATTERN = Pattern.compile("(?i)S(\\d+)\\s*E(\\d+)");

    private static final AtomicBoolean INIT_STARTED = new AtomicBoolean(false);
    private static final AtomicBoolean SEEDED_MEM = new AtomicBoolean(false);
    private static final AtomicBoolean BG_SYNC_RUNNING = new AtomicBoolean(false);
    private static volatile Handler mainHandler;

    private static void postMain(Runnable r) {
        try {
            Handler h = mainHandler;
            if (h == null) {
                h = new Handler(Looper.getMainLooper());
                mainHandler = h;
            }
            h.post(r);
        } catch (Throwable ignored) {}
    }

    private static final List<HistoryEntry> ENTRIES = new ArrayList<HistoryEntry>(485);
    private static final Map<Integer, HistoryEntry> ENTRY_BY_RANK = new ConcurrentHashMap<Integer, HistoryEntry>();
    private static final Map<Integer, MatchRecord> MATCH_BY_RANK = new ConcurrentHashMap<Integer, MatchRecord>();
    private static final Set<String> DUPLICATE_CLEAN_TITLES = new HashSet<String>();

    private static volatile Object lastDownloadedFragment;
    private static volatile Object lastDownloadedAdapter;

    public static final class HistoryEntry {
        public final int rank;
        public final String uiTitle;
        public final String rawTitle;
        public final String cleanTitle;
        public final String disambiguationNote;
        public final String hintYear;
        public final String altSearchTitle;
        public final String type; // "Movie", "TV Series", "Movie (Multi-file)", "TV Episode"
        public final int resolution; // 1080, 720, 480, 360, or 0
        public final int episodes; // >= 1
        public final int season;
        public final int singleEp;
        public final String sizeText;
        public final long sizeBytes;
        public final String watchStatus;
        public final long readProgress;
        public final long duration;
        public final String setOrigin;
        public final String firstScreenshot;
        public boolean isDuplicateName;
        public final boolean isPreviewCandidate;

        HistoryEntry(
                int rank,
                String uiTitle,
                String rawTitle,
                String cleanTitle,
                String disambiguationNote,
                String hintYear,
                String altSearchTitle,
                String type,
                int resolution,
                int episodes,
                int season,
                int singleEp,
                String sizeText,
                long sizeBytes,
                String watchStatus,
                long readProgress,
                long duration,
                String setOrigin,
                String firstScreenshot) {
            this.rank = rank;
            this.uiTitle = uiTitle;
            this.rawTitle = rawTitle;
            this.cleanTitle = cleanTitle;
            this.disambiguationNote = disambiguationNote;
            this.hintYear = hintYear;
            this.altSearchTitle = altSearchTitle;
            this.type = type;
            this.resolution = resolution;
            this.episodes = episodes;
            this.season = season;
            this.singleEp = singleEp;
            this.sizeText = sizeText;
            this.sizeBytes = sizeBytes;
            this.watchStatus = watchStatus;
            this.readProgress = readProgress;
            this.duration = duration;
            this.setOrigin = setOrigin;
            this.firstScreenshot = firstScreenshot;
            this.isPreviewCandidate = "Movie".equals(type) && sizeBytes > 0 && sizeBytes < 65L * 1048576L;
        }

        public boolean isSeriesType() {
            return "TV Series".equals(type) || "TV Episode".equals(type);
        }

        public boolean isMultiItemFolder() {
            return ("TV Series".equals(type) || "Movie (Multi-file)".equals(type)) && episodes > 1;
        }

        public int getSubjectType() {
            return isSeriesType() ? 2 : 1;
        }

        public int getDownloadType() {
            return isSeriesType() ? 3 : 2;
        }
    }

    public static final class MatchRecord {
        public String subjectId = "";
        public String matchedTitle = "";
        public String coverUrl = "";
        public String releaseDate = "";
        public String genre = "";
        public String countryName = "";
        public String imdbRate = "";
        public int durationSeconds = 0;
        public int candidateCount = 0;
        public boolean userConfirmed = false;
        public boolean markedRemoved = false;

        public JSONObject toJson() {
            JSONObject o = new JSONObject();
            try {
                o.put("subjectId", subjectId != null ? subjectId : "");
                o.put("matchedTitle", matchedTitle != null ? matchedTitle : "");
                o.put("coverUrl", coverUrl != null ? coverUrl : "");
                o.put("releaseDate", releaseDate != null ? releaseDate : "");
                o.put("genre", genre != null ? genre : "");
                o.put("countryName", countryName != null ? countryName : "");
                o.put("imdbRate", imdbRate != null ? imdbRate : "");
                o.put("durationSeconds", durationSeconds);
                o.put("candidateCount", candidateCount);
                o.put("userConfirmed", userConfirmed);
                o.put("markedRemoved", markedRemoved);
            } catch (Throwable ignored) {}
            return o;
        }

        public static MatchRecord fromJson(String s) {
            if (s == null || s.isEmpty()) return null;
            try {
                JSONObject o = new JSONObject(s);
                MatchRecord r = new MatchRecord();
                r.subjectId = o.optString("subjectId", "");
                r.matchedTitle = o.optString("matchedTitle", "");
                r.coverUrl = o.optString("coverUrl", "");
                r.releaseDate = o.optString("releaseDate", "");
                r.genre = o.optString("genre", "");
                r.countryName = o.optString("countryName", "");
                r.imdbRate = o.optString("imdbRate", "");
                r.durationSeconds = o.optInt("durationSeconds", 0);
                r.candidateCount = o.optInt("candidateCount", 0);
                r.userConfirmed = o.optBoolean("userConfirmed", false);
                r.markedRemoved = o.optBoolean("markedRemoved", false);
                return r;
            } catch (Throwable t) {
                return null;
            }
        }
    }

    public static final class CandidateSubject {
        public String subjectId = "";
        public String title = "";
        public int subjectType = 1; // 1=Movie, 2=TV Series
        public String releaseDate = "";
        public String countryName = "";
        public String genre = "";
        public String imdbRate = "";
        public String description = "";
        public int durationSeconds = 0;
        public int totalEpisodes = 0;
        public String coverUrl = "";
        public String thumbnailUrl = "";
        public final List<String> pictureUrls = new ArrayList<String>();
        public String trailerUrl = "";
        public String resolutionSummary = "";

        public String getYear() {
            String y = FileNameHelper.extractYear(releaseDate);
            return y != null ? y : "";
        }

        public String getTypeBadge() {
            if (subjectType == 2) return "TV SERIES";
            if (subjectType == 1) return "MOVIE";
            return "VIDEO";
        }
    }

    private DownloadHistoryManager() {}

    public static void ensureInitializedAsync() {
        if (!INIT_STARTED.compareAndSet(false, true)) {
            return;
        }
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Context ctx = getAppContext();
                    for (int i = 0; i < 25 && ctx == null; i++) {
                        Thread.sleep(200L);
                        ctx = getAppContext();
                    }
                    if (ctx != null) {
                        ensureLoaded(ctx);
                        ensureSeeded(ctx, false);
                        startBackgroundCoverSync(ctx);
                    }
                } catch (Throwable tr) {
                    Log.e(TAG, "ensureInitializedAsync failed", tr);
                }
            }
        }, "mb-history-init");
        t.setDaemon(true);
        t.start();
    }

    public static Context getAppContext() {
        try {
            Application app = com.blankj.utilcode.util.Utils.a();
            if (app != null) return app;
        } catch (Throwable ignored) {}
        try {
            Class<?> atClass = Class.forName("android.app.ActivityThread");
            Method m = atClass.getDeclaredMethod("currentApplication");
            m.setAccessible(true);
            Object app = m.invoke(null);
            if (app instanceof Context) return (Context) app;
        } catch (Throwable ignored) {}
        return null;
    }

    public static synchronized List<HistoryEntry> getEntries(Context context) {
        if (context == null) context = getAppContext();
        ensureLoaded(context);
        return new ArrayList<HistoryEntry>(ENTRIES);
    }

    public static HistoryEntry getEntryByRank(int rank) {
        ensureLoaded(getAppContext());
        return ENTRY_BY_RANK.get(Integer.valueOf(rank));
    }

    public static MatchRecord getMatchRecord(int rank) {
        ensureLoaded(getAppContext());
        return MATCH_BY_RANK.get(Integer.valueOf(rank));
    }

    public static synchronized void ensureLoaded(Context context) {
        if (!ENTRIES.isEmpty()) return;
        if (context == null) context = getAppContext();
        if (context == null) return;
        try {
            InputStream in = context.getAssets().open("download_history.json");
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[16384];
            int n;
            while ((n = in.read(buf)) > 0) {
                bos.write(buf, 0, n);
            }
            in.close();
            String jsonStr = new String(bos.toByteArray(), StandardCharsets.UTF_8);
            JSONArray arr = new JSONArray(jsonStr);

            Map<String, Integer> titleCounts = new HashMap<String, Integer>();
            List<HistoryEntry> parsed = new ArrayList<HistoryEntry>(arr.length());

            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                int rank = o.optInt("rank", i + 1);
                String uiTitle = o.optString("ui_title", "").trim();
                String rawTitle = o.optString("title", uiTitle).trim();
                String type = o.optString("type", "Movie").trim();
                String resStr = o.isNull("resolution") ? "" : o.optString("resolution", "").trim();
                int res = parseResolutionInt(resStr);

                int episodes = 1;
                int season = 1;
                int singleEp = 0;
                Object epObj = o.opt("episodes");
                if (epObj instanceof Number) {
                    episodes = Math.max(1, ((Number) epObj).intValue());
                } else if (epObj instanceof String) {
                    String epStr = ((String) epObj).trim();
                    Matcher mSeEp = SE_EP_PATTERN.matcher(epStr);
                    if (mSeEp.find()) {
                        season = parseIntSafe(mSeEp.group(1), 1);
                        singleEp = parseIntSafe(mSeEp.group(2), 1);
                    } else {
                        episodes = Math.max(1, parseIntSafe(epStr, 1));
                    }
                }

                String cleanTitle = rawTitle;
                String disambigNote = "";
                String hintYear = "";
                String altSearch = "";

                Matcher mParen = PAREN_SUFFIX.matcher(rawTitle);
                if (mParen.matches()) {
                    String prefix = mParen.group(1).trim();
                    String inside = mParen.group(2).trim();
                    if (!prefix.isEmpty()) {
                        cleanTitle = prefix;
                        disambigNote = inside;
                        Matcher mYear = YEAR_PATTERN.matcher(inside);
                        if (mYear.find() && inside.length() == 4) {
                            hintYear = mYear.group(1);
                        } else if (!inside.toLowerCase(Locale.US).contains("episode")
                                && !inside.toLowerCase(Locale.US).contains("multi-file")
                                && !inside.toLowerCase(Locale.US).contains("entry")
                                && !inside.toLowerCase(Locale.US).endsWith("gb")
                                && !inside.toLowerCase(Locale.US).endsWith("mb")
                                && !inside.toLowerCase(Locale.US).endsWith("p")) {
                            altSearch = inside;
                        }
                    }
                }
                if (cleanTitle.endsWith("[CAM]")) {
                    altSearch = cleanTitle.substring(0, cleanTitle.length() - 5).trim();
                }

                String sizeText = o.optString("size", "0.0MB").trim();
                long sizeBytes = parseSizeToExactBytes(sizeText);

                String watchStatus = o.optString("watch_status", "Not open").trim();
                long duration = 100000L;
                long readProgress = 0L;
                if ("Finished".equalsIgnoreCase(watchStatus) || "Completed".equalsIgnoreCase(watchStatus)) {
                    readProgress = 100000L;
                } else {
                    Matcher mPct = WATCHED_PCT.matcher(watchStatus);
                    if (mPct.find()) {
                        int pct = parseIntSafe(mPct.group(1), 0);
                        if (pct > 0 && pct < 100) {
                            readProgress = pct * 1000L + 500L;
                        } else if (pct >= 100) {
                            readProgress = 100000L;
                        }
                    }
                }

                String setOrigin = o.optString("set_origin", "");
                String firstShot = "";
                JSONArray shots = o.optJSONArray("screenshots");
                if (shots != null && shots.length() > 0) {
                    firstShot = shots.optString(0, "");
                }

                HistoryEntry entry = new HistoryEntry(
                        rank, uiTitle, rawTitle, cleanTitle, disambigNote, hintYear, altSearch,
                        type, res, episodes, season, singleEp, sizeText, sizeBytes,
                        watchStatus, readProgress, duration, setOrigin, firstShot);
                parsed.add(entry);
                ENTRY_BY_RANK.put(Integer.valueOf(rank), entry);

                String normKey = cleanTitle.toLowerCase(Locale.US);
                Integer prev = titleCounts.get(normKey);
                titleCounts.put(normKey, Integer.valueOf(prev == null ? 1 : prev.intValue() + 1));
            }

            for (int i = 0; i < parsed.size(); i++) {
                HistoryEntry e = parsed.get(i);
                String normKey = e.cleanTitle.toLowerCase(Locale.US);
                Integer cnt = titleCounts.get(normKey);
                if ((cnt != null && cnt.intValue() > 1) || !e.disambiguationNote.isEmpty()) {
                    e.isDuplicateName = true;
                    DUPLICATE_CLEAN_TITLES.add(normKey);
                }
            }

            ENTRIES.addAll(parsed);
            loadSavedMatches(context);
            Log.i(TAG, "Loaded " + ENTRIES.size() + " download history entries from assets");
        } catch (Throwable t) {
            Log.e(TAG, "Failed to load assets/download_history.json", t);
        }
    }

    private static void loadSavedMatches(Context context) {
        if (context == null) return;
        try {
            SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            for (int i = 0; i < ENTRIES.size(); i++) {
                int rank = ENTRIES.get(i).rank;
                String raw = sp.getString("match_" + rank, null);
                if (raw != null) {
                    MatchRecord rec = MatchRecord.fromJson(raw);
                    if (rec != null) {
                        MATCH_BY_RANK.put(Integer.valueOf(rank), rec);
                        if (!rec.subjectId.isEmpty() && !rec.releaseDate.isEmpty()) {
                            FileNameHelper.recordMetadata(
                                    rec.subjectId, ENTRIES.get(i).cleanTitle, rec.releaseDate, null, 0, 0, null);
                        }
                    }
                }
            }
        } catch (Throwable ignored) {}
    }

    private static void saveMatchRecord(Context context, int rank, MatchRecord rec) {
        if (rec == null) return;
        MATCH_BY_RANK.put(Integer.valueOf(rank), rec);
        if (context == null) context = getAppContext();
        if (context == null) return;
        try {
            SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            sp.edit().putString("match_" + rank, rec.toJson().toString()).apply();
        } catch (Throwable ignored) {}
    }

    /**
     * Converts a formatted size string like "793.0MB" or "1.2GB" into exact bytes
     * so that MovieBox's oh.b.a(bytes, 1) formats back to the identical string.
     */
    public static long parseSizeToExactBytes(String sizeText) {
        if (sizeText == null || sizeText.isEmpty()) return 0L;
        String s = sizeText.trim().toUpperCase(Locale.US);
        try {
            if (s.endsWith("GB")) {
                double val = Double.parseDouble(s.substring(0, s.length() - 2).trim());
                return Math.round(val * 1073741824.0d);
            } else if (s.endsWith("MB")) {
                double val = Double.parseDouble(s.substring(0, s.length() - 2).trim());
                return Math.round(val * 1048576.0d);
            } else if (s.endsWith("KB")) {
                double val = Double.parseDouble(s.substring(0, s.length() - 2).trim());
                return Math.round(val * 1024.0d);
            }
        } catch (Throwable ignored) {}
        return 0L;
    }

    private static int parseResolutionInt(String resStr) {
        if (resStr == null || resStr.isEmpty()) return 0;
        String s = resStr.trim().toUpperCase(Locale.US);
        if (s.endsWith("P")) {
            s = s.substring(0, s.length() - 1).trim();
        }
        return parseIntSafe(s, 0);
    }

    private static int parseIntSafe(String s, int def) {
        if (s == null || s.isEmpty()) return def;
        try {
            return Integer.parseInt(s.trim());
        } catch (Throwable t) {
            return def;
        }
    }

    /**
     * Returns the subjectId stored on DownloadBean for a given rank.
     * Appends "#<rank>" when duplicate titles share a catalog subjectId so
     * DownloadViewModel$getDownloadedList$1 never collapses distinct ranks together.
     */
    public static String getBeanSubjectIdForRank(HistoryEntry entry, MatchRecord match) {
        if (entry == null) return "ported_0";
        if (match != null && match.subjectId != null && !match.subjectId.isEmpty() && !match.markedRemoved) {
            String cleanSid = match.subjectId;
            int hash = cleanSid.indexOf('#');
            if (hash > 0) cleanSid = cleanSid.substring(0, hash);
            // Always append #<rank> so every rank #1..#485 stays a distinct group in DownloadedListFragment,
            // while AppPatch / CloudFrontPlayInfoClient / DashServer strip #<rank> for all backend calls.
            return cleanSid + "#" + entry.rank;
        }
        return "ported_" + entry.rank;
    }

    public static int extractRankFromBean(Object beanObj) {
        if (beanObj == null) return -1;
        try {
            com.transsion.baselib.db.download.DownloadBean bean =
                    (com.transsion.baselib.db.download.DownloadBean) beanObj;
            String resId = bean.getResourceId();
            if (resId != null && resId.startsWith("ported_res_")) {
                String rest = resId.substring("ported_res_".length());
                int us = rest.indexOf('_');
                String rankStr = us > 0 ? rest.substring(0, us) : rest;
                return parseIntSafe(rankStr, -1);
            }
            String sid = bean.getSubjectId();
            if (sid != null) {
                if (sid.startsWith("ported_")) {
                    return parseIntSafe(sid.substring("ported_".length()), -1);
                }
                int hash = sid.indexOf('#');
                if (hash > 0) {
                    return parseIntSafe(sid.substring(hash + 1), -1);
                }
            }
            String url = bean.getUrl();
            if (url != null) {
                int idx = url.indexOf("histRank=");
                if (idx >= 0) {
                    String sub = url.substring(idx + "histRank=".length());
                    int amp = sub.indexOf('&');
                    return parseIntSafe(amp > 0 ? sub.substring(0, amp) : sub, -1);
                }
            }
        } catch (Throwable ignored) {}
        return -1;
    }

    /**
     * Seeds all 485 entries into Room's oneroom-db (download_table) and DownloadEsHelper's cache.
     */
    public static synchronized void ensureSeeded(Context context, boolean forceReseed) {
        if (context == null) context = getAppContext();
        if (context == null) return;
        ensureLoaded(context);
        if (ENTRIES.isEmpty()) return;
        if (!forceReseed && SEEDED_MEM.get()) return;

        try {
            SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            boolean alreadySeeded = sp.getBoolean(KEY_SEEDED, false);

            com.transsion.baselib.db.AppDatabase appDb =
                    com.transsion.baselib.db.AppDatabase.p.b(context);
            a4.d writableDb = appDb.z().getWritableDatabase();

            // Check if ported rows already exist in download_table
            int existingPorted = 0;
            android.database.Cursor cursor = null;
            try {
                cursor = writableDb.i0(
                        "SELECT COUNT(*) FROM download_table WHERE resourceId LIKE 'ported_res_%'");
                if (cursor != null && cursor.moveToFirst()) {
                    existingPorted = cursor.getInt(0);
                }
            } catch (Throwable ignored) {
            } finally {
                if (cursor != null) {
                    try { cursor.close(); } catch (Throwable ignored) {}
                }
            }

            if (!forceReseed && alreadySeeded && existingPorted >= 485) {
                populateEsHelperCacheFromEntries();
                SEEDED_MEM.set(true);
                return;
            }

            String rootDir = "/storage/emulated/0/Android/data/com.community.oneroon/files/Download/d";
            try {
                String d = lj.b.a.e();
                if (d != null && !d.isEmpty()) rootDir = d;
            } catch (Throwable ignored) {}

            ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();

            writableDb.A(); // beginTransaction
            try {
                for (int i = 0; i < ENTRIES.size(); i++) {
                    HistoryEntry entry = ENTRIES.get(i);
                    MatchRecord match = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
                    writeEntryRowsToDb(writableDb, esMap, rootDir, entry, match);
                }
                writableDb.L(); // setTransactionSuccessful
            } finally {
                writableDb.Y(); // endTransaction
            }

            sp.edit().putBoolean(KEY_SEEDED, true).apply();
            SEEDED_MEM.set(true);
            Log.i(TAG, "Seeded all 485 download history entries into oneroom-db download_table");
            postDownloadRefreshEvent();
        } catch (Throwable t) {
            Log.e(TAG, "ensureSeeded failed", t);
        }
    }

    private static void populateEsHelperCacheFromEntries() {
        try {
            ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();
            if (esMap == null) return;
            String rootDir = "/storage/emulated/0/Android/data/com.community.oneroon/files/Download/d";
            try {
                String d = lj.b.a.e();
                if (d != null && !d.isEmpty()) rootDir = d;
            } catch (Throwable ignored) {}
            for (int i = 0; i < ENTRIES.size(); i++) {
                HistoryEntry entry = ENTRIES.get(i);
                MatchRecord match = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
                int epCount = entry.isMultiItemFolder() ? entry.episodes : 1;
                for (int epIdx = 1; epIdx <= epCount; epIdx++) {
                    String resId = "ported_res_" + entry.rank + "_" + epIdx;
                    if (!esMap.containsKey(resId)) {
                        com.transsion.baselib.db.download.DownloadBean bean =
                                buildDownloadBeanForEpisode(rootDir, entry, match, epIdx, epCount);
                        esMap.put(resId, bean);
                    }
                }
            }
        } catch (Throwable ignored) {}
    }

    private static void writeEntryRowsToDb(
            a4.d writableDb,
            ConcurrentHashMap<Object, Object> esMap,
            String rootDir,
            HistoryEntry entry,
            MatchRecord match) {
        int epCount = entry.isMultiItemFolder() ? entry.episodes : 1;
        for (int epIdx = 1; epIdx <= epCount; epIdx++) {
            com.transsion.baselib.db.download.DownloadBean bean =
                    buildDownloadBeanForEpisode(rootDir, entry, match, epIdx, epCount);
            ContentValues cv = toContentValues(bean);
            writableDb.j0("download_table", 5, cv); // 5 = CONFLICT_REPLACE
            if (esMap != null) {
                esMap.put(bean.getResourceId(), bean);
            }
        }
    }

    public static com.transsion.baselib.db.download.DownloadBean buildDownloadBeanForEpisode(
            String rootDir,
            HistoryEntry entry,
            MatchRecord match,
            int epIdx,
            int epCount) {
        String beanSubjectId = getBeanSubjectIdForRank(entry, match);
        int se = 0;
        int ep = 0;
        if ("TV Episode".equals(entry.type)) {
            se = entry.season > 0 ? entry.season : 1;
            ep = entry.singleEp > 0 ? entry.singleEp : 18;
        } else if (entry.isMultiItemFolder()) {
            se = 1;
            ep = epIdx;
        }

        long epSize;
        if (epCount <= 1) {
            epSize = entry.sizeBytes;
        } else {
            long base = entry.sizeBytes / epCount;
            long rem = entry.sizeBytes - (base * epCount);
            epSize = (epIdx == 1) ? (base + rem) : base;
        }

        int res = entry.resolution;
        int dlRes = res > 0 ? res : 720;
        String url = DashServer.buildUrl(beanSubjectId, se, ep, dlRes, epSize, "")
                + "&histRank=" + entry.rank + "&histEp=" + epIdx;
        String resourceId = "ported_res_" + entry.rank + "_" + epIdx;
        String postId = "ported_post_" + entry.rank;
        String cover = (match != null && match.coverUrl != null) ? match.coverUrl : "";
        String releaseDate = (match != null && match.releaseDate != null && !match.releaseDate.isEmpty())
                ? match.releaseDate
                : (entry.hintYear != null ? entry.hintYear : "");
        String genre = (match != null && match.genre != null) ? match.genre : "";
        String country = (match != null && match.countryName != null) ? match.countryName : "";
        String imdb = (match != null && match.imdbRate != null) ? match.imdbRate : "";
        int durSec = (match != null && match.durationSeconds > 0) ? match.durationSeconds : 0;

        String safeFileToken = FileNameHelper.cleanSubjectToken(entry.cleanTitle);
        if (safeFileToken.isEmpty()) safeFileToken = "Movie_" + entry.rank;
        String fileName = epCount > 1
                ? (safeFileToken + "_S01E" + epIdx + "_rank" + entry.rank + ".mp4")
                : (safeFileToken + "_rank" + entry.rank + ".mp4");
        String path = new File(rootDir, fileName).getAbsolutePath();

        // Chronological timestamp: Rank #1 has highest timestamp, Rank #485 has lowest.
        long updateTs = BASE_TIMESTAMP_MS - (entry.rank * 60000L) - epIdx;

        int epse = (se > 0 || ep > 0) ? (se * 100 + ep) : 0;
        int totalEp = "TV Episode".equals(entry.type) ? Math.max(20, ep) : epCount;

        com.transsion.baselib.db.download.DownloadBean bean =
                new com.transsion.baselib.db.download.DownloadBean(
                        url,                        // url
                        resourceId,                 // resourceId
                        entry.cleanTitle,           // name
                        cover,                      // cover
                        Long.valueOf(epSize),       // size
                        postId,                     // postId (non-empty -> isInnerRes() == true)
                        entry.sizeText,             // sizeFormat
                        path,                       // path (non-existent -> "File does not exist")
                        Long.valueOf(entry.duration), // duration (100000L)
                        Long.valueOf(updateTs),     // updateTimeStamp
                        epSize,                     // progress
                        1,                          // supportRanges
                        5,                          // status (5 = COMPLETED)
                        entry.getDownloadType(),    // type (2=Movie, 3=Series)
                        entry.readProgress,         // readProgress
                        updateTs,                   // createAt
                        entry.readProgress > 0 ? 1 : 0, // isRead
                        epse,                       // epse
                        ep,                         // ep
                        se,                         // se
                        res,                        // resolution
                        0,                          // resourcePosition
                        res > 0 ? 1 : 0,            // multiresolution
                        1920,                       // videoWidth
                        1080,                       // videoHeight
                        0,                          // downloadErrorCount
                        1,                          // subtitleStarted
                        beanSubjectId,              // subjectId
                        "download_history",         // pageFrom
                        "download_history",         // lastPageFrom
                        entry.cleanTitle,           // subjectName
                        updateTs,                   // lastPlayTimeStamp
                        1,                          // fileType (1 = VIDEO)
                        totalEp,                    // totalEpisode
                        "",                         // uploadBy
                        url,                        // sourceUrl
                        updateTs,                   // urlCreateAt
                        "",                         // subtitleSelectId
                        resourceId,                 // taskId
                        0L,                         // sessionTime
                        1,                          // reportStatus
                        0L,                         // downloadHeaderSize
                        rootDir,                    // rootPath
                        0,                          // rootPathType
                        cover,                      // thumbnail
                        "",                         // averageHueLight
                        false,                      // isTransferFailed
                        false,                      // isClosedTransferFailed
                        entry.getSubjectType(),     // subjectType (1=Movie, 2=Series)
                        genre,                      // genre
                        Integer.valueOf(durSec),    // subjectDurationSeconds
                        "",                         // currentDubLanName
                        "",                         // currentDubLanCode
                        "",                         // ops
                        "",                         // restrictLevel
                        releaseDate,                // releaseDate
                        country,                    // countryName
                        Integer.valueOf(se > 0 ? se : 1), // seNum
                        "",                         // subtitles
                        imdb,                       // imdbRate
                        Long.valueOf(0L),           // lastAdStartTimeStamp
                        Long.valueOf(0L),           // lastAdEndTimeStamp
                        "",                         // subtitleIdType
                        null,                       // ugcVideoCollectionId
                        null,                       // ugcVideoId
                        null,                       // ugcVideoName
                        null,                       // ugcVideoCollectionName
                        Integer.valueOf(0),         // ugcVideoPosition
                        null,                       // ugcVideoType
                        Integer.valueOf(0),         // ugcCateLev1Id
                        Integer.valueOf(0),         // ugcCateLev2Id
                        Integer.valueOf(0),         // ugcCateLev3Id
                        Integer.valueOf(0),         // ugcCateLev4Id
                        null,                       // ugcVideoTrackId
                        null,                       // ugcVideoParentVideoId
                        null,                       // ugcVideoParentTrackId
                        null,                       // ugcVideoEpTitle
                        false,                      // ugcVideoIsVertical
                        null,                       // originData
                        ""                          // kidId
                );
        return bean;
    }

    private static ContentValues toContentValues(com.transsion.baselib.db.download.DownloadBean b) {
        ContentValues cv = new ContentValues();
        cv.put("url", b.getUrl());
        cv.put("resourceId", b.getResourceId());
        cv.put("name", b.getName());
        cv.put("cover", b.getCover());
        cv.put("size", b.getSize());
        cv.put("postId", b.getPostId());
        cv.put("sizeFormat", b.getSizeFormat());
        cv.put("path", b.getPath());
        cv.put("duration", b.getDuration());
        cv.put("updateTimeStamp", b.getUpdateTimeStamp());
        cv.put("progress", Long.valueOf(b.getProgress()));
        cv.put("supportRanges", Integer.valueOf(b.getSupportRanges()));
        cv.put("status", Integer.valueOf(b.getStatus()));
        cv.put("type", Integer.valueOf(b.getType()));
        cv.put("readProgress", Long.valueOf(b.getReadProgress()));
        cv.put("createAt", Long.valueOf(b.getCreateAt()));
        cv.put("isRead", Integer.valueOf(b.isRead()));
        cv.put("episode", Integer.valueOf(b.getEpse()));
        cv.put("ep", Integer.valueOf(b.getEp()));
        cv.put("se", Integer.valueOf(b.getSe()));
        cv.put("resolution", Integer.valueOf(b.getResolution()));
        cv.put("resourcePosition", Integer.valueOf(b.getResourcePosition()));
        cv.put("multiresolution", Integer.valueOf(b.getMultiresolution()));
        cv.put("videoWidth", Integer.valueOf(b.getVideoWidth()));
        cv.put("videoHeight", Integer.valueOf(b.getVideoHeight()));
        cv.put("downloadErrorCount", Integer.valueOf(b.getDownloadErrorCount()));
        cv.put("subtitleStarted", Integer.valueOf(b.getSubtitleStarted()));
        cv.put("subjectId", b.getSubjectId());
        cv.put("pageFrom", b.getPageFrom());
        cv.put("lastPageFrom", b.getLastPageFrom());
        cv.put("subjectName", b.getSubjectName());
        cv.put("lastPlayTimeStamp", Long.valueOf(b.getLastPlayTimeStamp()));
        cv.put("fileType", Integer.valueOf(b.getFileType()));
        cv.put("totalEpisode", Integer.valueOf(b.getTotalEpisode()));
        cv.put("uploadBy", b.getUploadBy());
        cv.put("sourceUrl", b.getSourceUrl());
        cv.put("urlCreateAt", Long.valueOf(b.getUrlCreateAt()));
        cv.put("subtitleSelectId", b.getSubtitleSelectId());
        cv.put("taskId", b.getTaskId());
        cv.put("sessionTime", Long.valueOf(b.getSessionTime()));
        cv.put("reportStatus", Integer.valueOf(b.getReportStatus()));
        cv.put("downloadHeaderSize", Long.valueOf(b.getDownloadHeaderSize()));
        cv.put("rootPath", b.getRootPath());
        cv.put("rootPathType", Integer.valueOf(b.getRootPathType()));
        cv.put("thumbnail", b.getThumbnail());
        cv.put("averageHueLight", b.getAverageHueLight());
        cv.put("isTransferFailed", Integer.valueOf(b.isTransferFailed() ? 1 : 0));
        cv.put("isClosedTransferFailed", Integer.valueOf(b.isClosedTransferFailed() ? 1 : 0));
        cv.put("subjectType", Integer.valueOf(b.getSubjectType()));
        cv.put("genre", b.getGenre());
        cv.put("subjectDurationSeconds", b.getSubjectDurationSeconds());
        cv.put("currentDubLanName", b.getCurrentDubLanName());
        cv.put("currentDubLanCode", b.getCurrentDubLanCode());
        cv.put("ops", b.getOps());
        cv.put("restrictLevel", b.getRestrictLevel());
        cv.put("releaseDate", b.getReleaseDate());
        cv.put("countryName", b.getCountryName());
        cv.put("seNum", b.getSeNum());
        cv.put("subtitles", b.getSubtitles());
        cv.put("imdbRate", b.getImdbRate());
        cv.put("lastAdStartTimeStamp", b.getLastAdStartTimeStamp());
        cv.put("lastAdEndTimeStamp", b.getLastAdEndTimeStamp());
        cv.put("subtitleIdType", b.getSubtitleIdType());
        cv.putNull("ugcVideoCollectionId");
        cv.putNull("ugcVideoId");
        cv.putNull("ugcVideoName");
        cv.putNull("ugcVideoCollectionName");
        cv.put("ugcVideoPosition", Integer.valueOf(0));
        cv.putNull("ugcVideoType");
        cv.put("ugcCateLev1Id", Integer.valueOf(0));
        cv.put("ugcCateLev2Id", Integer.valueOf(0));
        cv.put("ugcCateLev3Id", Integer.valueOf(0));
        cv.put("ugcCateLev4Id", Integer.valueOf(0));
        cv.putNull("ugcVideoTrackId");
        cv.putNull("ugcVideoParentVideoId");
        cv.putNull("ugcVideoParentTrackId");
        cv.putNull("ugcVideoEpTitle");
        cv.put("ugcVideoIsVertical", Integer.valueOf(0));
        cv.putNull("originData");
        cv.put("kidId", "");
        return cv;
    }

    @SuppressWarnings("unchecked")
    private static ConcurrentHashMap<Object, Object> getEsHelperMainMap() {
        try {
            com.transsnet.downloader.manager.DownloadEsHelper helper =
                    com.transsnet.downloader.manager.DownloadEsHelper.m.a();
            Field aField = helper.getClass().getDeclaredField("a");
            aField.setAccessible(true);
            return (ConcurrentHashMap<Object, Object>) aField.get(helper);
        } catch (Throwable t) {
            return null;
        }
    }

    /**
     * Unified bridge entrypoint invoked from SplashActivity.X(Object, Object, Object) in classes8.dex.
     *
     * Case 1: a is DownloadListBaseFragment, b is Adapter (k), c is List<DownloadBean>
     *         -> Scroll-preserving list update + latest match enrichment.
     * Case 2: a is ly.f (DownloadedHolder), b is BaseViewHolder, c is DownloadBean
     *         -> Per-row poster click & long-press listener to open DownloadHistoryPortDialog.
     */
    public static void dispatchHook(Object a, Object b, Object c) {
        try {
            if (c instanceof List) {
                onUpdateDownloadedList(a, b, (List<?>) c);
            } else if (c instanceof com.transsion.baselib.db.download.DownloadBean) {
                onBindDownloadedItem(a, b, (com.transsion.baselib.db.download.DownloadBean) c);
            }
        } catch (Throwable t) {
            Log.e(TAG, "dispatchHook error", t);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onUpdateDownloadedList(Object fragment, Object adapterObj, List<?> newList) {
        if (adapterObj == null || newList == null) return;
        ensureInitializedAsync();
        lastDownloadedFragment = fragment;
        lastDownloadedAdapter = adapterObj;

        // Enrich any ported DownloadBeans in newList with latest matched cover/metadata
        for (int i = 0; i < newList.size(); i++) {
            Object item = newList.get(i);
            if (item instanceof com.transsion.baselib.db.download.DownloadBean) {
                com.transsion.baselib.db.download.DownloadBean bean =
                        (com.transsion.baselib.db.download.DownloadBean) item;
                int rank = extractRankFromBean(bean);
                if (rank > 0) {
                    HistoryEntry entry = getEntryByRank(rank);
                    MatchRecord match = getMatchRecord(rank);
                    if (entry != null && match != null) {
                        applyMatchFieldsToBean(bean, entry, match);
                    }
                }
            }
        }

        try {
            com.chad.library.adapter.base.BaseQuickAdapter adapter =
                    (com.chad.library.adapter.base.BaseQuickAdapter) adapterObj;
            List currentData = adapter.getData();

            androidx.recyclerview.widget.RecyclerView rv = findRecyclerViewInFragment(fragment);
            int savedPos = -1;
            int savedOffset = 0;
            androidx.recyclerview.widget.LinearLayoutManager lm = null;

            if (rv != null && rv.getLayoutManager() instanceof androidx.recyclerview.widget.LinearLayoutManager) {
                lm = (androidx.recyclerview.widget.LinearLayoutManager) rv.getLayoutManager();
                savedPos = lm.findFirstVisibleItemPosition();
                if (savedPos >= 0) {
                    View firstChild = lm.findViewByPosition(savedPos);
                    if (firstChild != null) {
                        savedOffset = firstChild.getTop() - rv.getPaddingTop();
                    }
                }
            }

            // If the list size is identical and non-empty (e.g. background refresh or resume),
            // update items in-place without calling notifyDataSetChanged() so active scrolling
            // is never interrupted or snapped back to the top!
            if (currentData != null && !currentData.isEmpty() && currentData.size() == newList.size()) {
                boolean sameSequence = true;
                for (int i = 0; i < currentData.size(); i++) {
                    Object oldItem = currentData.get(i);
                    Object newItem = newList.get(i);
                    int r1 = extractRankFromBean(oldItem);
                    int r2 = extractRankFromBean(newItem);
                    if (r1 > 0 || r2 > 0) {
                        if (r1 != r2) {
                            sameSequence = false;
                            break;
                        }
                    } else if (oldItem == null || !oldItem.equals(newItem)) {
                        sameSequence = false;
                        break;
                    }
                }
                if (sameSequence) {
                    for (int i = 0; i < newList.size(); i++) {
                        currentData.set(i, newList.get(i));
                    }
                    return;
                }
            }

            adapter.n1((java.util.Collection) newList);

            if (lm != null && savedPos > 0 && savedPos < newList.size()) {
                final androidx.recyclerview.widget.LinearLayoutManager finalLm = lm;
                final int finalPos = savedPos;
                final int finalOffset = savedOffset;
                finalLm.scrollToPositionWithOffset(finalPos, finalOffset);
                if (rv != null) {
                    rv.post(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                finalLm.scrollToPositionWithOffset(finalPos, finalOffset);
                            } catch (Throwable ignored) {}
                        }
                    });
                }
            }
        } catch (Throwable t) {
            Log.e(TAG, "onUpdateDownloadedList fallback", t);
        }
    }

    private static androidx.recyclerview.widget.RecyclerView findRecyclerViewInFragment(Object fragment) {
        if (fragment == null) return null;
        try {
            Method getVb = fragment.getClass().getMethod("getMViewBinding");
            Object vb = getVb.invoke(fragment);
            if (vb != null) {
                Field[] fields = vb.getClass().getDeclaredFields();
                for (int i = 0; i < fields.length; i++) {
                    Field f = fields[i];
                    if (androidx.recyclerview.widget.RecyclerView.class.isAssignableFrom(f.getType())) {
                        f.setAccessible(true);
                        Object rv = f.get(vb);
                        if (rv instanceof androidx.recyclerview.widget.RecyclerView) {
                            return (androidx.recyclerview.widget.RecyclerView) rv;
                        }
                    }
                }
            }
        } catch (Throwable ignored) {}
        return null;
    }

    public static void onBindDownloadedItem(
            Object holderProvider,
            Object baseViewHolderObj,
            final com.transsion.baselib.db.download.DownloadBean bean) {
        if (baseViewHolderObj == null || bean == null) return;
        final int rank = extractRankFromBean(bean);
        if (rank <= 0) return;

        final HistoryEntry entry = getEntryByRank(rank);
        MatchRecord match = getMatchRecord(rank);
        if (entry != null && match != null) {
            applyMatchFieldsToBean(bean, entry, match);
        }

        try {
            final com.chad.library.adapter.base.viewholder.BaseViewHolder holder =
                    (com.chad.library.adapter.base.viewholder.BaseViewHolder) baseViewHolderObj;
            final View itemView = holder.itemView;
            if (itemView == null) return;

            // Long-pressing any ported row opens the Interactive Search & Select Dialog (Pictures & Trailers)
            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    DownloadHistoryPortDialog.showForRank(v.getContext(), rank);
                    return true;
                }
            });

            // Tapping the poster thumbnail (iv_cover) on the left opens the Interactive Search & Select Dialog
            View coverView = holder.getView(com.transsnet.downloader.R$id.iv_cover);
            if (coverView != null) {
                coverView.setClickable(true);
                coverView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        DownloadHistoryPortDialog.showForRank(v.getContext(), rank);
                    }
                });
            }
        } catch (Throwable ignored) {}
    }

    private static void applyMatchFieldsToBean(
            com.transsion.baselib.db.download.DownloadBean bean,
            HistoryEntry entry,
            MatchRecord match) {
        if (bean == null || entry == null || match == null) return;
        String expectedSid = getBeanSubjectIdForRank(entry, match);
        bean.setSubjectId(expectedSid);
        if (match.coverUrl != null && !match.coverUrl.isEmpty()) {
            bean.setCover(match.coverUrl);
            bean.setThumbnail(match.coverUrl);
        }
        if (match.releaseDate != null && !match.releaseDate.isEmpty()) {
            bean.setReleaseDate(match.releaseDate);
        }
        if (match.genre != null && !match.genre.isEmpty()) {
            bean.setGenre(match.genre);
        }
        if (match.countryName != null && !match.countryName.isEmpty()) {
            bean.setCountryName(match.countryName);
        }
        if (match.imdbRate != null && !match.imdbRate.isEmpty()) {
            bean.setImdbRate(match.imdbRate);
        }
        if (match.durationSeconds > 0) {
            bean.setSubjectDurationSeconds(Integer.valueOf(match.durationSeconds));
        }
        List<com.transsion.baselib.db.download.DownloadBean> seriesList = bean.getSeriesList();
        if (seriesList != null && !seriesList.isEmpty()) {
            for (int i = 0; i < seriesList.size(); i++) {
                com.transsion.baselib.db.download.DownloadBean child = seriesList.get(i);
                if (child != null) {
                    child.setSubjectId(expectedSid);
                    if (match.coverUrl != null && !match.coverUrl.isEmpty()) {
                        child.setCover(match.coverUrl);
                        child.setThumbnail(match.coverUrl);
                    }
                }
            }
        }
    }

    /**
     * Resolves or auto-matches a synthetic "ported_<rank>" subjectId on the fly.
     */
    public static String resolveOrAutoMatchSubjectId(String portedSubjectId) {
        if (portedSubjectId == null) return null;
        int rank = -1;
        if (portedSubjectId.startsWith("ported_")) {
            rank = parseIntSafe(portedSubjectId.substring("ported_".length()), -1);
        }
        if (rank <= 0) return portedSubjectId;

        MatchRecord existing = getMatchRecord(rank);
        if (existing != null && existing.subjectId != null && !existing.subjectId.isEmpty() && !existing.markedRemoved) {
            int hash = existing.subjectId.indexOf('#');
            return hash > 0 ? existing.subjectId.substring(0, hash) : existing.subjectId;
        }

        HistoryEntry entry = getEntryByRank(rank);
        if (entry == null) return portedSubjectId;

        List<CandidateSubject> candidates = searchCatalog(entry.cleanTitle, 0, entry.altSearchTitle);
        CandidateSubject best = pickBestCandidate(entry, candidates);
        if (best != null && !best.subjectId.isEmpty()) {
            applyMatchToEntry(getAppContext(), rank, best, candidates.size(), false);
            return best.subjectId;
        }
        return portedSubjectId;
    }

    /**
     * Searches MovieBox's catalog for a title and returns parsed CandidateSubject items.
     */
    public static List<CandidateSubject> searchCatalog(String query, int subjectType, String fallbackQuery) {
        List<CandidateSubject> out = new ArrayList<CandidateSubject>();
        Set<String> seenIds = new HashSet<String>();
        searchCatalogInto(query, subjectType, out, seenIds);
        if (fallbackQuery != null && !fallbackQuery.isEmpty() && !fallbackQuery.equalsIgnoreCase(query)) {
            searchCatalogInto(fallbackQuery, subjectType, out, seenIds);
        }
        return out;
    }

    private static void searchCatalogInto(
            String query,
            int subjectType,
            List<CandidateSubject> out,
            Set<String> seenIds) {
        if (query == null || query.trim().isEmpty()) return;
        String raw = CloudFrontPlayInfoClient.searchSubjectsJson(query.trim(), subjectType, 1, 24);
        if (raw == null || raw.isEmpty()) return;
        try {
            JSONObject root = new JSONObject(raw);
            JSONObject data = root.optJSONObject("data");
            if (data == null) data = root;
            JSONArray items = data.optJSONArray("items");
            if (items == null) items = data.optJSONArray("subjects");
            if (items == null) return;

            for (int i = 0; i < items.length(); i++) {
                JSONObject item = items.optJSONObject(i);
                if (item == null) continue;
                JSONObject subj = item.optJSONObject("subject");
                if (subj == null) subj = item;
                CandidateSubject c = parseCandidateFromSubjectJson(subj);
                if (c != null && !c.subjectId.isEmpty() && seenIds.add(c.subjectId)) {
                    out.add(c);
                }
            }
        } catch (Throwable t) {
            Log.e(TAG, "searchCatalogInto parse error", t);
        }
    }

    public static CandidateSubject parseCandidateFromSubjectJson(JSONObject subj) {
        if (subj == null) return null;
        String sid = subj.optString("subjectId", "").trim();
        if (sid.isEmpty()) return null;
        CandidateSubject c = new CandidateSubject();
        c.subjectId = sid;
        c.title = subj.optString("title", "").trim();
        c.subjectType = subj.optInt("subjectType", 1);
        c.releaseDate = subj.optString("releaseDate", "").trim();
        c.countryName = subj.optString("countryName", "").trim();
        c.genre = subj.optString("genre", "").trim();
        c.imdbRate = subj.optString("imdbRate", "").trim();
        c.description = subj.optString("description", "").trim();
        c.durationSeconds = subj.optInt("duration", subj.optInt("durationSeconds", 0));
        c.totalEpisodes = subj.optInt("totalEpisode", subj.optInt("seNum", 0));

        JSONObject cover = subj.optJSONObject("cover");
        if (cover != null) {
            c.coverUrl = cover.optString("url", "").trim();
            c.thumbnailUrl = cover.optString("thumbnail", c.coverUrl).trim();
            if (!c.coverUrl.isEmpty()) {
                c.pictureUrls.add(c.coverUrl);
            }
        }
        JSONObject image = subj.optJSONObject("image");
        if (image != null) {
            String imgUrl = image.optString("url", "").trim();
            if (!imgUrl.isEmpty() && !c.pictureUrls.contains(imgUrl)) {
                c.pictureUrls.add(imgUrl);
                if (c.coverUrl.isEmpty()) c.coverUrl = imgUrl;
            }
        }
        JSONArray stills = subj.optJSONArray("stills");
        if (stills != null) {
            for (int k = 0; k < stills.length(); k++) {
                JSONObject st = stills.optJSONObject(k);
                if (st != null) {
                    String u = st.optString("url", "").trim();
                    if (!u.isEmpty() && !c.pictureUrls.contains(u)) {
                        c.pictureUrls.add(u);
                    }
                }
            }
        }
        JSONObject trailer = subj.optJSONObject("trailer");
        if (trailer != null) {
            JSONObject va = trailer.optJSONObject("videoAddress");
            if (va == null) va = trailer.optJSONObject("VideoAddress");
            if (va != null) {
                String tUrl = va.optString("url", "").trim();
                if (!tUrl.isEmpty() && !DashServer.isPlaceholderUrl(tUrl)) {
                    c.trailerUrl = tUrl;
                }
            }
            JSONObject tCover = trailer.optJSONObject("cover");
            if (tCover != null) {
                String tcUrl = tCover.optString("url", "").trim();
                if (!tcUrl.isEmpty() && !c.pictureUrls.contains(tcUrl)) {
                    c.pictureUrls.add(tcUrl);
                }
            }
        }
        return c;
    }

    /**
     * Enriches a CandidateSubject with full stills gallery, trailer URL, and downloadable
     * resolution sizes from /subject-api/get and /subject-api/resource.
     */
    public static void enrichCandidateDetails(CandidateSubject candidate) {
        if (candidate == null || candidate.subjectId.isEmpty()) return;
        try {
            String detailRaw = CloudFrontPlayInfoClient.fetchSubjectDetailJson(candidate.subjectId);
            if (detailRaw != null && !detailRaw.isEmpty()) {
                JSONObject root = new JSONObject(detailRaw);
                JSONObject data = root.optJSONObject("data");
                if (data == null) data = root;
                JSONObject subj = data.optJSONObject("subject");
                if (subj == null) subj = data;
                CandidateSubject detailed = parseCandidateFromSubjectJson(subj);
                if (detailed != null) {
                    if (candidate.description.isEmpty()) candidate.description = detailed.description;
                    if (candidate.releaseDate.isEmpty()) candidate.releaseDate = detailed.releaseDate;
                    if (candidate.genre.isEmpty()) candidate.genre = detailed.genre;
                    if (candidate.imdbRate.isEmpty()) candidate.imdbRate = detailed.imdbRate;
                    if (candidate.durationSeconds <= 0) candidate.durationSeconds = detailed.durationSeconds;
                    if (candidate.totalEpisodes <= 0) candidate.totalEpisodes = detailed.totalEpisodes;
                    if (candidate.trailerUrl.isEmpty()) candidate.trailerUrl = detailed.trailerUrl;
                    for (int i = 0; i < detailed.pictureUrls.size(); i++) {
                        String u = detailed.pictureUrls.get(i);
                        if (!candidate.pictureUrls.contains(u)) {
                            candidate.pictureUrls.add(u);
                        }
                    }
                }
            }
        } catch (Throwable ignored) {}

        try {
            int se = candidate.subjectType == 2 ? 1 : 0;
            int ep = candidate.subjectType == 2 ? 1 : 0;
            String resRaw = CloudFrontPlayInfoClient.fetchSubjectResourceJson(candidate.subjectId, se, ep);
            if (resRaw != null && !resRaw.isEmpty()) {
                JSONObject root = new JSONObject(resRaw);
                JSONObject data = root.optJSONObject("data");
                if (data == null) data = root;
                JSONArray downloads = data.optJSONArray("downloads");
                if (downloads != null && downloads.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < downloads.length(); i++) {
                        JSONObject d = downloads.optJSONObject(i);
                        if (d == null) continue;
                        int r = d.optInt("resolution", 0);
                        long sz = parseLongSafe(d.optString("size", "0"), d.optLong("size", 0L));
                        if (r > 0 && sz > 0) {
                            if (sb.length() > 0) sb.append(" · ");
                            sb.append(r).append("P: ").append(formatBytes(sz));
                        }
                    }
                    if (sb.length() > 0) {
                        candidate.resolutionSummary = sb.toString();
                    }
                }
            }
        } catch (Throwable ignored) {}
    }

    public static CandidateSubject pickBestCandidate(HistoryEntry entry, List<CandidateSubject> candidates) {
        if (entry == null || candidates == null || candidates.isEmpty()) return null;
        CandidateSubject best = null;
        int bestScore = Integer.MIN_VALUE;
        String targetTitle = normalizeTitleForCompare(entry.cleanTitle);
        String altTitle = normalizeTitleForCompare(entry.altSearchTitle);
        int expectedType = entry.getSubjectType();

        for (int i = 0; i < candidates.size(); i++) {
            CandidateSubject c = candidates.get(i);
            int score = 0;
            String candTitle = normalizeTitleForCompare(c.title);
            if (candTitle.equals(targetTitle) || (!altTitle.isEmpty() && candTitle.equals(altTitle))) {
                score += 100;
            } else if (candTitle.startsWith(targetTitle) || targetTitle.startsWith(candTitle)) {
                score += 45;
            }
            if (c.subjectType == expectedType) {
                score += 60;
            } else {
                score -= 40;
            }
            if (entry.hintYear != null && !entry.hintYear.isEmpty()) {
                if (entry.hintYear.equals(c.getYear())) {
                    score += 80;
                } else if (!c.getYear().isEmpty()) {
                    score -= 30;
                }
            }
            if (!c.coverUrl.isEmpty()) score += 10;
            score -= i * 2; // slight preference for higher search rank
            if (score > bestScore) {
                bestScore = score;
                best = c;
            }
        }
        return best;
    }

    private static String normalizeTitleForCompare(String s) {
        if (s == null) return "";
        return s.toLowerCase(Locale.US).replaceAll("[^a-z0-9]+", "");
    }

    /**
     * Links a selected CandidateSubject to Rank #rank in SharedPreferences, oneroom-db,
     * DownloadEsHelper cache, and active UI adapter.
     */
    public static void applyMatchToEntry(
            Context context,
            final int rank,
            CandidateSubject candidate,
            int candidateCount,
            boolean userConfirmed) {
        if (context == null) context = getAppContext();
        HistoryEntry entry = getEntryByRank(rank);
        if (entry == null || candidate == null) return;

        MatchRecord rec = new MatchRecord();
        rec.subjectId = candidate.subjectId;
        rec.matchedTitle = candidate.title;
        rec.coverUrl = candidate.coverUrl;
        rec.releaseDate = candidate.releaseDate;
        rec.genre = candidate.genre;
        rec.countryName = candidate.countryName;
        rec.imdbRate = candidate.imdbRate;
        rec.durationSeconds = candidate.durationSeconds;
        rec.candidateCount = Math.max(1, candidateCount);
        rec.userConfirmed = userConfirmed;
        rec.markedRemoved = false;

        saveMatchRecord(context, rank, rec);
        if (!rec.subjectId.isEmpty() && !rec.releaseDate.isEmpty()) {
            FileNameHelper.recordMetadata(rec.subjectId, entry.cleanTitle, rec.releaseDate, null, 0, 0, null);
        }

        updateRankInDbAndCache(context, entry, rec);
        refreshVisibleAdapterRowOnMainThread(rank, entry, rec);
    }

    public static void markEntryAsRemoved(Context context, int rank) {
        if (context == null) context = getAppContext();
        HistoryEntry entry = getEntryByRank(rank);
        if (entry == null) return;
        MatchRecord rec = new MatchRecord();
        rec.subjectId = "ported_" + rank;
        rec.matchedTitle = entry.cleanTitle;
        rec.userConfirmed = true;
        rec.markedRemoved = true;
        saveMatchRecord(context, rank, rec);
        updateRankInDbAndCache(context, entry, rec);
        refreshVisibleAdapterRowOnMainThread(rank, entry, rec);
    }

    private static void updateRankInDbAndCache(Context context, HistoryEntry entry, MatchRecord rec) {
        if (context == null || entry == null || rec == null) return;
        try {
            String rootDir = "/storage/emulated/0/Android/data/com.community.oneroon/files/Download/d";
            try {
                String d = lj.b.a.e();
                if (d != null && !d.isEmpty()) rootDir = d;
            } catch (Throwable ignored) {}

            com.transsion.baselib.db.AppDatabase appDb =
                    com.transsion.baselib.db.AppDatabase.p.b(context);
            a4.d writableDb = appDb.z().getWritableDatabase();
            ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();

            writableDb.A();
            try {
                writeEntryRowsToDb(writableDb, esMap, rootDir, entry, rec);
                writableDb.L();
            } finally {
                writableDb.Y();
            }
        } catch (Throwable t) {
            Log.e(TAG, "updateRankInDbAndCache failed for rank " + entry.rank, t);
        }
    }

    private static void refreshVisibleAdapterRowOnMainThread(
            final int rank,
            final HistoryEntry entry,
            final MatchRecord rec) {
        postMain(new Runnable() {
            @Override
            public void run() {
                try {
                    Object adapterObj = lastDownloadedAdapter;
                    if (!(adapterObj instanceof com.chad.library.adapter.base.BaseQuickAdapter)) return;
                    com.chad.library.adapter.base.BaseQuickAdapter adapter =
                            (com.chad.library.adapter.base.BaseQuickAdapter) adapterObj;
                    List<?> data = adapter.getData();
                    if (data == null) return;
                    for (int i = 0; i < data.size(); i++) {
                        Object item = data.get(i);
                        if (item instanceof com.transsion.baselib.db.download.DownloadBean) {
                            com.transsion.baselib.db.download.DownloadBean bean =
                                    (com.transsion.baselib.db.download.DownloadBean) item;
                            if (extractRankFromBean(bean) == rank) {
                                applyMatchFieldsToBean(bean, entry, rec);
                                androidx.recyclerview.widget.RecyclerView rv =
                                        findRecyclerViewInFragment(lastDownloadedFragment);
                                if (rv != null && rv.getScrollState() == androidx.recyclerview.widget.RecyclerView.SCROLL_STATE_IDLE) {
                                    adapter.notifyItemChanged(i);
                                }
                                break;
                            }
                        }
                    }
                } catch (Throwable ignored) {}
            }
        });
    }

    /**
     * Triggers an immediate re-download for Rank #rank using MovieBox's native DownloadManagerImpl.
     */
    public static boolean triggerRedownload(Context context, int rank) {
        if (context == null) context = getAppContext();
        if (context == null) return false;
        HistoryEntry entry = getEntryByRank(rank);
        if (entry == null) return false;
        MatchRecord match = getMatchRecord(rank);
        if (match == null || match.subjectId == null || match.subjectId.isEmpty() || match.subjectId.startsWith("ported_")) {
            String resolved = resolveOrAutoMatchSubjectId("ported_" + rank);
            match = getMatchRecord(rank);
            if (resolved == null || resolved.startsWith("ported_")) {
                return false;
            }
        }
        try {
            String rootDir = lj.b.a.e();
            int epToDownload = entry.isMultiItemFolder() ? 1 : (entry.singleEp > 0 ? entry.singleEp : 0);
            int epCount = entry.isMultiItemFolder() ? entry.episodes : 1;
            com.transsion.baselib.db.download.DownloadBean bean =
                    buildDownloadBeanForEpisode(rootDir, entry, match, Math.max(1, epToDownload), epCount);
            bean.setStatus(0);
            Application app = com.blankj.utilcode.util.Utils.a();
            com.transsnet.downloader.manager.p.a.a(app).p(bean);
            postDownloadRefreshEvent();
            return true;
        } catch (Throwable t) {
            Log.e(TAG, "triggerRedownload failed for rank " + rank, t);
            return false;
        }
    }

    /**
     * Gently syncs missing cover posters and subjectIds in the background so the 485 entries
     * have covers and working Re-download links out of the box, while recording candidateCount
     * for same-name disambiguation.
     */
    public static void startBackgroundCoverSync(final Context context) {
        if (!BG_SYNC_RUNNING.compareAndSet(false, true)) return;
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    ensureLoaded(context);
                    Map<String, List<CandidateSubject>> queryCache =
                            new HashMap<String, List<CandidateSubject>>();
                    for (int i = 0; i < ENTRIES.size(); i++) {
                        HistoryEntry entry = ENTRIES.get(i);
                        MatchRecord existing = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
                        if (existing != null && (!existing.coverUrl.isEmpty() || existing.userConfirmed || existing.markedRemoved)) {
                            continue;
                        }
                        String cacheKey = entry.cleanTitle.toLowerCase(Locale.US);
                        List<CandidateSubject> candidates = queryCache.get(cacheKey);
                        if (candidates == null) {
                            candidates = searchCatalog(entry.cleanTitle, 0, entry.altSearchTitle);
                            if (candidates != null && !candidates.isEmpty()) {
                                queryCache.put(cacheKey, candidates);
                            }
                            Thread.sleep(180L);
                        }
                        if (candidates != null && !candidates.isEmpty()) {
                            int sameNameCount = countSameNameCandidates(entry, candidates);
                            if (sameNameCount > 1) {
                                entry.isDuplicateName = true;
                            }
                            CandidateSubject best = pickBestCandidate(entry, candidates);
                            if (best != null) {
                                applyMatchToEntry(context, entry.rank, best, Math.max(sameNameCount, candidates.size()), false);
                            }
                        }
                    }
                } catch (Throwable ignored) {
                } finally {
                    BG_SYNC_RUNNING.set(false);
                }
            }
        }, "mb-history-cover-sync");
        t.setDaemon(true);
        t.start();
    }

    private static int countSameNameCandidates(HistoryEntry entry, List<CandidateSubject> candidates) {
        if (entry == null || candidates == null) return 0;
        String target = normalizeTitleForCompare(entry.cleanTitle);
        int count = 0;
        for (int i = 0; i < candidates.size(); i++) {
            if (normalizeTitleForCompare(candidates.get(i).title).equals(target)) {
                count++;
            }
        }
        return count;
    }

    public static void postDownloadRefreshEvent() {
        try {
            com.transsnet.flow.event.sync.event.DownloadRefreshEvent ev =
                    new com.transsnet.flow.event.sync.event.DownloadRefreshEvent("", "", false, false, 12, null);
            String name = com.transsnet.flow.event.sync.event.DownloadRefreshEvent.class.getName();
            com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
                    .getApplicationScopeViewModel(com.transsnet.flow.event.FlowEventBus.class)
                    .postEvent(name, ev, 0L);
        } catch (Throwable ignored) {}
    }

    public static String formatBytes(long bytes) {
        if (bytes <= 0) return "0MB";
        if (bytes >= 1073741824L) {
            return String.format(Locale.US, "%.1fGB", Double.valueOf(bytes / 1073741824.0d));
        }
        return String.format(Locale.US, "%.1fMB", Double.valueOf(bytes / 1048576.0d));
    }

    private static long parseLongSafe(String s, long def) {
        if (s == null || s.isEmpty()) return def;
        try {
            return Long.parseLong(s.trim());
        } catch (Throwable t) {
            return def;
        }
    }
}
