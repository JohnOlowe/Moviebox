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
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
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
 * into MovieBox's Room database (oneroom-db -> download_table), ordering ported
 * entries as downloaded before any existing downloads in the app, merging duplicate
 * matched movies/series, supporting per-series season/episode selection, and
 * handling native re-download & playback recovery.
 */
public final class DownloadHistoryManager {

    private static final String TAG = "MovieBoxHistory";
    private static final String PREFS_NAME = "hx_download_history_matches_v1";
    private static final String KEY_SEEDED = "seeded_485_v2";
    // Baseline timestamp in the past (2024-08-22T19:30:00Z) so ported entries are always
    // older than any downloads the user has made or makes in the current app.
    private static final long DEFAULT_PORTED_BASE_TIMESTAMP_MS = 1724355000000L;
    private static final Pattern PAREN_SUFFIX = Pattern.compile("^(.*?)\\s*\\(([^()]+)\\)\\s*$");
    private static final Pattern YEAR_PATTERN = Pattern.compile("\\b(19\\d{2}|20\\d{2})\\b");
    private static final Pattern WATCHED_PCT = Pattern.compile("(\\d+)%");
    private static final Pattern SE_EP_PATTERN = Pattern.compile("(?i)S(\\d+)\\s*E(\\d+)");

    private static final AtomicBoolean INIT_STARTED = new AtomicBoolean(false);
    private static final AtomicBoolean SEEDED_MEM = new AtomicBoolean(false);
    private static final AtomicBoolean BG_SYNC_RUNNING = new AtomicBoolean(false);
    private static final AtomicBoolean LISTENER_REGISTERED = new AtomicBoolean(false);
    private static volatile Handler mainHandler;
    private static volatile long computedBaseTimestampMs = DEFAULT_PORTED_BASE_TIMESTAMP_MS;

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
    private static volatile Object lastKnownActivity;

    public static void recordActivityContext(Context ctx) {
        if (ctx == null) return;
        Context c = ctx;
        while (c instanceof android.content.ContextWrapper) {
            if (c instanceof android.app.Activity) {
                lastKnownActivity = c;
                return;
            }
            c = ((android.content.ContextWrapper) c).getBaseContext();
        }
    }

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
        public int matchedSubjectType = 0; // 1=Movie, 2=TV Series
        public String coverUrl = "";
        public String releaseDate = "";
        public String genre = "";
        public String countryName = "";
        public String imdbRate = "";
        public int durationSeconds = 0;
        public int candidateCount = 0;
        public boolean userConfirmed = false;
        public boolean markedRemoved = false;
        // Comma-separated "se:ep" pairs selected by user for series (e.g. "1:1,1:2,2:1"), or "" for default
        public String selectedEpisodesSpec = "";

        public JSONObject toJson() {
            JSONObject o = new JSONObject();
            try {
                o.put("subjectId", subjectId != null ? subjectId : "");
                o.put("matchedTitle", matchedTitle != null ? matchedTitle : "");
                o.put("matchedSubjectType", matchedSubjectType);
                o.put("coverUrl", coverUrl != null ? coverUrl : "");
                o.put("releaseDate", releaseDate != null ? releaseDate : "");
                o.put("genre", genre != null ? genre : "");
                o.put("countryName", countryName != null ? countryName : "");
                o.put("imdbRate", imdbRate != null ? imdbRate : "");
                o.put("durationSeconds", durationSeconds);
                o.put("candidateCount", candidateCount);
                o.put("userConfirmed", userConfirmed);
                o.put("markedRemoved", markedRemoved);
                o.put("selectedEpisodesSpec", selectedEpisodesSpec != null ? selectedEpisodesSpec : "");
            } catch (Throwable ignored) {}
            return o;
        }

        public static MatchRecord fromJson(String s) {
            if (s == null || s.isEmpty()) return null;
            try {
                JSONObject o = new JSONObject(s);
                MatchRecord r = new MatchRecord();
                String rawSid = o.optString("subjectId", "");
                int hash = rawSid.indexOf('#');
                r.subjectId = hash > 0 ? rawSid.substring(0, hash) : rawSid;
                r.matchedTitle = o.optString("matchedTitle", "");
                r.matchedSubjectType = o.optInt("matchedSubjectType", 0);
                r.coverUrl = o.optString("coverUrl", "");
                r.releaseDate = o.optString("releaseDate", "");
                r.genre = o.optString("genre", "");
                r.countryName = o.optString("countryName", "");
                r.imdbRate = o.optString("imdbRate", "");
                r.durationSeconds = o.optInt("durationSeconds", 0);
                r.candidateCount = o.optInt("candidateCount", 0);
                r.userConfirmed = o.optBoolean("userConfirmed", false);
                r.markedRemoved = o.optBoolean("markedRemoved", false);
                r.selectedEpisodesSpec = o.optString("selectedEpisodesSpec", "");
                return r;
            } catch (Throwable t) {
                return null;
            }
        }
    }

    public static final class SeasonInfo {
        public int se;
        public int maxEp;
        public final List<Integer> episodes = new ArrayList<Integer>();

        public SeasonInfo(int se, int maxEp) {
            this.se = se;
            this.maxEp = maxEp;
            for (int e = 1; e <= maxEp; e++) {
                this.episodes.add(Integer.valueOf(e));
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
                        registerDownloadCompletionListener();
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

    public static void registerDownloadCompletionListener() {
        if (!LISTENER_REGISTERED.compareAndSet(false, true)) return;
        try {
            Application app = com.blankj.utilcode.util.Utils.a();
            if (app == null) {
                LISTENER_REGISTERED.set(false);
                return;
            }
            final ClassLoader cl = DownloadHistoryManager.class.getClassLoader();
            Class<?> listenerInterface = Class.forName("lj.a", true, cl);
            Object proxy = Proxy.newProxyInstance(
                    cl,
                    new Class<?>[]{listenerInterface},
                    new InvocationHandler() {
                        @Override
                        public Object invoke(Object proxyObj, Method method, Object[] args) throws Throwable {
                            String mName = method.getName();
                            if ("j".equals(mName) && args != null && args.length >= 1
                                    && args[0] instanceof com.transsion.baselib.db.download.DownloadBean) {
                                com.transsion.baselib.db.download.DownloadBean completed =
                                        (com.transsion.baselib.db.download.DownloadBean) args[0];
                                onDownloadFinished(completed);
                            }
                            Class<?> ret = method.getReturnType();
                            if (ret == boolean.class) return Boolean.FALSE;
                            if (ret == int.class) return Integer.valueOf(0);
                            if (ret == long.class) return Long.valueOf(0L);
                            return null;
                        }
                    });
            Object mgr = com.transsnet.downloader.manager.p.a.a(app);
            Method addListener = mgr.getClass().getMethod("e", listenerInterface);
            addListener.invoke(mgr, proxy);
        } catch (Throwable t) {
            LISTENER_REGISTERED.set(false);
        }
    }

    private static void onDownloadFinished(final com.transsion.baselib.db.download.DownloadBean completed) {
        if (completed == null) return;
        try {
            ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();
            if (esMap != null) {
                String resId = completed.getResourceId();
                if (resId != null && !resId.isEmpty()) {
                    esMap.put(resId, completed);
                }
                String u = completed.getUrl();
                if (u != null && !u.isEmpty()) {
                    esMap.put(u, completed);
                }
            }
            clearEsHelperSeriesMap();
            postDownloadRefreshEvent();
        } catch (Throwable ignored) {}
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

    public static List<Integer> getMergedRanksForSubjectId(String subjectId) {
        List<Integer> out = new ArrayList<Integer>();
        if (subjectId == null || subjectId.isEmpty() || subjectId.startsWith("ported_")) {
            return out;
        }
        String clean = CloudFrontPlayInfoClient.stripRankSuffix(subjectId);
        for (int i = 0; i < ENTRIES.size(); i++) {
            int r = ENTRIES.get(i).rank;
            MatchRecord m = MATCH_BY_RANK.get(Integer.valueOf(r));
            if (m != null && !m.markedRemoved && clean.equals(CloudFrontPlayInfoClient.stripRankSuffix(m.subjectId))) {
                out.add(Integer.valueOf(r));
            }
        }
        return out;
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
     * Once matched to a movie or series, returns the canonical catalog subjectId
     * (without "#<rank>") so duplicate matched movies and series automatically merge!
     * While unmatched, returns "ported_<rank>" so unmatched items remain separate.
     */
    public static String getBeanSubjectIdForRank(HistoryEntry entry, MatchRecord match) {
        if (entry == null) return "ported_0";
        if (match != null && match.subjectId != null && !match.subjectId.isEmpty()
                && !match.markedRemoved && !match.subjectId.startsWith("ported_")) {
            String cleanSid = match.subjectId.trim();
            int hash = cleanSid.indexOf('#');
            if (hash > 0) cleanSid = cleanSid.substring(0, hash);
            return cleanSid;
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
                int r = parseIntSafe(rankStr, -1);
                if (r > 0) return r;
            }
            String sid = bean.getSubjectId();
            if (sid != null) {
                if (sid.startsWith("ported_")) {
                    int r = parseIntSafe(sid.substring("ported_".length()), -1);
                    if (r > 0) return r;
                }
                int hash = sid.indexOf('#');
                if (hash > 0) {
                    int r = parseIntSafe(sid.substring(hash + 1), -1);
                    if (r > 0) return r;
                }
            }
            String url = bean.getUrl();
            if (url != null) {
                int idx = url.indexOf("histRank=");
                if (idx >= 0) {
                    String sub = url.substring(idx + "histRank=".length());
                    int amp = sub.indexOf('&');
                    int r = parseIntSafe(amp > 0 ? sub.substring(0, amp) : sub, -1);
                    if (r > 0) return r;
                }
            }
            // For merged series folder beans (status == 10) or merged movie beans where
            // subjectId is the canonical catalog subjectId, find the primary (most recent) rank
            if (sid != null && !sid.isEmpty() && !sid.startsWith("ported_")) {
                String cleanSid = CloudFrontPlayInfoClient.stripRankSuffix(sid);
                int bestRank = Integer.MAX_VALUE;
                for (Map.Entry<Integer, MatchRecord> me : MATCH_BY_RANK.entrySet()) {
                    MatchRecord mr = me.getValue();
                    if (mr != null && !mr.markedRemoved && cleanSid.equals(mr.subjectId)) {
                        int r = me.getKey().intValue();
                        if (r > 0 && r < bestRank) {
                            bestRank = r;
                        }
                    }
                }
                if (bestRank != Integer.MAX_VALUE) {
                    return bestRank;
                }
            }
        } catch (Throwable ignored) {}
        return -1;
    }

    /**
     * Parses the selected (se, ep) episode pairs for an entry and its match record.
     */
    public static List<int[]> resolveEpisodesForEntry(HistoryEntry entry, MatchRecord match) {
        List<int[]> out = new ArrayList<int[]>();
        if (entry == null) return out;

        if (match != null && match.selectedEpisodesSpec != null && !match.selectedEpisodesSpec.trim().isEmpty()) {
            String[] parts = match.selectedEpisodesSpec.trim().split(",");
            Set<Integer> seen = new HashSet<Integer>();
            for (int i = 0; i < parts.length; i++) {
                String p = parts[i].trim();
                if (p.isEmpty()) continue;
                int colon = p.indexOf(':');
                int se = 1;
                int ep = 1;
                if (colon > 0) {
                    se = Math.max(1, parseIntSafe(p.substring(0, colon), 1));
                    ep = Math.max(1, parseIntSafe(p.substring(colon + 1), 1));
                } else {
                    ep = Math.max(1, parseIntSafe(p, 1));
                }
                int key = se * 10000 + ep;
                if (seen.add(Integer.valueOf(key))) {
                    out.add(new int[]{se, ep});
                }
            }
            if (!out.isEmpty()) {
                Collections.sort(out, new Comparator<int[]>() {
                    @Override
                    public int compare(int[] a, int[] b) {
                        if (a[0] != b[0]) return a[0] - b[0];
                        return a[1] - b[1];
                    }
                });
                return out;
            }
        }

        if ("TV Episode".equals(entry.type)) {
            int se = entry.season > 0 ? entry.season : 1;
            int ep = entry.singleEp > 0 ? entry.singleEp : 18;
            out.add(new int[]{se, ep});
            return out;
        }

        boolean isSeries = entry.isMultiItemFolder()
                || entry.isSeriesType()
                || (match != null && match.matchedSubjectType == 2);
        if (isSeries) {
            int count = Math.max(1, entry.episodes);
            for (int e = 1; e <= count; e++) {
                out.add(new int[]{1, e});
            }
            return out;
        }

        out.add(new int[]{0, 0});
        return out;
    }

    public static String formatEpisodesSpec(List<int[]> seEpPairs) {
        if (seEpPairs == null || seEpPairs.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < seEpPairs.size(); i++) {
            int[] pair = seEpPairs.get(i);
            if (pair == null || pair.length < 2) continue;
            if (sb.length() > 0) sb.append(',');
            sb.append(pair[0]).append(':').append(pair[1]);
        }
        return sb.toString();
    }

    public static String describeSelectedEpisodes(String spec) {
        if (spec == null || spec.trim().isEmpty()) return "";
        String[] parts = spec.trim().split(",");
        Map<Integer, List<Integer>> bySeason = new LinkedHashMap<Integer, List<Integer>>();
        int total = 0;
        for (int i = 0; i < parts.length; i++) {
            String p = parts[i].trim();
            int colon = p.indexOf(':');
            if (colon > 0) {
                int se = parseIntSafe(p.substring(0, colon), 1);
                int ep = parseIntSafe(p.substring(colon + 1), 1);
                List<Integer> list = bySeason.get(Integer.valueOf(se));
                if (list == null) {
                    list = new ArrayList<Integer>();
                    bySeason.put(Integer.valueOf(se), list);
                }
                list.add(Integer.valueOf(ep));
                total++;
            }
        }
        if (total == 0) return "";
        StringBuilder sb = new StringBuilder();
        sb.append(total).append(" EP (");
        int sIdx = 0;
        for (Map.Entry<Integer, List<Integer>> me : bySeason.entrySet()) {
            if (sIdx > 0) sb.append("; ");
            sb.append("S").append(me.getKey()).append(": ").append(me.getValue().size()).append("ep");
            sIdx++;
        }
        sb.append(")");
        return sb.toString();
    }

    /**
     * Computes a base timestamp strictly earlier than any non-ported download rows
     * the user already has in download_table, so the 485 ported items appear as
     * downloaded before the user's current app downloads.
     */
    private static long computePortedBaseTimestampMs(a4.d writableDb) {
        long base = DEFAULT_PORTED_BASE_TIMESTAMP_MS;
        if (writableDb == null) return base;
        android.database.Cursor cursor = null;
        try {
            cursor = writableDb.i0(
                    "SELECT MIN(updateTimeStamp) FROM download_table "
                            + "WHERE (resourceId IS NULL OR resourceId NOT LIKE 'ported_res_%') "
                            + "AND (postId IS NULL OR postId NOT LIKE 'ported_post_%') "
                            + "AND updateTimeStamp > 1000000000000");
            if (cursor != null && cursor.moveToFirst() && !cursor.isNull(0)) {
                long minExisting = cursor.getLong(0);
                if (minExisting > 1000000000000L) {
                    base = Math.min(base, minExisting - 86400000L);
                }
            }
        } catch (Throwable ignored) {
        } finally {
            if (cursor != null) {
                try { cursor.close(); } catch (Throwable ignored) {}
            }
        }
        computedBaseTimestampMs = base;
        return base;
    }

    /**
     * Seeds all 485 entries into Room's oneroom-db (download_table) and DownloadEsHelper's cache.
     */
    public static synchronized void ensureSeeded(Context context, boolean forceReseed) {
        recordActivityContext(context);
        if (context == null) context = getAppContext();
        if (context == null) return;
        ensureLoaded(context);
        if (ENTRIES.isEmpty()) return;
        if (!forceReseed && SEEDED_MEM.get()) return;

        try {
            SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            boolean alreadySeededV2 = sp.getBoolean(KEY_SEEDED, false);

            com.transsion.baselib.db.AppDatabase appDb =
                    com.transsion.baselib.db.AppDatabase.p.b(context);
            a4.d writableDb = appDb.z().getWritableDatabase();
            endAnyDanglingTransactions(writableDb);
            long baseTs = computePortedBaseTimestampMs(writableDb);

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

            if (!forceReseed && alreadySeededV2 && existingPorted > 0) {
                SEEDED_MEM.set(true);
                return;
            }

            if (forceReseed) {
                for (Map.Entry<Integer, MatchRecord> me : MATCH_BY_RANK.entrySet()) {
                    MatchRecord mr = me.getValue();
                    if (mr != null && mr.markedRemoved) {
                        mr.markedRemoved = false;
                        saveMatchRecord(context, me.getKey().intValue(), mr);
                    }
                }
            }

            String rootDir = "/storage/emulated/0/Android/data/com.community.oneroon/files/Download/d";
            try {
                String d = lj.b.a.e();
                if (d != null && !d.isEmpty()) rootDir = d;
            } catch (Throwable ignored) {}

            ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();
            if (forceReseed && esMap != null) {
                List<Object> keysToRemove = new ArrayList<Object>();
                for (Object k : esMap.keySet()) {
                    if (k instanceof String && ((String) k).startsWith("ported_res_")) {
                        keysToRemove.add(k);
                    }
                }
                for (int i = 0; i < keysToRemove.size(); i++) {
                    esMap.remove(keysToRemove.get(i));
                }
            }
            Set<String> matchedSubjectIds = new HashSet<String>();

            boolean inTx = false;
            try {
                writableDb.A(); // beginTransaction()
                inTx = true;
            } catch (Throwable ignored) {}
            try {
                for (int i = 0; i < ENTRIES.size(); i++) {
                    HistoryEntry entry = ENTRIES.get(i);
                    MatchRecord match = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
                    writeEntryRowsToDb(writableDb, esMap, rootDir, entry, match, baseTs);
                    if (match != null && match.subjectId != null && !match.subjectId.isEmpty()
                            && !match.markedRemoved && !match.subjectId.startsWith("ported_")) {
                        matchedSubjectIds.add(CloudFrontPlayInfoClient.stripRankSuffix(match.subjectId));
                    }
                }
                for (String cleanSid : matchedSubjectIds) {
                    mergeDuplicatesForSubjectId(writableDb, esMap, cleanSid);
                }
                if (inTx) {
                    writableDb.I(); // setTransactionSuccessful()
                }
            } finally {
                if (inTx) {
                    try {
                        writableDb.L(); // endTransaction()
                    } catch (Throwable ignored) {}
                }
            }

            clearEsHelperSeriesMap();
            sp.edit().putBoolean(KEY_SEEDED, true).apply();
            SEEDED_MEM.set(true);
            Log.i(TAG, "Seeded all 485 download history entries (before existing downloads) into download_table");
            postDownloadRefreshEvent();
        } catch (Throwable t) {
            Log.e(TAG, "ensureSeeded failed", t);
        }
    }

    private static void endAnyDanglingTransactions(a4.d writableDb) {
        if (writableDb == null) return;
        try {
            int guard = 0;
            while (writableDb.s0() && guard++ < 4) {
                writableDb.L();
            }
        } catch (Throwable ignored) {}
    }

    private static boolean isFileOnDisk(String path) {
        if (path == null || path.isEmpty()) return false;
        try {
            File f = new File(path);
            return f.exists() && f.length() > 0L;
        } catch (Throwable t) {
            return false;
        }
    }

    private static void writeEntryRowsToDb(
            a4.d writableDb,
            ConcurrentHashMap<Object, Object> esMap,
            String rootDir,
            HistoryEntry entry,
            MatchRecord match,
            long baseTimestampMs) {
        if (writableDb == null || entry == null) return;

        // 1. Check existing rows for this rank so we never clobber an already re-downloaded file
        Map<String, String> existingDownloadedPaths = new HashMap<String, String>();
        List<String> oldUrlsToDelete = new ArrayList<String>();
        List<String> oldResIdsToDelete = new ArrayList<String>();
        android.database.Cursor c = null;
        try {
            c = writableDb.i0(
                    "SELECT url, resourceId, path, se, ep, status FROM download_table WHERE resourceId LIKE 'ported_res_"
                            + entry.rank + "_%'");
            if (c != null) {
                while (c.moveToNext()) {
                    String u = c.isNull(0) ? "" : c.getString(0);
                    String rId = c.isNull(1) ? "" : c.getString(1);
                    String p = c.isNull(2) ? "" : c.getString(2);
                    int se = c.getInt(3);
                    int ep = c.getInt(4);
                    int st = c.getInt(5);
                    if (isFileOnDisk(p) || (st >= 1 && st <= 4)) {
                        existingDownloadedPaths.put(se + ":" + ep, rId);
                    } else {
                        if (!u.isEmpty()) oldUrlsToDelete.add(u);
                        if (!rId.isEmpty()) oldResIdsToDelete.add(rId);
                    }
                }
            }
        } catch (Throwable ignored) {
        } finally {
            if (c != null) {
                try { c.close(); } catch (Throwable ignored) {}
            }
        }

        for (int i = 0; i < oldUrlsToDelete.size(); i++) {
            String u = oldUrlsToDelete.get(i);
            try {
                writableDb.J("DELETE FROM download_table WHERE url = ?", new Object[]{u});
            } catch (Throwable ignored) {}
            if (esMap != null) esMap.remove(u);
        }
        for (int i = 0; i < oldResIdsToDelete.size(); i++) {
            String rId = oldResIdsToDelete.get(i);
            try {
                writableDb.J("DELETE FROM download_table WHERE resourceId = ?", new Object[]{rId});
            } catch (Throwable ignored) {}
            if (esMap != null) esMap.remove(rId);
        }

        List<int[]> epPairs = resolveEpisodesForEntry(entry, match);
        int epCount = epPairs.size();
        for (int idx = 0; idx < epCount; idx++) {
            int se = epPairs.get(idx)[0];
            int ep = epPairs.get(idx)[1];
            if (existingDownloadedPaths.containsKey(se + ":" + ep)) {
                // Already downloaded on disk; just ensure its subjectId is normalized
                String existingResId = existingDownloadedPaths.get(se + ":" + ep);
                String beanSid = getBeanSubjectIdForRank(entry, match);
                try {
                    writableDb.J(
                            "UPDATE download_table SET subjectId = ? WHERE resourceId = ?",
                            new Object[]{beanSid, existingResId});
                } catch (Throwable ignored) {}
                continue;
            }
            com.transsion.baselib.db.download.DownloadBean bean =
                    buildDownloadBeanForEpisode(rootDir, entry, match, idx + 1, epCount, se, ep, baseTimestampMs);
            ContentValues cv = toContentValues(bean);
            writableDb.j0("download_table", 5, cv); // 5 = CONFLICT_REPLACE
            if (esMap != null) {
                esMap.put(bean.getResourceId(), bean);
            }
        }
    }

    /**
     * Merges duplicate rows in download_table and DownloadEsHelper that share the same
     * canonical subjectId and (se, ep), preferring any row whose file exists on disk
     * (e.g. an existing app download) and preserving the highest watch progress and timestamp.
     */
    private static void mergeDuplicatesForSubjectId(
            a4.d writableDb,
            ConcurrentHashMap<Object, Object> esMap,
            String cleanSid) {
        if (writableDb == null || cleanSid == null || cleanSid.isEmpty() || cleanSid.startsWith("ported_")) {
            return;
        }
        try {
            // Normalize any legacy "cleanSid#<rank>" subjectId rows to cleanSid
            writableDb.J(
                    "UPDATE download_table SET subjectId = ? WHERE subjectId LIKE ?",
                    new Object[]{cleanSid, cleanSid + "#%"});

            android.database.Cursor c = null;
            Map<String, List<DbRowSummary>> bySeEp = new LinkedHashMap<String, List<DbRowSummary>>();
            try {
                c = writableDb.i0(
                        "SELECT url, resourceId, path, se, ep, status, readProgress, updateTimeStamp "
                                + "FROM download_table WHERE subjectId = '" + cleanSid.replace("'", "''") + "'");
                if (c != null) {
                    while (c.moveToNext()) {
                        DbRowSummary row = new DbRowSummary();
                        row.url = c.isNull(0) ? "" : c.getString(0);
                        row.resourceId = c.isNull(1) ? "" : c.getString(1);
                        row.path = c.isNull(2) ? "" : c.getString(2);
                        row.se = c.getInt(3);
                        row.ep = c.getInt(4);
                        row.status = c.getInt(5);
                        row.readProgress = c.getLong(6);
                        row.updateTimeStamp = c.getLong(7);
                        row.fileExists = isFileOnDisk(row.path);
                        row.isNativeRow = row.resourceId == null || !row.resourceId.startsWith("ported_res_");
                        String key = row.se + ":" + row.ep;
                        List<DbRowSummary> group = bySeEp.get(key);
                        if (group == null) {
                            group = new ArrayList<DbRowSummary>();
                            bySeEp.put(key, group);
                        }
                        group.add(row);
                    }
                }
            } finally {
                if (c != null) {
                    try { c.close(); } catch (Throwable ignored) {}
                }
            }

            for (Map.Entry<String, List<DbRowSummary>> me : bySeEp.entrySet()) {
                List<DbRowSummary> group = me.getValue();
                if (group == null || group.size() <= 1) continue;

                DbRowSummary winner = group.get(0);
                long maxProgress = winner.readProgress;
                long maxPortedTs = winner.updateTimeStamp;

                for (int i = 1; i < group.size(); i++) {
                    DbRowSummary cand = group.get(i);
                    if (cand.readProgress > maxProgress) maxProgress = cand.readProgress;
                    if (!cand.isNativeRow && cand.updateTimeStamp > maxPortedTs) {
                        maxPortedTs = cand.updateTimeStamp;
                    }
                    if (isBetterDuplicateWinner(cand, winner)) {
                        winner = cand;
                    }
                }

                long finalTs = winner.isNativeRow ? winner.updateTimeStamp : Math.max(winner.updateTimeStamp, maxPortedTs);
                for (int i = 0; i < group.size(); i++) {
                    DbRowSummary item = group.get(i);
                    if (item == winner) continue;
                    if (!item.url.isEmpty()) {
                        writableDb.J("DELETE FROM download_table WHERE url = ?", new Object[]{item.url});
                        if (esMap != null) esMap.remove(item.url);
                    }
                    if (item.resourceId != null && !item.resourceId.isEmpty()) {
                        writableDb.J("DELETE FROM download_table WHERE resourceId = ?", new Object[]{item.resourceId});
                        if (esMap != null) esMap.remove(item.resourceId);
                    }
                }

                writableDb.J(
                        "UPDATE download_table SET readProgress = ?, isRead = ?, updateTimeStamp = ? WHERE url = ?",
                        new Object[]{
                                Long.valueOf(maxProgress),
                                Integer.valueOf(maxProgress > 0 ? 1 : 0),
                                Long.valueOf(finalTs),
                                winner.url
                        });
                if (esMap != null && winner.resourceId != null) {
                    Object bObj = esMap.get(winner.resourceId);
                    if (bObj instanceof com.transsion.baselib.db.download.DownloadBean) {
                        com.transsion.baselib.db.download.DownloadBean wb =
                                (com.transsion.baselib.db.download.DownloadBean) bObj;
                        wb.setSubjectId(cleanSid);
                        wb.setReadProgress(maxProgress);
                        wb.setRead(maxProgress > 0 ? 1 : 0);
                        wb.setUpdateTimeStamp(Long.valueOf(finalTs));
                    }
                }
            }
        } catch (Throwable t) {
            Log.e(TAG, "mergeDuplicatesForSubjectId failed for " + cleanSid, t);
        }
    }

    private static boolean isBetterDuplicateWinner(DbRowSummary cand, DbRowSummary current) {
        if (cand.fileExists != current.fileExists) return cand.fileExists;
        if (cand.isNativeRow != current.isNativeRow) return cand.isNativeRow;
        if ((cand.status != 5) != (current.status != 5)) return cand.status != 5;
        if (cand.updateTimeStamp != current.updateTimeStamp) {
            return cand.updateTimeStamp > current.updateTimeStamp;
        }
        return cand.readProgress > current.readProgress;
    }

    private static final class DbRowSummary {
        String url = "";
        String resourceId = "";
        String path = "";
        int se;
        int ep;
        int status;
        long readProgress;
        long updateTimeStamp;
        boolean fileExists;
        boolean isNativeRow;
    }

    public static com.transsion.baselib.db.download.DownloadBean buildDownloadBeanForEpisode(
            String rootDir,
            HistoryEntry entry,
            MatchRecord match,
            int epIdx,
            int epCount) {
        List<int[]> pairs = resolveEpisodesForEntry(entry, match);
        int se = 0;
        int ep = 0;
        if (!pairs.isEmpty()) {
            int idx = Math.max(0, Math.min(pairs.size() - 1, epIdx - 1));
            se = pairs.get(idx)[0];
            ep = pairs.get(idx)[1];
        }
        return buildDownloadBeanForEpisode(
                rootDir, entry, match, epIdx, Math.max(epCount, pairs.size()), se, ep, computedBaseTimestampMs);
    }

    public static com.transsion.baselib.db.download.DownloadBean buildDownloadBeanForEpisode(
            String rootDir,
            HistoryEntry entry,
            MatchRecord match,
            int epIdx,
            int epCount,
            int se,
            int ep,
            long baseTimestampMs) {
        String beanSubjectId = getBeanSubjectIdForRank(entry, match);
        boolean isSeries = (se > 0 || ep > 0 || epCount > 1 || entry.isSeriesType()
                || (match != null && match.matchedSubjectType == 2));
        if (isSeries) {
            if (se <= 0) se = 1;
            if (ep <= 0) ep = epIdx;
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
        String postId = "ported_post_" + entry.rank + "_" + epIdx;
        String cover = (match != null && match.coverUrl != null) ? match.coverUrl : "";
        String releaseDate = (match != null && match.releaseDate != null && !match.releaseDate.isEmpty())
                ? match.releaseDate
                : (entry.hintYear != null ? entry.hintYear : "");
        String genre = (match != null && match.genre != null) ? match.genre : "";
        String country = (match != null && match.countryName != null) ? match.countryName : "";
        String imdb = (match != null && match.imdbRate != null) ? match.imdbRate : "";
        int durSec = (match != null && match.durationSeconds > 0) ? match.durationSeconds : 0;

        String displayTitle = (match != null && match.matchedTitle != null && !match.matchedTitle.isEmpty() && !match.markedRemoved)
                ? match.matchedTitle
                : entry.cleanTitle;

        String safeFileToken = FileNameHelper.cleanSubjectToken(displayTitle);
        if (safeFileToken.isEmpty()) safeFileToken = "Movie_" + entry.rank;
        String fileName = isSeries
                ? (safeFileToken + "_S" + se + "E" + ep + "_rank" + entry.rank + ".mp4")
                : (safeFileToken + "_rank" + entry.rank + ".mp4");
        String path = new File(rootDir, fileName).getAbsolutePath();

        long baseTs = baseTimestampMs > 0 ? baseTimestampMs : DEFAULT_PORTED_BASE_TIMESTAMP_MS;
        long updateTs = baseTs - (entry.rank * 60000L) - epIdx;

        int epse = isSeries ? (se * 100 + ep) : 0;
        int totalEp = isSeries ? Math.max(epCount, ep) : 1;
        int dlType = isSeries ? 3 : 2;
        int subjType = isSeries ? 2 : 1;

        com.transsion.baselib.db.download.DownloadBean bean =
                new com.transsion.baselib.db.download.DownloadBean(
                        url,                        // url
                        resourceId,                 // resourceId
                        displayTitle,               // name
                        cover,                      // cover
                        Long.valueOf(epSize),       // size
                        postId,                     // postId (non-empty -> isInnerRes() == true)
                        entry.sizeText,             // sizeFormat
                        path,                       // path (non-existent -> "The video doesn't exist")
                        Long.valueOf(entry.duration), // duration (100000L)
                        Long.valueOf(updateTs),     // updateTimeStamp
                        epSize,                     // progress
                        1,                          // supportRanges
                        5,                          // status (5 = COMPLETED)
                        dlType,                     // type (2=Movie, 3=Series)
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
                        displayTitle,               // subjectName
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
                        subjType,                   // subjectType (1=Movie, 2=Series)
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

    @SuppressWarnings("unchecked")
    private static void clearEsHelperSeriesMap() {
        try {
            com.transsnet.downloader.manager.DownloadEsHelper helper =
                    com.transsnet.downloader.manager.DownloadEsHelper.m.a();
            for (String fieldName : new String[]{"c", "e"}) {
                try {
                    Field f = helper.getClass().getDeclaredField(fieldName);
                    f.setAccessible(true);
                    Object m = f.get(helper);
                    if (m instanceof Map) {
                        ((Map<?, ?>) m).clear();
                    }
                } catch (Throwable ignored) {}
            }
            // Rebuild helper.e (subjectId -> List<DownloadBean>) from helper.a (resourceId -> DownloadBean)
            ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();
            if (esMap != null) {
                Method vMethod = helper.getClass().getDeclaredMethod(
                        "V", String.class, com.transsion.baselib.db.download.DownloadBean.class);
                vMethod.setAccessible(true);
                for (Object val : esMap.values()) {
                    if (val instanceof com.transsion.baselib.db.download.DownloadBean) {
                        com.transsion.baselib.db.download.DownloadBean bean =
                                (com.transsion.baselib.db.download.DownloadBean) val;
                        String sid = bean.getSubjectId();
                        if (sid != null && !sid.isEmpty()) {
                            vMethod.invoke(helper, sid, bean);
                        }
                    }
                }
            }
        } catch (Throwable ignored) {}
    }

    /**
     * Unified bridge entrypoint invoked from SplashActivity.X(Object, Object, Object) in classes8.dex.
     *
     * Case 1: c is List<DownloadBean> -> onUpdateDownloadedList(a, b, c)
     * Case 2: b is DownloadBean       -> prepareBeanForRedownload(b) (from LocalVideoNotExistUtil$download$1)
     * Case 3: c is DownloadBean & b is View -> onDownloadedRowClick(a, b, c) (from DownloadedBaseFragment.B0)
     * Case 4: c is DownloadBean & b is BaseViewHolder -> onBindDownloadedItem(a, b, c) (from ly.f.D)
     */
    public static void dispatchHook(Object a, Object b, Object c) {
        try {
            if (c instanceof List) {
                onUpdateDownloadedList(a, b, (List<?>) c);
            } else if (b instanceof com.transsion.baselib.db.download.DownloadBean) {
                prepareBeanForRedownload((com.transsion.baselib.db.download.DownloadBean) b);
            } else if (c instanceof com.transsion.baselib.db.download.DownloadBean) {
                if (b instanceof View) {
                    onDownloadedRowClick(a, (View) b, (com.transsion.baselib.db.download.DownloadBean) c);
                } else {
                    onBindDownloadedItem(a, b, (com.transsion.baselib.db.download.DownloadBean) c);
                }
            }
        } catch (Throwable t) {
            Log.e(TAG, "dispatchHook error", t);
        }
    }

    /**
     * Invoked from DownloadedBaseFragment.B0(k, View, int) before checking bean.isFroYouList().
     * - If bean is unmatched ("ported_<rank>"), opens DownloadHistoryPortDialog so user can match it
     *   and temporarily sets bean.setFroYouList(true) so B0 returns immediately.
     * - If bean is matched, ensures bean is registered in DownloadEsHelper's cache so native
     *   LocalVideoDetailInterceptor opens LocalFileErrorDialog (to re-download) or plays the file.
     */
    public static void onDownloadedRowClick(
            Object fragmentObj,
            View view,
            final com.transsion.baselib.db.download.DownloadBean bean) {
        if (bean == null) return;
        registerDownloadCompletionListener();
        String sid = bean.getSubjectId();
        int rank = extractRankFromBean(bean);
        MatchRecord match = rank > 0 ? getMatchRecord(rank) : null;

        boolean isUnmatched = (sid == null || sid.isEmpty() || sid.startsWith("ported_"))
                && (match == null || match.subjectId == null || match.subjectId.isEmpty()
                        || match.subjectId.startsWith("ported_") || match.markedRemoved);

        if (isUnmatched && rank > 0) {
            bean.setFroYouList(true);
            postMain(new Runnable() {
                @Override
                public void run() {
                    bean.setFroYouList(false);
                }
            });
            Context ctx = view != null ? view.getContext() : getAppContext();
            if (ctx != null) {
                DownloadHistoryPortDialog.showForRank(ctx, rank);
            }
            return;
        }

        // Matched item: ensure subjectId has no #<rank> and bean is in DownloadEsHelper.a
        if (sid != null && sid.indexOf('#') > 0) {
            bean.setSubjectId(CloudFrontPlayInfoClient.stripRankSuffix(sid));
        }
        try {
            ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();
            if (esMap != null) {
                String resId = bean.getResourceId();
                if (resId != null && !resId.isEmpty()) {
                    esMap.put(resId, bean);
                }
            }
        } catch (Throwable ignored) {}
    }

    /**
     * Invoked from LocalVideoNotExistUtil$download$1.invokeSuspend (0xa05120) on Dispatchers.IO
     * when the user clicks "Re-download" inside LocalFileErrorDialog.
     */
    public static void prepareBeanForRedownload(com.transsion.baselib.db.download.DownloadBean bean) {
        if (bean == null) return;
        registerDownloadCompletionListener();
        try {
            int rank = extractRankFromBean(bean);
            HistoryEntry entry = rank > 0 ? getEntryByRank(rank) : null;
            MatchRecord match = rank > 0 ? getMatchRecord(rank) : null;

            String rawSid = bean.getSubjectId();
            if ((rawSid == null || rawSid.isEmpty() || rawSid.startsWith("ported_")) && match != null && !match.subjectId.isEmpty()) {
                rawSid = match.subjectId;
            }
            String cleanSid = CloudFrontPlayInfoClient.stripRankSuffix(rawSid);
            if (cleanSid == null || cleanSid.isEmpty() || cleanSid.startsWith("ported_")) {
                cleanSid = resolveOrAutoMatchSubjectId(rawSid);
                cleanSid = CloudFrontPlayInfoClient.stripRankSuffix(cleanSid);
            }
            if (cleanSid != null && !cleanSid.isEmpty()) {
                bean.setSubjectId(cleanSid);
            }

            if (entry != null && match != null) {
                applyMatchFieldsToBean(bean, entry, match);
            }

            boolean isSeries = bean.getSubjectType() == 2 || bean.getType() == 3 || bean.getSe() > 0 || bean.getEp() > 0;
            int se = isSeries ? (bean.getSe() > 0 ? bean.getSe() : 1) : 0;
            int ep = isSeries ? (bean.getEp() > 0 ? bean.getEp() : 1) : 0;
            bean.setSe(se);
            bean.setEp(ep);
            bean.setEpse(isSeries ? (se * 100 + ep) : 0);

            int res = bean.getResolution() > 0 ? bean.getResolution() : (entry != null && entry.resolution > 0 ? entry.resolution : 720);
            if (bean.getResolution() <= 0) {
                bean.setResolution(res);
            }

            // Ensure metadata (release year & episode title) is cached in FileNameHelper before DownloadUtil.s(bean)
            if (cleanSid != null && !cleanSid.isEmpty() && !cleanSid.startsWith("ported_")) {
                CloudFrontPlayInfoClient.ensureSubjectMetadata(cleanSid);
                if (isSeries) {
                    CloudFrontPlayInfoClient.fetchSubjectResourceJson(cleanSid, se, ep);
                }
            }

            // Probe exact reconstructed MP4 byte length from DashServer so DownloadTaskImpl2 ranges match 100%
            long exactLen = DashServer.probeExactLength(cleanSid, se, ep, res);
            if (exactLen > 0L) {
                bean.setSize(Long.valueOf(exactLen));
                bean.setSizeFormat(formatBytes(exactLen));
            }

            long sizeForUrl = exactLen > 0L
                    ? exactLen
                    : (bean.getSize() != null ? bean.getSize().longValue() : 0L);
            String oldUrl = bean.getUrl();
            String newUrl = DashServer.buildUrl(cleanSid, se, ep, res, sizeForUrl, "")
                    + (rank > 0 ? ("&histRank=" + rank + "&histEp=" + Math.max(1, ep)) : "");
            bean.setUrl(newUrl);
            bean.setSourceUrl(newUrl);

            String rootDir = "/storage/emulated/0/Android/data/com.community.oneroon/files/Download/d";
            try {
                String d = lj.b.a.e();
                if (d != null && !d.isEmpty()) rootDir = d;
            } catch (Throwable ignored) {}
            bean.setRootPath(rootDir);
            bean.setRootPathType(0);
            bean.setPath("");
            bean.setProgress(0L);
            bean.setStatus(0);
            long now = System.currentTimeMillis();
            bean.setUpdateTimeStamp(Long.valueOf(now));

            Context ctx = getAppContext();
            if (ctx != null) {
                com.transsion.baselib.db.AppDatabase appDb =
                        com.transsion.baselib.db.AppDatabase.p.b(ctx);
                a4.d writableDb = appDb.z().getWritableDatabase();
                if (oldUrl != null && !oldUrl.isEmpty() && !oldUrl.equals(newUrl)) {
                    try {
                        writableDb.J("DELETE FROM download_table WHERE url = ?", new Object[]{oldUrl});
                    } catch (Throwable ignored) {}
                }
                writableDb.j0("download_table", 5, toContentValues(bean));
            }

            ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();
            if (esMap != null) {
                if (oldUrl != null && !oldUrl.equals(newUrl)) {
                    esMap.remove(oldUrl);
                }
                if (bean.getResourceId() != null && !bean.getResourceId().isEmpty()) {
                    esMap.put(bean.getResourceId(), bean);
                }
            }
            clearEsHelperSeriesMap();
        } catch (Throwable t) {
            Log.e(TAG, "prepareBeanForRedownload error", t);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onUpdateDownloadedList(Object fragment, Object adapterObj, List<?> newList) {
        if (adapterObj == null || newList == null) return;
        ensureInitializedAsync();
        lastDownloadedFragment = fragment;
        lastDownloadedAdapter = adapterObj;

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
                    adapter.notifyDataSetChanged();
                    if (lm != null && savedPos >= 0 && savedPos < newList.size()) {
                        lm.scrollToPositionWithOffset(savedPos, savedOffset);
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
        try {
            final com.chad.library.adapter.base.viewholder.BaseViewHolder holder =
                    (com.chad.library.adapter.base.viewholder.BaseViewHolder) baseViewHolderObj;
            final View itemView = holder.itemView;

            boolean isSeriesFolder = bean.getStatus() == 10 || bean.isSeriesCollection();
            boolean fileExists = !isSeriesFolder && isFileOnDisk(bean.getPath());

            // Ensure "The video doesn't exist" (layout_no_file_tips) is shown when file is missing
            // and automatically cleared when the file has been re-downloaded!
            View noFileTips = holder.getView(com.transsnet.downloader.R$id.layout_no_file_tips);
            if (noFileTips != null) {
                noFileTips.setVisibility((!isSeriesFolder && !fileExists) ? View.VISIBLE : View.GONE);
            }
            if (!isSeriesFolder && fileExists) {
                View ivPlay = holder.getView(com.transsnet.downloader.R$id.iv_play);
                if (ivPlay instanceof ImageView) {
                    ((ImageView) ivPlay).setImageResource(com.transsnet.downloader.R$mipmap.ic_download_play);
                }
            }

            final int rank = extractRankFromBean(bean);
            if (rank <= 0) return;

            final HistoryEntry entry = getEntryByRank(rank);
            MatchRecord match = getMatchRecord(rank);
            if (entry != null && match != null) {
                applyMatchFieldsToBean(bean, entry, match);
            }

            if (isSeriesFolder && entry != null) {
                View tvSeriesCount = holder.getView(com.transsnet.downloader.R$id.tv_series_count);
                if (tvSeriesCount instanceof TextView) {
                    int count = bean.getCount() > 0 ? bean.getCount() : entry.episodes;
                    ((TextView) tvSeriesCount).setText("All " + count + " EP");
                }
            }

            if (itemView != null) {
                itemView.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override
                    public boolean onLongClick(View v) {
                        DownloadHistoryPortDialog.showForRank(v.getContext(), rank);
                        return true;
                    }
                });
            }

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
        if (match.matchedTitle != null && !match.matchedTitle.isEmpty() && !match.markedRemoved) {
            bean.setSubjectName(match.matchedTitle);
            bean.setName(match.matchedTitle);
        }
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
                    if (match.matchedTitle != null && !match.matchedTitle.isEmpty() && !match.markedRemoved) {
                        child.setSubjectName(match.matchedTitle);
                        child.setName(match.matchedTitle);
                    }
                    if (match.coverUrl != null && !match.coverUrl.isEmpty()) {
                        child.setCover(match.coverUrl);
                        child.setThumbnail(match.coverUrl);
                    }
                }
            }
        }
    }

    /**
     * Fetches the available seasons and per-season episode counts for a TV Series subjectId.
     */
    public static List<SeasonInfo> fetchSeriesSeasons(String subjectId, int fallbackEpCount) {
        List<SeasonInfo> out = new ArrayList<SeasonInfo>();
        String cleanSid = CloudFrontPlayInfoClient.stripRankSuffix(subjectId);
        if (cleanSid != null && !cleanSid.isEmpty() && !cleanSid.startsWith("ported_")) {
            String raw = CloudFrontPlayInfoClient.fetchSubjectSeasonInfoJson(cleanSid);
            parseSeasonsFromJsonInto(raw, out);
            if (out.isEmpty()) {
                String detailRaw = CloudFrontPlayInfoClient.fetchSubjectDetailJson(cleanSid);
                parseSeasonsFromJsonInto(detailRaw, out);
            }
        }
        if (out.isEmpty()) {
            out.add(new SeasonInfo(1, Math.max(1, fallbackEpCount)));
        }
        Collections.sort(out, new Comparator<SeasonInfo>() {
            @Override
            public int compare(SeasonInfo a, SeasonInfo b) {
                return a.se - b.se;
            }
        });
        return out;
    }

    private static void parseSeasonsFromJsonInto(String raw, List<SeasonInfo> out) {
        if (raw == null || raw.isEmpty()) return;
        try {
            JSONObject root = new JSONObject(raw);
            JSONObject data = root.optJSONObject("data");
            if (data == null) data = root;
            JSONArray seasonsArr = data.optJSONArray("seasons");
            if (seasonsArr == null) {
                JSONObject resObj = data.optJSONObject("resource");
                if (resObj != null) seasonsArr = resObj.optJSONArray("seasons");
            }
            if (seasonsArr == null) {
                JSONObject subjObj = data.optJSONObject("subject");
                if (subjObj != null) seasonsArr = subjObj.optJSONArray("seasons");
            }
            if (seasonsArr == null) return;
            Set<Integer> seenSe = new HashSet<Integer>();
            for (int i = 0; i < seasonsArr.length(); i++) {
                JSONObject sObj = seasonsArr.optJSONObject(i);
                if (sObj == null) continue;
                int se = sObj.optInt("se", i + 1);
                if (se <= 0) se = i + 1;
                int maxEp = sObj.optInt("maxEp", sObj.optInt("totalEpisode", 0));
                String allEp = sObj.optString("allEp", "").trim();
                List<Integer> epNums = new ArrayList<Integer>();
                if (!allEp.isEmpty()) {
                    String[] parts = allEp.split(",");
                    for (int k = 0; k < parts.length; k++) {
                        int e = parseIntSafe(parts[k], 0);
                        if (e > 0 && !epNums.contains(Integer.valueOf(e))) {
                            epNums.add(Integer.valueOf(e));
                        }
                    }
                }
                if (maxEp <= 0 && !epNums.isEmpty()) {
                    for (int k = 0; k < epNums.size(); k++) {
                        int e = epNums.get(k).intValue();
                        if (e > maxEp) maxEp = e;
                    }
                }
                if (maxEp <= 0) maxEp = 1;
                if (seenSe.add(Integer.valueOf(se))) {
                    SeasonInfo info = new SeasonInfo(se, maxEp);
                    if (!epNums.isEmpty()) {
                        info.episodes.clear();
                        Collections.sort(epNums);
                        info.episodes.addAll(epNums);
                    }
                    out.add(info);
                }
            }
        } catch (Throwable ignored) {}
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
            applyMatchToEntry(getAppContext(), rank, best, candidates.size(), false, "");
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
        if (out.isEmpty() && query != null) {
            String simplified = simplifySearchQuery(query);
            if (!simplified.isEmpty() && !simplified.equalsIgnoreCase(query)
                    && (fallbackQuery == null || !simplified.equalsIgnoreCase(fallbackQuery))) {
                searchCatalogInto(simplified, subjectType, out, seenIds);
            }
        }
        return out;
    }

    public static String simplifySearchQuery(String query) {
        if (query == null) return "";
        String s = query.trim();
        // Strip parenthetical or bracketed suffixes like "(Hindi)", "(2024)", "[1080P]"
        s = s.replaceAll("\\s*[\\(\\[][^\\)\\]]*[\\)\\]]\\s*", " ").trim();
        // Strip trailing Season/Episode markers like "S1", "Season 2", "- 1x01"
        s = s.replaceAll("(?i)\\s+(?:season\\s*\\d+|s\\d+(?:e\\d+)?|\\d+x\\d+)\\b.*$", "").trim();
        // Replace punctuation separators with spaces
        s = s.replace(':', ' ').replace('-', ' ').replace('_', ' ').replaceAll("\\s+", " ").trim();
        return s;
    }

    private static final List<String> LIVE_SEARCH_RESPONSES =
            Collections.synchronizedList(new ArrayList<String>());

    public static void recordLiveSearchResponse(String raw) {
        if (raw == null || raw.isEmpty() || !raw.contains("\"subjectId\"")) return;
        synchronized (LIVE_SEARCH_RESPONSES) {
            if (!LIVE_SEARCH_RESPONSES.contains(raw)) {
                LIVE_SEARCH_RESPONSES.add(0, raw);
                while (LIVE_SEARCH_RESPONSES.size() > 30) {
                    LIVE_SEARCH_RESPONSES.remove(LIVE_SEARCH_RESPONSES.size() - 1);
                }
            }
        }
    }

    private static void searchCatalogInto(
            String query,
            int subjectType,
            List<CandidateSubject> out,
            Set<String> seenIds) {
        if (query == null || query.trim().isEmpty()) return;
        String q = query.trim();

        // 0. Invoke MovieBox's native Retrofit SearchApi (Lyq/g; & Lyq/j;) directly
        // so we use the exact same Retrofit/OkHttp/Gson pipeline as normal app search
        invokeNativeSearchApi(q, subjectType, out, seenIds);

        // 1. Primary normal search endpoint: POST /wefeed-mobile-bff/subject-api/search/v2
        if (out.isEmpty()) {
            String rawV2 = CloudFrontPlayInfoClient.searchSubjectsV2Json(q, subjectType, 1, 10);
            if (rawV2 != null && !rawV2.isEmpty()) {
                parseSearchResponseInto(rawV2, out, seenIds);
            }
        }
        if (out.isEmpty()) {
            String rawV2More = CloudFrontPlayInfoClient.searchSubjectsV2Json(q, 0, 1, 24);
            if (rawV2More != null && !rawV2More.isEmpty()) {
                parseSearchResponseInto(rawV2More, out, seenIds);
            }
        }

        // 2. Work search endpoint: POST /wefeed-mobile-bff/subject-api/search (resultMode=1, includes accurateSubject + items)
        if (out.isEmpty()) {
            String rawV1 = CloudFrontPlayInfoClient.searchSubjectsV1Json(q, subjectType, 1, 24);
            if (rawV1 != null && !rawV1.isEmpty()) {
                parseSearchResponseInto(rawV1, out, seenIds);
            }
        }

        // 3. Search-suggest endpoint: GET /wefeed-mobile-bff/subject-api/search-suggest
        if (out.isEmpty()) {
            String rawSug = CloudFrontPlayInfoClient.searchSuggestJson(q, 24);
            if (rawSug != null && !rawSug.isEmpty()) {
                parseSearchResponseInto(rawSug, out, seenIds);
            }
        }

        // 4. UGC search endpoint: POST /wefeed-mobile-bff/ugc/search/result
        if (out.isEmpty()) {
            String rawUgc = CloudFrontPlayInfoClient.searchUgcJson(q, 1, 24);
            if (rawUgc != null && !rawUgc.isEmpty()) {
                parseSearchResponseInto(rawUgc, out, seenIds);
            }
        }

        // 5. Signed API_HOSTS + H5_HOSTS fallbacks
        if (out.isEmpty()) {
            String rawFb = CloudFrontPlayInfoClient.searchFallbackJson(q, subjectType, 1, 24);
            if (rawFb != null && !rawFb.isEmpty()) {
                parseSearchResponseInto(rawFb, out, seenIds);
            }
        }

        // 6. Check any live normal-search responses intercepted by AppPatch during this session
        if (out.isEmpty()) {
            String qLower = q.toLowerCase(Locale.US);
            List<String> snapshot;
            synchronized (LIVE_SEARCH_RESPONSES) {
                snapshot = new ArrayList<String>(LIVE_SEARCH_RESPONSES);
            }
            for (int i = 0; i < snapshot.size(); i++) {
                List<CandidateSubject> cached = new ArrayList<CandidateSubject>();
                parseSearchResponseInto(snapshot.get(i), cached, new HashSet<String>());
                for (int j = 0; j < cached.size(); j++) {
                    CandidateSubject c = cached.get(j);
                    if (c.title != null && c.title.toLowerCase(Locale.US).contains(qLower)
                            && seenIds.add(c.subjectId)) {
                        out.add(c);
                    }
                }
            }
        }
    }

    /**
     * Invokes MovieBox's native Retrofit SearchApi (Lyq/g;) and SearchNetManager (Lyq/j;)
     * directly via reflection & Kotlin Continuation, matching SearchResultViewModel$requestSearchResult$1
     * (0xc0aa8c in classes7.dex) instruction-for-instruction.
     */
    private static void invokeNativeSearchApi(
            String keyword,
            int subjectType,
            List<CandidateSubject> out,
            Set<String> seenIds) {
        if (keyword == null || keyword.isEmpty()) return;
        try {
            ClassLoader cl = DownloadHistoryManager.class.getClassLoader();
            Class<?> yqGClass = Class.forName("yq.g", true, cl);
            Class<?> zgCClass = Class.forName("zg.c", true, cl);
            Field fField = zgCClass.getDeclaredField("f");
            fField.setAccessible(true);
            Object lazy = fField.get(null);
            Method getVal = lazy.getClass().getMethod("getValue");
            getVal.setAccessible(true);
            Object netMgr = getVal.invoke(lazy);
            Method hMethod = zgCClass.getDeclaredMethod("h", Class.class);
            hMethod.setAccessible(true);
            Object searchApi = hMethod.invoke(netMgr, yqGClass);
            if (searchApi == null) return;

            com.google.gson.Gson gson = new com.google.gson.Gson();

            // 1. Call Lyq/g;->c(String host, RequestBody body, Continuation cont)
            // Exact match to SearchResultViewModel$requestSearchResult$1: {"page":1,"perPage":10,"keyword":...}
            try {
                com.google.gson.JsonObject jsonObj = new com.google.gson.JsonObject();
                jsonObj.addProperty("page", Integer.valueOf(1));
                jsonObj.addProperty("perPage", Integer.valueOf(10));
                jsonObj.addProperty("keyword", keyword);
                String bodyStr = jsonObj.toString();
                okhttp3.MediaType mt = okhttp3.MediaType.parse("application/json");
                okhttp3.RequestBody reqBody = okhttp3.RequestBody.create(mt, bodyStr);
                String activeHost = CloudFrontPlayInfoClient.getActiveHost();

                Method cMethod = yqGClass.getDeclaredMethod(
                        "c", String.class, okhttp3.RequestBody.class, kotlin.coroutines.Continuation.class);
                cMethod.setAccessible(true);
                Object dto = invokeSuspendMethod(cMethod, searchApi, new Object[]{activeHost, reqBody});
                if (dto != null && !dto.getClass().getName().contains("Failure")) {
                    String dtoJson = gson.toJson(dto);
                    if (dtoJson != null && !dtoJson.isEmpty()) {
                        parseSearchResponseInto(dtoJson, out, seenIds);
                    }
                }
            } catch (Throwable ignored) {}

            // 2. If still empty, call Lyq/j;->i(RequestSearchEntity, Continuation) -> /subject-api/search
            if (out.isEmpty()) {
                try {
                    Class<?> yqJClass = Class.forName("yq.j", true, cl);
                    Object searchNetMgr = yqJClass.getDeclaredConstructor().newInstance();
                    Class<?> reqEntityClass = Class.forName("com.transsion.search.net.RequestSearchEntity", true, cl);
                    Object reqEntity = reqEntityClass
                            .getDeclaredConstructor(int.class, int.class, String.class, int.class)
                            .newInstance(
                                    Integer.valueOf(1),
                                    Integer.valueOf(24),
                                    keyword,
                                    Integer.valueOf(subjectType >= 0 ? subjectType : 0));
                    Method iMethod = yqJClass.getDeclaredMethod(
                            "i", reqEntityClass, kotlin.coroutines.Continuation.class);
                    iMethod.setAccessible(true);
                    Object dto = invokeSuspendMethod(iMethod, searchNetMgr, new Object[]{reqEntity});
                    if (dto != null && !dto.getClass().getName().contains("Failure")) {
                        String dtoJson = gson.toJson(dto);
                        if (dtoJson != null && !dtoJson.isEmpty()) {
                            parseSearchResponseInto(dtoJson, out, seenIds);
                        }
                    }
                } catch (Throwable ignored) {}
            }

            // 3. If still empty, call Lyq/g;->d(keyword, 24, 1).a() -> /subject-api/search-suggest
            if (out.isEmpty()) {
                try {
                    Method dMethod = yqGClass.getDeclaredMethod("d", String.class, int.class, int.class);
                    dMethod.setAccessible(true);
                    Object observable = dMethod.invoke(searchApi, keyword, Integer.valueOf(24), Integer.valueOf(1));
                    if (observable != null) {
                        Method blockingFirst = observable.getClass().getMethod("a");
                        blockingFirst.setAccessible(true);
                        Object dto = blockingFirst.invoke(observable);
                        if (dto != null) {
                            String dtoJson = gson.toJson(dto);
                            if (dtoJson != null && !dtoJson.isEmpty()) {
                                parseSearchResponseInto(dtoJson, out, seenIds);
                            }
                        }
                    }
                } catch (Throwable ignored) {}
            }
        } catch (Throwable ignored) {}
    }

    private static Object invokeSuspendMethod(
            Method method,
            Object target,
            Object[] prefixArgs) throws Throwable {
        final Object[] resultHolder = new Object[1];
        final java.util.concurrent.CountDownLatch latch = new java.util.concurrent.CountDownLatch(1);
        kotlin.coroutines.Continuation<Object> cont = new kotlin.coroutines.Continuation<Object>() {
            @Override
            public kotlin.coroutines.CoroutineContext getContext() {
                return kotlin.coroutines.EmptyCoroutineContext.INSTANCE;
            }

            @Override
            public void resumeWith(Object result) {
                resultHolder[0] = result;
                latch.countDown();
            }
        };
        Object[] allArgs = new Object[prefixArgs.length + 1];
        System.arraycopy(prefixArgs, 0, allArgs, 0, prefixArgs.length);
        allArgs[prefixArgs.length] = cont;
        Object syncRet = method.invoke(target, allArgs);
        Object suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.f();
        if (syncRet != suspended) {
            return syncRet;
        }
        latch.await(8L, java.util.concurrent.TimeUnit.SECONDS);
        return resultHolder[0];
    }

    public static void parseSearchResponseInto(
            String raw,
            List<CandidateSubject> out,
            Set<String> seenIds) {
        if (raw == null || raw.isEmpty() || out == null) return;
        if (seenIds == null) seenIds = new HashSet<String>();
        int beforeCount = out.size();
        try {
            JSONObject root = new JSONObject(raw);
            JSONObject data = root.optJSONObject("data");
            if (data == null) data = root;

            // 1. accurateSubject (from /subject-api/search)
            JSONObject accObj = data.optJSONObject("accurateSubject");
            if (accObj != null) {
                extractCandidatesFromNode(accObj, out, seenIds);
            }
            JSONArray accArr = data.optJSONArray("accurateSubject");
            if (accArr != null) {
                for (int i = 0; i < accArr.length(); i++) {
                    extractCandidatesFromNode(accArr.optJSONObject(i), out, seenIds);
                }
            }

            // 2. results[] (from /subject-api/search/v2 -> SearchResultEntity.results -> SearchList.subjects)
            JSONArray results = data.optJSONArray("results");
            if (results != null) {
                for (int i = 0; i < results.length(); i++) {
                    extractCandidatesFromNode(results.optJSONObject(i), out, seenIds);
                }
            }

            // 3. items[] (from /subject-api/search, /subject-api/search-suggest, /web/subject/search)
            JSONArray items = data.optJSONArray("items");
            if (items != null) {
                for (int i = 0; i < items.length(); i++) {
                    extractCandidatesFromNode(items.optJSONObject(i), out, seenIds);
                }
            }

            // 4. subjects[]
            JSONArray subjects = data.optJSONArray("subjects");
            if (subjects != null) {
                for (int i = 0; i < subjects.length(); i++) {
                    extractCandidatesFromNode(subjects.optJSONObject(i), out, seenIds);
                }
            }

            // 5. verticalRanks[]
            JSONArray vRanks = data.optJSONArray("verticalRanks");
            if (vRanks != null) {
                for (int i = 0; i < vRanks.length(); i++) {
                    extractCandidatesFromNode(vRanks.optJSONObject(i), out, seenIds);
                }
            }

            // 6. _items[] (from /ugc/search/result -> UGCSearchResultData._items)
            JSONArray ugcItems = data.optJSONArray("_items");
            if (ugcItems != null) {
                for (int i = 0; i < ugcItems.length(); i++) {
                    extractCandidatesFromNode(ugcItems.optJSONObject(i), out, seenIds);
                }
            }

            // 7. convertData[]
            JSONArray convertData = data.optJSONArray("convertData");
            if (convertData != null) {
                for (int i = 0; i < convertData.length(); i++) {
                    extractCandidatesFromNode(convertData.optJSONObject(i), out, seenIds);
                }
            }

            // 8. Direct subject object
            extractCandidatesFromNode(data.optJSONObject("subject"), out, seenIds);
            if (!data.optString("subjectId", "").trim().isEmpty()) {
                addCandidateIfValid(data, data.optJSONArray("seasons"), out, seenIds);
            }
        } catch (Throwable t) {
            if (t.getMessage() != null && t.getMessage().contains("Stub")) {
                parseSearchResponseGsonFallback(raw, out, seenIds);
            } else {
                Log.e(TAG, "parseSearchResponseInto error", t);
            }
        }
        if (out.size() == beforeCount && raw.contains("\"subjectId\"")) {
            parseSearchResponseGsonFallback(raw, out, seenIds);
        }
    }

    private static void parseSearchResponseGsonFallback(
            String raw,
            List<CandidateSubject> out,
            Set<String> seenIds) {
        int idx = 0;
        while (idx < raw.length()) {
            int sidKey = raw.indexOf("\"subjectId\"", idx);
            if (sidKey < 0) break;
            int objStart = raw.lastIndexOf('{', sidKey);
            int objEnd = findMatchingBrace(raw, objStart);
            if (objStart >= 0 && objEnd > sidKey) {
                String slice = raw.substring(objStart, objEnd + 1);
                String sid = extractJsonStringField(slice, "subjectId");
                String title = extractJsonStringField(slice, "title");
                if (title.isEmpty()) title = extractJsonStringField(slice, "postTitle");
                if (title.isEmpty()) title = extractJsonStringField(slice, "name");
                if (!sid.isEmpty() && !title.isEmpty() && seenIds.add(sid)) {
                    CandidateSubject c = new CandidateSubject();
                    c.subjectId = sid;
                    c.title = title;
                    c.subjectType = extractJsonIntField(slice, "subjectType", 1);
                    c.releaseDate = extractJsonStringField(slice, "releaseDate");
                    c.countryName = extractJsonStringField(slice, "countryName");
                    c.genre = extractJsonStringField(slice, "genre");
                    c.imdbRate = extractJsonStringField(slice, "imdbRate");
                    if (c.imdbRate.isEmpty()) c.imdbRate = extractJsonStringField(slice, "imdbRatingValue");
                    c.description = extractJsonStringField(slice, "description");
                    c.totalEpisodes = extractJsonIntField(slice, "totalEpisode", 0);
                    String url = extractJsonStringField(slice, "url");
                    if (!url.isEmpty()) {
                        c.coverUrl = url;
                        c.thumbnailUrl = url;
                        c.pictureUrls.add(url);
                    }
                    out.add(c);
                }
            }
            idx = sidKey + 11;
        }
    }

    private static int findMatchingBrace(String s, int openIdx) {
        if (openIdx < 0 || openIdx >= s.length() || s.charAt(openIdx) != '{') return -1;
        int depth = 0;
        boolean inQuotes = false;
        for (int i = openIdx; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '"' && (i == 0 || s.charAt(i - 1) != '\\')) {
                inQuotes = !inQuotes;
            } else if (!inQuotes) {
                if (ch == '{') depth++;
                else if (ch == '}') {
                    depth--;
                    if (depth == 0) return i;
                }
            }
        }
        return -1;
    }

    private static String extractJsonStringField(String json, String key) {
        String token = "\"" + key + "\"";
        int k = json.indexOf(token);
        if (k < 0) return "";
        int colon = json.indexOf(':', k + token.length());
        if (colon < 0) return "";
        int q1 = json.indexOf('"', colon + 1);
        if (q1 < 0) return "";
        int q2 = json.indexOf('"', q1 + 1);
        if (q2 < 0) return "";
        return json.substring(q1 + 1, q2).trim();
    }

    private static int extractJsonIntField(String json, String key, int def) {
        String token = "\"" + key + "\"";
        int k = json.indexOf(token);
        if (k < 0) return def;
        int colon = json.indexOf(':', k + token.length());
        if (colon < 0) return def;
        int i = colon + 1;
        while (i < json.length() && Character.isWhitespace(json.charAt(i))) i++;
        int start = i;
        while (i < json.length() && (Character.isDigit(json.charAt(i)) || json.charAt(i) == '-')) i++;
        if (i > start) {
            return parseIntSafe(json.substring(start, i), def);
        }
        return def;
    }

    private static void extractCandidatesFromNode(
            JSONObject node,
            List<CandidateSubject> out,
            Set<String> seenIds) {
        if (node == null) return;
        JSONArray nodeSeasons = node.optJSONArray("seasons");

        // Direct Subject or SearchSubject
        if (!node.optString("subjectId", "").trim().isEmpty()
                && !node.optString("title", node.optString("postTitle", node.optString("name", ""))).trim().isEmpty()) {
            addCandidateIfValid(node, nodeSeasons, out, seenIds);
        }

        // Nested "subject" (e.g., SuggestEntity.subject, AccurateSubject.subject)
        JSONObject nestedSubj = node.optJSONObject("subject");
        if (nestedSubj != null) {
            addCandidateIfValid(nestedSubj, nodeSeasons, out, seenIds);
        }

        // Nested "subjects" array (e.g., SearchList.subjects, VerticalRank.subjects)
        JSONArray nestedSubjects = node.optJSONArray("subjects");
        if (nestedSubjects != null) {
            for (int i = 0; i < nestedSubjects.length(); i++) {
                extractCandidatesFromNode(nestedSubjects.optJSONObject(i), out, seenIds);
            }
        }

        // Nested "items" array
        JSONArray nestedItems = node.optJSONArray("items");
        if (nestedItems != null) {
            for (int i = 0; i < nestedItems.length(); i++) {
                extractCandidatesFromNode(nestedItems.optJSONObject(i), out, seenIds);
            }
        }

        // Nested "verticalRank" object
        JSONObject vr = node.optJSONObject("verticalRank");
        if (vr != null) {
            extractCandidatesFromNode(vr, out, seenIds);
        }

        // Nested "verticalRanks" array
        JSONArray vrs = node.optJSONArray("verticalRanks");
        if (vrs != null) {
            for (int i = 0; i < vrs.length(); i++) {
                extractCandidatesFromNode(vrs.optJSONObject(i), out, seenIds);
            }
        }

        // Nested "video" / "videos" (e.g., UGCSearchResultData)
        JSONObject video = node.optJSONObject("video");
        if (video != null && !video.optString("subjectId", "").trim().isEmpty()) {
            addCandidateIfValid(video, null, out, seenIds);
        }
        JSONArray videos = node.optJSONArray("videos");
        if (videos != null) {
            for (int i = 0; i < videos.length(); i++) {
                JSONObject v = videos.optJSONObject(i);
                if (v != null && !v.optString("subjectId", "").trim().isEmpty()) {
                    addCandidateIfValid(v, null, out, seenIds);
                }
            }
        }
    }

    private static void addCandidateIfValid(
            JSONObject subj,
            JSONArray seasons,
            List<CandidateSubject> out,
            Set<String> seenIds) {
        CandidateSubject c = parseCandidateFromSubjectJson(subj);
        if (c == null || c.subjectId.isEmpty()) return;
        if (c.totalEpisodes <= 0 && seasons != null && seasons.length() > 0) {
            int epSum = 0;
            for (int i = 0; i < seasons.length(); i++) {
                JSONObject sObj = seasons.optJSONObject(i);
                if (sObj != null) {
                    epSum += Math.max(0, sObj.optInt("maxEp", sObj.optInt("totalEpisode", 0)));
                }
            }
            if (epSum > 0) c.totalEpisodes = epSum;
        }
        if (seenIds.add(c.subjectId)) {
            out.add(c);
        }
    }

    public static CandidateSubject parseCandidateFromSubjectJson(JSONObject subj) {
        if (subj == null) return null;
        String sid = subj.optString("subjectId", "").trim();
        if (sid.isEmpty()) return null;
        String title = subj.optString("title", "").trim();
        if (title.isEmpty()) title = subj.optString("postTitle", subj.optString("name", "")).trim();
        if (title.isEmpty()) return null;

        CandidateSubject c = new CandidateSubject();
        c.subjectId = sid;
        c.title = title;
        int defaultType = subj.optBoolean("series", false) ? 2 : 1;
        c.subjectType = subj.optInt("subjectType", defaultType);
        if (c.subjectType <= 0) c.subjectType = defaultType;
        c.releaseDate = subj.optString("releaseDate", "").trim();
        c.countryName = subj.optString("countryName", "").trim();
        c.genre = subj.optString("genre", "").trim();
        c.imdbRate = subj.optString("imdbRate", subj.optString("imdbRatingValue", "")).trim();
        c.description = subj.optString("description", "").trim();
        int durSec = subj.optInt("durationSeconds", 0);
        if (durSec <= 0) durSec = subj.optInt("duration", 0);
        c.durationSeconds = durSec;
        c.totalEpisodes = subj.optInt("totalEpisode", subj.optInt("seNum", 0));

        JSONObject cover = subj.optJSONObject("cover");
        if (cover != null) {
            c.coverUrl = cover.optString("url", "").trim();
            c.thumbnailUrl = cover.optString("thumbnail", c.coverUrl).trim();
            if (!c.coverUrl.isEmpty()) {
                c.pictureUrls.add(c.coverUrl);
            }
        } else {
            String coverStr = subj.optString("cover", "").trim();
            if (coverStr.startsWith("http")) {
                c.coverUrl = coverStr;
                c.thumbnailUrl = coverStr;
                c.pictureUrls.add(coverStr);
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
        JSONObject stillsObj = subj.optJSONObject("stills");
        if (stillsObj != null) {
            String stUrl = stillsObj.optString("url", "").trim();
            if (!stUrl.isEmpty() && !c.pictureUrls.contains(stUrl)) {
                c.pictureUrls.add(stUrl);
                if (c.coverUrl.isEmpty()) c.coverUrl = stUrl;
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
        enrichCandidateDetails(candidate, true);
    }

    public static void enrichCandidateDetails(CandidateSubject candidate, boolean allowSlowFallbacks) {
        if (candidate == null || candidate.subjectId.isEmpty()) return;
        try {
            String detailRaw = CloudFrontPlayInfoClient.fetchSubjectDetailJson(
                    candidate.subjectId, allowSlowFallbacks);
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
            String resRaw = CloudFrontPlayInfoClient.fetchSubjectResourceJson(
                    candidate.subjectId, se, ep, allowSlowFallbacks);
            if (resRaw != null && !resRaw.isEmpty()) {
                JSONObject root = new JSONObject(resRaw);
                JSONObject data = root.optJSONObject("data");
                if (data == null) data = root;
                StringBuilder sb = new StringBuilder();
                Set<Integer> seenRes = new HashSet<Integer>();

                JSONArray downloads = data.optJSONArray("downloads");
                if (downloads != null && downloads.length() > 0) {
                    for (int i = 0; i < downloads.length(); i++) {
                        JSONObject d = downloads.optJSONObject(i);
                        if (d == null) continue;
                        int r = d.optInt("resolution", 0);
                        long sz = parseLongSafe(d.optString("size", "0"), d.optLong("size", 0L));
                        if (r > 0 && sz > 0 && seenRes.add(Integer.valueOf(r))) {
                            if (sb.length() > 0) sb.append(" · ");
                            sb.append(r).append("P: ").append(formatBytes(sz));
                        }
                    }
                }

                JSONArray list = data.optJSONArray("list");
                if (list != null && list.length() > 0) {
                    for (int i = 0; i < list.length(); i++) {
                        JSONObject item = list.optJSONObject(i);
                        if (item == null) continue;
                        JSONArray resolutions = item.optJSONArray("resolutions");
                        if (resolutions != null) {
                            for (int j = 0; j < resolutions.length(); j++) {
                                JSONObject ro = resolutions.optJSONObject(j);
                                if (ro == null) continue;
                                int r = ro.optInt("resolution", 0);
                                long sz = parseLongSafe(ro.optString("size", "0"), ro.optLong("size", 0L));
                                if (r > 0 && sz > 0 && seenRes.add(Integer.valueOf(r))) {
                                    if (sb.length() > 0) sb.append(" · ");
                                    sb.append(r).append("P: ").append(formatBytes(sz));
                                }
                            }
                        }
                        int r = item.optInt("resolution", 0);
                        long sz = parseLongSafe(item.optString("size", "0"), item.optLong("size", 0L));
                        if (r > 0 && sz > 0 && seenRes.add(Integer.valueOf(r))) {
                            if (sb.length() > 0) sb.append(" · ");
                            sb.append(r).append("P: ").append(formatBytes(sz));
                        }
                    }
                }

                JSONArray detectors = data.optJSONArray("resourceDetectors");
                if (detectors != null && detectors.length() > 0) {
                    for (int i = 0; i < detectors.length(); i++) {
                        JSONObject det = detectors.optJSONObject(i);
                        if (det == null) continue;
                        JSONArray resList = det.optJSONArray("resolutionList");
                        if (resList != null) {
                            for (int j = 0; j < resList.length(); j++) {
                                JSONObject ro = resList.optJSONObject(j);
                                if (ro == null) continue;
                                int r = ro.optInt("resolution", 0);
                                long sz = parseLongSafe(ro.optString("size", "0"), ro.optLong("size", 0L));
                                if (r > 0 && sz > 0 && seenRes.add(Integer.valueOf(r))) {
                                    if (sb.length() > 0) sb.append(" · ");
                                    sb.append(r).append("P: ").append(formatBytes(sz));
                                }
                            }
                        }
                    }
                }

                if (sb.length() > 0) {
                    candidate.resolutionSummary = sb.toString();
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
            score -= i * 2;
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

    public static void applyMatchToEntry(
            Context context,
            final int rank,
            CandidateSubject candidate,
            int candidateCount,
            boolean userConfirmed) {
        MatchRecord prev = getMatchRecord(rank);
        String prevSpec = (prev != null && prev.selectedEpisodesSpec != null) ? prev.selectedEpisodesSpec : "";
        applyMatchToEntry(context, rank, candidate, candidateCount, userConfirmed, prevSpec);
    }

    /**
     * Links a selected CandidateSubject (and optional selectedEpisodesSpec for series)
     * to Rank #rank in SharedPreferences, oneroom-db, DownloadEsHelper cache, and active UI adapter,
     * and merges any duplicates sharing the same canonical subjectId.
     */
    public static void applyMatchToEntry(
            Context context,
            final int rank,
            CandidateSubject candidate,
            int candidateCount,
            boolean userConfirmed,
            String selectedEpisodesSpec) {
        if (context == null) context = getAppContext();
        HistoryEntry entry = getEntryByRank(rank);
        if (entry == null || candidate == null) return;

        MatchRecord rec = new MatchRecord();
        rec.subjectId = CloudFrontPlayInfoClient.stripRankSuffix(candidate.subjectId);
        rec.matchedTitle = candidate.title;
        rec.matchedSubjectType = candidate.subjectType;
        rec.coverUrl = candidate.coverUrl;
        rec.releaseDate = candidate.releaseDate;
        rec.genre = candidate.genre;
        rec.countryName = candidate.countryName;
        rec.imdbRate = candidate.imdbRate;
        rec.durationSeconds = candidate.durationSeconds;
        rec.candidateCount = Math.max(1, candidateCount);
        rec.userConfirmed = userConfirmed;
        rec.markedRemoved = false;
        rec.selectedEpisodesSpec = selectedEpisodesSpec != null ? selectedEpisodesSpec : "";

        saveMatchRecord(context, rank, rec);
        if (!rec.subjectId.isEmpty() && !rec.releaseDate.isEmpty()) {
            FileNameHelper.recordMetadata(
                    rec.subjectId,
                    rec.matchedTitle != null && !rec.matchedTitle.isEmpty() ? rec.matchedTitle : entry.cleanTitle,
                    rec.releaseDate,
                    null, 0, 0, null);
        }

        updateRankInDbAndCache(context, entry, rec);
        if (userConfirmed) {
            postDownloadRefreshEvent();
        } else {
            refreshVisibleAdapterRowOnMainThread(rank, entry, rec);
        }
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
        recordActivityContext(context);
        try {
            String rootDir = "/storage/emulated/0/Android/data/com.community.oneroon/files/Download/d";
            try {
                String d = lj.b.a.e();
                if (d != null && !d.isEmpty()) rootDir = d;
            } catch (Throwable ignored) {}

            com.transsion.baselib.db.AppDatabase appDb =
                    com.transsion.baselib.db.AppDatabase.p.b(context);
            a4.d writableDb = appDb.z().getWritableDatabase();
            endAnyDanglingTransactions(writableDb);
            long baseTs = computePortedBaseTimestampMs(writableDb);
            ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();

            boolean inTx = false;
            try {
                writableDb.A(); // beginTransaction()
                inTx = true;
            } catch (Throwable ignored) {}
            try {
                writeEntryRowsToDb(writableDb, esMap, rootDir, entry, rec, baseTs);
                String beanSid = getBeanSubjectIdForRank(entry, rec);
                if (beanSid != null && !beanSid.startsWith("ported_")) {
                    mergeDuplicatesForSubjectId(writableDb, esMap, beanSid);
                }
                if (inTx) {
                    writableDb.I(); // setTransactionSuccessful()
                }
            } finally {
                if (inTx) {
                    try {
                        writableDb.L(); // endTransaction()
                    } catch (Throwable ignored) {}
                }
            }
            clearEsHelperSeriesMap();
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
     * Triggers an immediate re-download for Rank #rank (all selected episodes for a series,
     * or the movie file) using MovieBox's native DownloadManagerImpl on a background thread.
     */
    public static boolean triggerRedownload(final Context context, final int rank) {
        final Context ctx = context != null ? context : getAppContext();
        if (ctx == null) return false;
        final HistoryEntry entry = getEntryByRank(rank);
        if (entry == null) return false;

        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    MatchRecord match = getMatchRecord(rank);
                    if (match == null || match.subjectId == null || match.subjectId.isEmpty() || match.subjectId.startsWith("ported_")) {
                        String resolved = resolveOrAutoMatchSubjectId("ported_" + rank);
                        match = getMatchRecord(rank);
                        if (resolved == null || resolved.startsWith("ported_")) {
                            return;
                        }
                    }
                    String rootDir = lj.b.a.e();
                    List<int[]> epPairs = resolveEpisodesForEntry(entry, match);
                    int epCount = epPairs.size();
                    Application app = com.blankj.utilcode.util.Utils.a();
                    for (int idx = 0; idx < epCount; idx++) {
                        int se = epPairs.get(idx)[0];
                        int ep = epPairs.get(idx)[1];
                        com.transsion.baselib.db.download.DownloadBean bean =
                                buildDownloadBeanForEpisode(
                                        rootDir, entry, match, idx + 1, epCount, se, ep, computedBaseTimestampMs);
                        prepareBeanForRedownload(bean);
                        String createdPath = com.transsnet.downloader.util.DownloadUtil.a.s(bean);
                        bean.setPath(createdPath);
                        com.transsnet.downloader.manager.p.a.a(app).p(bean);
                    }
                    postDownloadRefreshEvent();
                } catch (Throwable tr) {
                    Log.e(TAG, "triggerRedownload background failed for rank " + rank, tr);
                }
            }
        }, "mb-redownload-" + rank);
        t.setDaemon(true);
        t.start();
        return true;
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
            com.transsnet.flow.event.FlowEventBus bus =
                    com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
                            .getApplicationScopeViewModel(com.transsnet.flow.event.FlowEventBus.class);
            try {
                my.a refreshEv = new my.a();
                bus.postEvent(my.a.class.getName(), refreshEv, 0L);
            } catch (Throwable ignored) {}
            try {
                com.transsnet.flow.event.sync.event.DownloadRefreshEvent ev =
                        new com.transsnet.flow.event.sync.event.DownloadRefreshEvent("", "", false, false, 12, null);
                String name = com.transsnet.flow.event.sync.event.DownloadRefreshEvent.class.getName();
                bus.postEvent(name, ev, 0L);
            } catch (Throwable ignored) {}
        } catch (Throwable ignored) {}

        postMain(new Runnable() {
            @Override
            public void run() {
                try {
                    refreshDownloadedFragmentInstance(lastDownloadedFragment);
                } catch (Throwable ignored) {}
                try {
                    Object act = lastKnownActivity;
                    if (act != null) {
                        Method getFm = act.getClass().getMethod("getSupportFragmentManager");
                        Object fm = getFm.invoke(act);
                        refreshFragmentsInManager(fm);
                    }
                } catch (Throwable ignored) {}
            }
        });
    }

    private static void refreshFragmentsInManager(Object fm) {
        if (fm == null) return;
        try {
            Method getFragments = fm.getClass().getMethod("getFragments");
            List<?> frags = (List<?>) getFragments.invoke(fm);
            if (frags == null) return;
            for (int i = 0; i < frags.size(); i++) {
                Object frag = frags.get(i);
                if (frag == null) continue;
                refreshDownloadedFragmentInstance(frag);
                try {
                    Method getChildFm = frag.getClass().getMethod("getChildFragmentManager");
                    Object childFm = getChildFm.invoke(frag);
                    refreshFragmentsInManager(childFm);
                } catch (Throwable ignored) {}
            }
        } catch (Throwable ignored) {}
    }

    private static void refreshDownloadedFragmentInstance(Object frag) {
        if (frag == null) return;
        String clsName = frag.getClass().getName();
        if (clsName.contains("DownloadedListFragment") || clsName.contains("DownloadedBaseFragment")) {
            try {
                Method l1 = frag.getClass().getDeclaredMethod("l1");
                l1.setAccessible(true);
                l1.invoke(frag);
            } catch (Throwable ignored) {}
            try {
                Method s0 = findMethodInHierarchy(frag.getClass(), "s0");
                if (s0 != null) {
                    s0.setAccessible(true);
                    Object vm = s0.invoke(frag);
                    if (vm != null) {
                        invokeViewModelRefresh(vm);
                    }
                }
            } catch (Throwable ignored) {}
        } else if (clsName.contains("FileManagerFragment")) {
            try {
                Method t0 = frag.getClass().getDeclaredMethod("T0");
                t0.setAccessible(true);
                t0.invoke(frag);
            } catch (Throwable ignored) {}
            try {
                Method j0 = findMethodInHierarchy(frag.getClass(), "j0");
                if (j0 != null) {
                    j0.setAccessible(true);
                    Object vm = j0.invoke(frag);
                    if (vm != null) {
                        invokeViewModelRefresh(vm);
                    }
                }
            } catch (Throwable ignored) {}
        }
    }

    private static void invokeViewModelRefresh(Object vm) {
        if (vm == null) return;
        try {
            Method mMethod = vm.getClass().getDeclaredMethod("M", boolean.class);
            mMethod.setAccessible(true);
            mMethod.invoke(vm, Boolean.TRUE);
        } catch (Throwable ignored) {}
        try {
            Method hMethod = vm.getClass().getDeclaredMethod("H");
            hMethod.setAccessible(true);
            hMethod.invoke(vm);
        } catch (Throwable ignored) {}
    }

    private static Method findMethodInHierarchy(Class<?> cls, String name) {
        Class<?> cur = cls;
        while (cur != null && cur != Object.class) {
            try {
                return cur.getDeclaredMethod(name);
            } catch (NoSuchMethodException ignored) {
                cur = cur.getSuperclass();
            }
        }
        return null;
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
