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
import java.lang.ref.WeakReference;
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
    private static final String KEY_SEEDED = "seeded_485_v3_native";
    // Baseline timestamp in the past (2024-08-22T19:30:00Z) so ported entries are always
    // older than any downloads the user has made or makes in the current app.
    private static final long DEFAULT_PORTED_BASE_TIMESTAMP_MS = 1724355000000L;
    private static final Pattern PAREN_SUFFIX = Pattern.compile("^(.*?)\\s*\\(([^()]+)\\)\\s*$");
    private static final Pattern YEAR_PATTERN = Pattern.compile("\\b(19\\d{2}|20\\d{2})\\b");
    private static final Pattern WATCHED_PCT = Pattern.compile("(\\d+)%");
    private static final Pattern SE_EP_PATTERN = Pattern.compile("(?i)S(\\d+)\\s*E(\\d+)");

    private static final AtomicBoolean INIT_STARTED = new AtomicBoolean(false);
    private static final AtomicBoolean INIT_COMPLETE = new AtomicBoolean(false);
    private static final Object LOAD_LOCK = new Object();
    private static volatile boolean localReady;
    private static volatile Context applicationContext;
    private static final HistoryLoadGate LOCAL_LOAD = new HistoryLoadGate();
    private static final java.util.concurrent.ExecutorService LOCAL_IO =
            java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() {
                @Override public Thread newThread(Runnable r) {
                    Thread t = new Thread(r, "mb-history-local"); t.setDaemon(true); return t;
                }
            });
    /** Optional catalog lookups (naming the exact-title alternative); never on UI/interceptor threads. */
    private static final java.util.concurrent.ExecutorService HISTORY_IO =
            java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() {
                @Override public Thread newThread(Runnable r) {
                    Thread t = new Thread(r, "mb-history-io"); t.setDaemon(true); return t;
                }
            });
    private static final AtomicBoolean SEEDED_MEM = new AtomicBoolean(false);
    private static final AtomicBoolean BG_SYNC_RUNNING = new AtomicBoolean(false);
    private static volatile HistoryMatcherRequests.Operation backgroundSearch;
    static void pauseBackgroundCatalogWork() {
        HistoryMatcherRequests.Operation operation = backgroundSearch;
        if (operation != null) operation.cancel();
    }
    private static final AtomicBoolean LISTENER_REGISTERED = new AtomicBoolean(false);
    private static final Object SEED_LOCK = new Object();
    private static final Object DB_LOCK = new Object();
    private static final Object MATCH_LOCK = new Object();
    private static final Set<Integer> NATIVE_SYNC_QUEUED = Collections.newSetFromMap(
            new ConcurrentHashMap<Integer, Boolean>());
    private static final Set<Integer> ALTERNATE_LOOKUP_QUEUED = Collections.newSetFromMap(
            new ConcurrentHashMap<Integer, Boolean>());
    private static final java.util.concurrent.ExecutorService NATIVE_SYNC =
            java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() {
                @Override public Thread newThread(Runnable r) {
                    Thread t = new Thread(r, "mb-history-native-sync");
                    t.setDaemon(true);
                    return t;
                }
            });
    private static final AtomicBoolean EXACT_SCAN_RUNNING = new AtomicBoolean(false);
    private static final java.util.concurrent.CopyOnWriteArrayList<WeakReference<Runnable>> HISTORY_CHANGE_LISTENERS =
            new java.util.concurrent.CopyOnWriteArrayList<WeakReference<Runnable>>();
    public static void addHistoryChangeListener(Runnable listener) {
        removeHistoryChangeListener(listener);
        if (listener != null) HISTORY_CHANGE_LISTENERS.add(new WeakReference<Runnable>(listener));
    }
    public static void removeHistoryChangeListener(Runnable listener) {
        for (WeakReference<Runnable> ref : HISTORY_CHANGE_LISTENERS)
            if (ref.get() == null || ref.get() == listener) HISTORY_CHANGE_LISTENERS.remove(ref);
    }
    private static volatile Handler mainHandler;
    private static volatile long computedBaseTimestampMs = DEFAULT_PORTED_BASE_TIMESTAMP_MS;
    private static final java.util.concurrent.Executor MAIN_POSTER = new java.util.concurrent.Executor() {
        @Override public void execute(Runnable task) {
            if (!postMain(task)) throw new java.util.concurrent.RejectedExecutionException("Main loop unavailable");
        }
    };
    private static final CoalescedRefresh LOCAL_REFRESH = new CoalescedRefresh(MAIN_POSTER, new Runnable() {
        @Override public void run() {
            for (WeakReference<Runnable> ref : HISTORY_CHANGE_LISTENERS) {
                Runnable listener = ref.get();
                if (listener == null) HISTORY_CHANGE_LISTENERS.remove(ref);
                else try { listener.run(); } catch (RuntimeException ignored) {}
            }
        }
    });
    private static final CoalescedRefresh NATIVE_REFRESH = new CoalescedRefresh(MAIN_POSTER, new Runnable() {
        @Override public void run() { dispatchNativeRefresh(); }
    });

    private static boolean postMain(Runnable r) {
        try {
            Handler h = mainHandler;
            if (h == null) { h = new Handler(Looper.getMainLooper()); mainHandler = h; }
            return h.post(r);
        } catch (Throwable ignored) { return false; }
    }

    private static volatile List<HistoryEntry> ENTRIES = Collections.emptyList();
    private static final Map<Integer, HistoryEntry> ENTRY_BY_RANK = new ConcurrentHashMap<Integer, HistoryEntry>();
    private static final Map<Integer, MatchRecord> MATCH_BY_RANK = new ConcurrentHashMap<Integer, MatchRecord>();
    private static final Set<String> DUPLICATE_CLEAN_TITLES = new HashSet<String>();

    private static volatile WeakReference<Object> lastDownloadedFragment = new WeakReference<Object>(null);
    private static volatile WeakReference<Object> lastDownloadedAdapter = new WeakReference<Object>(null);

    public static void recordActivityContext(Context ctx) {
        // Compatibility entry point. Refresh through lifecycle-aware native events, never a retained Activity tree.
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
        public int selectedMovieResolution;
        // Old candidateCount is the TOTAL number of suggestions, not exact-title confidence.
        public int exactMatchCount = -1;
        public boolean exactMatchComplete;
        public boolean exactMatchSafe;
        public String exactMatchSubjectId = "";
        public String exactMatchQuery = "";
        public long exactCheckedAt;
        public boolean autoVerified;
        public int resourceVersion;
        public boolean nativeSyncComplete;
        public String nativeSyncMessage = "Waiting to sync native download resources.";
        /**
         * CatalogSubjectCapability of this subjectId: 1 has files, -1 is a trailer-only/empty
         * subject, 0 not measured. A confirmed -1 must never be presented as a download.
         */
        public int catalogCapability = CatalogSubjectCapability.UNKNOWN;
        /** True when another exact-title subject owns files and this one does not. */
        public boolean catalogAlternateAvailable;
        /** Catalog title of the resource-bearing subject, for a one-tap repair. */
        public String catalogAlternateTitle = "";
        public final Map<String, HistoryResources.Resource> nativeResources =
                new LinkedHashMap<String, HistoryResources.Resource>();

        public MatchRecord copy() {
            MatchRecord c = fromJson(toJson().toString());
            if (c == null) throw new IllegalStateException("Cannot copy history match");
            return c;
        }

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
                o.put("selectedMovieResolution", selectedMovieResolution);
                o.put("exactMatchCount", exactMatchCount);
                o.put("exactMatchComplete", exactMatchComplete);
                o.put("exactMatchSafe", exactMatchSafe);
                o.put("exactMatchSubjectId", exactMatchSubjectId);
                o.put("exactMatchQuery", exactMatchQuery);
                o.put("exactCheckedAt", exactCheckedAt);
                o.put("autoVerified", autoVerified);
                o.put("resourceVersion", resourceVersion);
                o.put("nativeSyncComplete", nativeSyncComplete);
                o.put("nativeSyncMessage", nativeSyncMessage);
                o.put("catalogCapability", catalogCapability);
                o.put("catalogAlternateAvailable", catalogAlternateAvailable);
                o.put("catalogAlternateTitle", catalogAlternateTitle != null ? catalogAlternateTitle : "");
                JSONArray resources = new JSONArray();
                for (HistoryResources.Resource r : nativeResources.values()) resources.put(r.toJson());
                o.put("nativeResources", resources);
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
                r.selectedMovieResolution = o.optInt("selectedMovieResolution", 0);
                r.exactMatchCount = o.optInt("exactMatchCount", -1);
                r.exactMatchComplete = o.optBoolean("exactMatchComplete", false);
                r.exactMatchSafe = o.optBoolean("exactMatchSafe", false);
                r.exactMatchSubjectId = o.optString("exactMatchSubjectId", "");
                r.exactMatchQuery = o.optString("exactMatchQuery", "");
                r.exactCheckedAt = o.optLong("exactCheckedAt", 0L);
                r.autoVerified = o.optBoolean("autoVerified", false);
                r.resourceVersion = o.optInt("resourceVersion", 0);
                r.nativeSyncComplete = o.optBoolean("nativeSyncComplete", false);
                r.nativeSyncMessage = o.optString("nativeSyncMessage", "Waiting to sync native download resources.");
                r.catalogCapability = o.optInt("catalogCapability", CatalogSubjectCapability.UNKNOWN);
                r.catalogAlternateAvailable = o.optBoolean("catalogAlternateAvailable", false);
                r.catalogAlternateTitle = o.optString("catalogAlternateTitle", "");
                JSONArray resources = o.optJSONArray("nativeResources");
                if (resources != null) for (int i = 0; i < resources.length(); i++) {
                    HistoryResources.Resource res = HistoryResources.fromJson(resources.optJSONObject(i));
                    if (res != null && r.subjectId.equals(res.subjectId)) r.nativeResources.put(res.episodeKey(), res);
                }
                return r;
            } catch (Throwable t) {
                return null;
            }
        }
    }

    public static final class SeasonInfo {
        public int se;
        public int maxEp;
        public boolean catalogBacked;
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
        public boolean subjectTypeKnown;
        public String releaseDate = "";
        public String countryName = "";
        public String genre = "";
        public String imdbRate = "";
        public String description = "";
        public int durationSeconds = 0;
        public int totalEpisodes = 0;
        public String coverUrl = "";
        public String thumbnailUrl = "";
        public final List<String> pictureUrls = new java.util.concurrent.CopyOnWriteArrayList<String>();
        public String trailerUrl = "";
        public volatile String resolutionSummary = "";
        volatile HistoryCatalogQualities catalogQualities = HistoryCatalogQualities.EMPTY;
        volatile boolean detailsLoaded;
        /** CatalogSubjectCapability from the search/detail response, when the field is present. */
        public volatile int catalogCapability = CatalogSubjectCapability.UNKNOWN;

        synchronized void setQualities(HistoryCatalogQualities qualities) {
            catalogQualities = catalogQualities.merge(qualities);
            resolutionSummary = catalogQualities.summary();
        }

        synchronized CandidateSubject copy() {
            CandidateSubject c = new CandidateSubject();
            c.subjectId = subjectId; c.title = title; c.subjectType = subjectType; c.subjectTypeKnown = subjectTypeKnown;
            c.releaseDate = releaseDate; c.countryName = countryName; c.genre = genre; c.imdbRate = imdbRate;
            c.description = description; c.durationSeconds = durationSeconds; c.totalEpisodes = totalEpisodes;
            c.coverUrl = coverUrl; c.thumbnailUrl = thumbnailUrl; c.pictureUrls.addAll(pictureUrls);
            c.trailerUrl = trailerUrl; c.catalogQualities = catalogQualities; c.resolutionSummary = resolutionSummary;
            c.detailsLoaded = detailsLoaded; c.catalogCapability = catalogCapability;
            return c;
        }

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

    public interface LocalHistoryListener { void onReady(boolean ready); }

    private static Context rememberApplication(Context context) {
        if (context != null) {
            Context app = context.getApplicationContext();
            // Application context only: do not retain a dialog/activity for local I/O.
            if (app != null) applicationContext = app;
            else if (context instanceof Application) applicationContext = context;
        }
        return getAppContext();
    }

    public static void loadLocalHistoryAsync(Context context, final LocalHistoryListener listener) {
        final Context app = rememberApplication(context);
        if (app == null) {
            if (listener != null) postMain(new Runnable() {
                @Override public void run() { listener.onReady(false); }
            });
            return; // no latch is set when context is unavailable; the next caller can retry
        }
        LOCAL_LOAD.load(LOCAL_IO, new HistoryLoadGate.Loader() {
            @Override public boolean load() { ensureLoaded(app); return localReady; }
        }, new HistoryLoadGate.Listener() {
            @Override public void complete(final boolean ready) {
                if (listener != null) postMain(new Runnable() {
                    @Override public void run() { listener.onReady(ready); }
                });
            }
        });
    }

    public static void ensureInitializedAsync() { ensureInitializedAsync(getAppContext()); }

    public static void ensureInitializedAsync(Context context) {
        final Context app = rememberApplication(context);
        if (app == null || INIT_COMPLETE.get() || !INIT_STARTED.compareAndSet(false, true)) return;
        loadLocalHistoryAsync(app, new LocalHistoryListener() {
            @Override public void onReady(boolean ready) {
                if (!ready) { INIT_STARTED.set(false); return; }
                Thread t = new Thread(new Runnable() {
                    @Override public void run() {
                        try {
                            // Local rows are already visible. Room repair and network enrichment
                            // must never hold their readiness gate or a UI getter's monitor.
                            if (!ensureSeeded(app, false)) return;
                            registerDownloadCompletionListener();
                            startBackgroundCoverSync(app);
                            queueVerifiedNativeSync(false);
                            INIT_COMPLETE.set(true);
                        } catch (Throwable tr) { Log.e(TAG, "History initialization will retry", tr); }
                        finally { INIT_STARTED.set(false); }
                    }
                }, "mb-history-init");
                t.setDaemon(true);
                try { t.start(); } catch (RuntimeException e) { INIT_STARTED.set(false); }
            }
        });
    }

    public static void registerDownloadCompletionListener() {
        if (!LISTENER_REGISTERED.compareAndSet(false, true)) return;
        try {
            Application app = com.blankj.utilcode.util.Utils.a();
            if (app == null) { LISTENER_REGISTERED.set(false); return; }
            // lj.a is an abstract adapter, not a Proxy interface; completion is m0.e(bean, name).
            com.transsnet.downloader.manager.p.a.a(app).e(new lj.a() {
                @Override public void e(com.transsion.baselib.db.download.DownloadBean bean, String name) {
                    onDownloadFinished(bean);
                }
            });
        } catch (Throwable t) {
            LISTENER_REGISTERED.set(false);
            Log.e(TAG, "Could not register native download completion listener", t);
        }
    }

    private static void onDownloadFinished(final com.transsion.baselib.db.download.DownloadBean completed) {
        if (completed == null) return;
        try {
            if (isHistoryBean(completed)) {
                int rank = extractRankFromBean(completed);
                if (rank > 0) {
                    // Native persistence runs after the callback; keep the screenshot order in its own write.
                    long ts = computedBaseTimestampMs - rank * 60000L;
                    completed.setUpdateTimeStamp(Long.valueOf(ts));
                    completed.setCreateAt(ts);
                }
            }
            ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();
            if (esMap != null && completed.getResourceId() != null) esMap.put(completed.getResourceId(), completed);
            clearEsHelperSeriesMap();
            postDownloadRefreshEvent();
        } catch (Throwable t) { Log.e(TAG, "History completion refresh failed", t); }
    }

    public static Context getAppContext() {
        Context known = applicationContext;
        if (known != null) return known;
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

    public static List<HistoryEntry> getEntries(Context context) {
        if (context == null) context = getAppContext();
        ensureLoaded(context);
        return new ArrayList<HistoryEntry>(ENTRIES);
    }

    public static HistoryEntry getEntryByRank(int rank) {
        if (!localReady) { ensureInitializedAsync(); return null; }
        return ENTRY_BY_RANK.get(Integer.valueOf(rank));
    }

    public static MatchRecord getMatchRecord(int rank) {
        if (!localReady) { ensureInitializedAsync(); return null; }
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
            if (m != null && m.userConfirmed && !m.markedRemoved && clean.equals(CloudFrontPlayInfoClient.stripRankSuffix(m.subjectId))) {
                out.add(Integer.valueOf(r));
            }
        }
        return out;
    }

    /** Blocking local I/O for workers only; UI readers use the published snapshot or the callback API. */
    public static void ensureLoaded(Context context) {
        if (localReady) return;
        if (context == null) context = getAppContext();
        if (context == null) return;
        synchronized (LOAD_LOCK) {
            if (localReady) return;
            try {
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                try (InputStream in = context.getAssets().open("download_history.json")) {
                    byte[] buf = new byte[16384]; int n;
                    while ((n = in.read(buf)) > 0) bos.write(buf, 0, n);
                }
                String jsonStr = new String(bos.toByteArray(), StandardCharsets.UTF_8);
                JSONArray arr = new JSONArray(jsonStr);

                Map<String, Integer> titleCounts = new HashMap<String, Integer>();
                List<HistoryEntry> parsed = new ArrayList<HistoryEntry>(arr.length());
                Map<Integer, HistoryEntry> byRank = new HashMap<Integer, HistoryEntry>();
                Set<String> duplicates = new HashSet<String>();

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
                    byRank.put(Integer.valueOf(rank), entry);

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
                        duplicates.add(normKey);
                    }
                }

                if (parsed.isEmpty()) return;
                Map<Integer, MatchRecord> matches = loadSavedMatches(context, parsed);
                // Publish once, only after the asset AND existing manual choices are available.
                ENTRY_BY_RANK.putAll(byRank);
                MATCH_BY_RANK.putAll(matches);
                DUPLICATE_CLEAN_TITLES.addAll(duplicates);
                ENTRIES = Collections.unmodifiableList(parsed);
                localReady = true;
                postDownloadRefreshEvent();
                Log.i(TAG, "Loaded " + ENTRIES.size() + " local history entries and saved choices");
            } catch (Throwable t) {
                Log.e(TAG, "Failed to load local history; the next request can retry", t);
            }
        }
    }

    private static Map<Integer, MatchRecord> loadSavedMatches(Context context, List<HistoryEntry> entries) {
        Map<Integer, MatchRecord> matches = new HashMap<Integer, MatchRecord>();
        SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        for (int i = 0; i < entries.size(); i++) {
            int rank = entries.get(i).rank;
            String raw = sp.getString("match_" + rank, null);
            if (raw != null) {
                MatchRecord rec = MatchRecord.fromJson(raw);
                if (rec != null) {
                    matches.put(Integer.valueOf(rank), rec);
                    FileNameHelper.primeHistoryMetadata(rec.subjectId, entries.get(i).cleanTitle, rec.releaseDate);
                }
            }
        }
        return matches;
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
        if (match != null && match.userConfirmed && match.subjectId != null && !match.subjectId.isEmpty()
                && !match.markedRemoved && !match.subjectId.startsWith("ported_")) {
            String cleanSid = match.subjectId.trim();
            int hash = cleanSid.indexOf('#');
            if (hash > 0) cleanSid = cleanSid.substring(0, hash);
            return cleanSid;
        }
        return "ported_" + entry.rank;
    }

    private static boolean isHistoryBean(com.transsion.baselib.db.download.DownloadBean bean) {
        return bean != null && ((bean.getResourceId() != null && bean.getResourceId().startsWith("ported_res_"))
                || (bean.getTaskId() != null && bean.getTaskId().startsWith("ported_res_"))
                || (bean.getUrl() != null && bean.getUrl().contains("&histRank=")));
    }

    public static int extractRankFromBean(Object beanObj) {
        if (beanObj == null) return -1;
        try {
            com.transsion.baselib.db.download.DownloadBean bean =
                    (com.transsion.baselib.db.download.DownloadBean) beanObj;
            String resId = bean.getResourceId();
            if ((resId == null || !resId.startsWith("ported_res_")) && bean.getTaskId() != null
                    && bean.getTaskId().startsWith("ported_res_")) resId = bean.getTaskId();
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
                    if (mr != null && mr.userConfirmed && !mr.markedRemoved && cleanSid.equals(mr.subjectId)) {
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

        if (match != null && match.matchedSubjectType == 1 && !match.markedRemoved) {
            out.add(new int[]{0, 0});
            return out;
        }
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
                            + "WHERE NOT " + HistoryResources.ownedPredicate() + " "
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

    /** Idempotent v3 repair of the app's OWN database. The diagnostic backup is never imported. */
    public static boolean ensureSeeded(Context context, boolean forceReseed) {
        recordActivityContext(context);
        if (context == null) context = getAppContext();
        if (context == null) return false;
        ensureLoaded(context);
        if (ENTRIES.isEmpty()) return false;
        // Do not hold the class/ensureLoaded monitor during the multi-row repair: the UI reads matches through it.
        synchronized (SEED_LOCK) {
            if (!forceReseed && SEEDED_MEM.get()) return true;
            try {
                SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
                if (!forceReseed && sp.getBoolean(KEY_SEEDED, false)) {
                    SEEDED_MEM.set(true);
                    postDownloadRefreshEvent(); // persisted rows need an immediate native-list refresh too
                    queueVerifiedNativeSync(false);
                    return true;
                }
                synchronized (DB_LOCK) {
                    a4.d writableDb = com.transsion.baselib.db.AppDatabase.p.b(context).z().getWritableDatabase();
                    CacheChanges changes = new CacheChanges();
                    long baseTs = computePortedBaseTimestampMs(writableDb);
                    String rootDir = currentHistoryRoot(context);
                    writableDb.A(); // beginTransaction()
                    try {
                        Set<String> subjects = new HashSet<String>();
                        for (HistoryEntry entry : ENTRIES) {
                            MatchRecord match = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
                            writeEntryRowsToDb(writableDb, changes, rootDir, entry, match, baseTs);
                            if (match != null && !match.markedRemoved && !match.subjectId.startsWith("ported_")) {
                                subjects.add(match.subjectId);
                            }
                        }
                        for (String sid : subjects) mergeDuplicatesForSubjectId(writableDb, changes, sid);
                        writableDb.I(); // setTransactionSuccessful()
                    } finally {
                        writableDb.L(); // endTransaction() -- never end a transaction owned by Room/another caller
                    }
                    changes.publish(); // Do not publish uncommitted rows into the native resource lookup.
                }
                sp.edit().putBoolean(KEY_SEEDED, true).apply();
                SEEDED_MEM.set(true);
                queueVerifiedNativeSync(forceReseed);
                postDownloadRefreshEvent();
                return true;
            } catch (Throwable t) {
                Log.e(TAG, "History repair failed; migration will retry", t);
                return false;
            }
        }
    }

    private static String currentHistoryRoot(Context context) {
        String root = DownloadPathInputView.getCurrentOutputDir(context);
        if (root == null || root.isEmpty()) root = lj.b.a.e();
        return root;
    }

    private static boolean isFileOnDisk(String path) {
        if (path == null || path.isEmpty()) return false;
        try { return new File(path).isFile() && new File(path).length() > 0L; }
        catch (Exception e) { return false; }
    }

    private static final class CacheChanges {
        final Map<String, String> removed = new HashMap<String, String>();
        final Map<String, com.transsion.baselib.db.download.DownloadBean> added =
                new LinkedHashMap<String, com.transsion.baselib.db.download.DownloadBean>();
        final Map<String, Long> watchProgress = new HashMap<String, Long>();
        void remove(ContentValues row) {
            String id = value(row, "resourceId");
            com.transsion.baselib.db.download.DownloadBean pending = added.get(id);
            if (pending != null && value(row, "url").equals(pending.getUrl())) added.remove(id);
            removed.put(value(row, "resourceId"), value(row, "url"));
            removed.put(value(row, "url"), value(row, "url"));
        }
        void put(com.transsion.baselib.db.download.DownloadBean bean) {
            String id = bean.getResourceId();
            if (id != null && !id.isEmpty()) added.put(id, bean);
        }
        void publish() {
            ConcurrentHashMap<Object, Object> cache = getEsHelperMainMap();
            if (cache == null) return;
            for (Map.Entry<String, String> removedItem : removed.entrySet()) {
                Object old = cache.get(removedItem.getKey());
                if (old instanceof com.transsion.baselib.db.download.DownloadBean
                        && removedItem.getValue().equals(((com.transsion.baselib.db.download.DownloadBean) old).getUrl())) {
                    cache.remove(removedItem.getKey(), old);
                }
            }
            for (Map.Entry<String, com.transsion.baselib.db.download.DownloadBean> item : added.entrySet()) {
                Object current = cache.get(item.getKey());
                if (current instanceof com.transsion.baselib.db.download.DownloadBean) {
                    com.transsion.baselib.db.download.DownloadBean live = (com.transsion.baselib.db.download.DownloadBean) current;
                    if ((live.getStatus() >= 1 && live.getStatus() <= 4)
                            || (live.getStatus() != 5 && live.getProgress() > 0)) continue;
                }
                cache.put(item.getKey(), item.getValue());
            }
            for (Object value : cache.values()) {
                if (value instanceof com.transsion.baselib.db.download.DownloadBean) {
                    com.transsion.baselib.db.download.DownloadBean bean = (com.transsion.baselib.db.download.DownloadBean) value;
                    Long progress = watchProgress.get(bean.getUrl());
                    if (progress != null) bean.setReadProgress(progress.longValue());
                }
            }
            clearEsHelperSeriesMap();
        }
    }

    private static String value(ContentValues row, String key) {
        String s = row.getAsString(key);
        return s == null ? "" : s;
    }

    private static long number(ContentValues row, String key) {
        Long n = row.getAsLong(key);
        return n == null ? 0L : n.longValue();
    }

    private static boolean owned(ContentValues row) {
        return value(row, "resourceId").startsWith("ported_res_")
                || value(row, "taskId").startsWith("ported_res_")
                || value(row, "url").contains("&histRank=");
    }

    private static boolean protectedDownload(ContentValues row) {
        long status = number(row, "status");
        return HistoryResources.protectsFileOrTask((int) status, number(row, "progress"), isFileOnDisk(value(row, "path")));
    }

    private static List<ContentValues> readRows(a4.d db, String predicate) {
        List<ContentValues> rows = new ArrayList<ContentValues>();
        android.database.Cursor c = db.i0("SELECT * FROM download_table WHERE " + predicate);
        try {
            while (c != null && c.moveToNext()) {
                ContentValues row = new ContentValues();
                for (int i = 0; i < c.getColumnCount(); i++) {
                    String name = c.getColumnName(i);
                    switch (c.getType(i)) {
                        case android.database.Cursor.FIELD_TYPE_NULL: row.putNull(name); break;
                        case android.database.Cursor.FIELD_TYPE_INTEGER: row.put(name, Long.valueOf(c.getLong(i))); break;
                        case android.database.Cursor.FIELD_TYPE_FLOAT: row.put(name, Double.valueOf(c.getDouble(i))); break;
                        case android.database.Cursor.FIELD_TYPE_BLOB: row.put(name, c.getBlob(i)); break;
                        default: row.put(name, c.getString(i));
                    }
                }
                rows.add(row);
            }
        } finally { if (c != null) c.close(); }
        return rows;
    }

    /** Decode stored values into a template for the native cache; no rewriting of native database rows. */
    private static com.transsion.baselib.db.download.DownloadBean storedBean(
            ContentValues row, com.transsion.baselib.db.download.DownloadBean template) {
        for (Method m : template.getClass().getMethods()) {
            if (!m.getName().startsWith("set") || m.getParameterTypes().length != 1) continue;
            String field = m.getName().substring(3);
            if (field.isEmpty()) continue;
            String key = Character.toLowerCase(field.charAt(0)) + field.substring(1);
            if ("epse".equals(key)) key = "episode";
            if ("read".equals(key)) key = "isRead";
            if ("transferFailed".equals(key)) key = "isTransferFailed";
            if ("closedTransferFailed".equals(key)) key = "isClosedTransferFailed";
            if (!row.containsKey(key)) continue;
            Class<?> type = m.getParameterTypes()[0];
            Object v = row.get(key);
            try {
                if (v == null) { if (!type.isPrimitive()) m.invoke(template, new Object[]{null}); }
                else if (type == String.class) m.invoke(template, String.valueOf(v));
                else if (type == int.class || type == Integer.class) m.invoke(template, row.getAsInteger(key));
                else if (type == long.class || type == Long.class) m.invoke(template, row.getAsLong(key));
                else if (type == boolean.class || type == Boolean.class) m.invoke(template, Boolean.valueOf(number(row, key) != 0));
                else if (type == double.class || type == Double.class) m.invoke(template, row.getAsDouble(key));
            } catch (Exception ignored) { /* Optional native-only metadata is not a reason to discard the row. */ }
        }
        return template;
    }

    private static void writeEntryRowsToDb(a4.d db, CacheChanges changes, String rootDir,
            HistoryEntry entry, MatchRecord match, long baseTimestampMs) {
        if (entry == null) return;
        if (catalogBlocksDownloads(match)) {
            // The catalog says this subject owns only a trailer. Writing per-episode rows here
            // would recreate the "0 B / completed" shells that made the series look downloaded.
            // Existing rows (including the ones the user already had) are left untouched so the
            // Fix Match repair can re-key them in place once the right subject is linked.
            return;
        }
        // Exact rank ownership includes taskId after the resource ID has been made canonical.
        List<ContentValues> oldRows = readRows(db, HistoryResources.rankPredicate(entry.rank));
        List<ContentValues> protectedRows = new ArrayList<ContentValues>();
        for (ContentValues row : oldRows) {
            if (protectedDownload(row)) {
                protectedRows.add(row);
            } else {
                db.J("DELETE FROM download_table WHERE url = ?", new Object[]{value(row, "url")});
                changes.remove(row);
            }
        }
        List<int[]> pairs = resolveEpisodesForEntry(entry, match);
        for (int i = 0; i < pairs.size(); i++) {
            int se = pairs.get(i)[0], ep = pairs.get(i)[1];
            com.transsion.baselib.db.download.DownloadBean bean = buildDownloadBeanForEpisode(
                    rootDir, entry, match, i + 1, pairs.size(), se, ep, baseTimestampMs);
            String resourceId = bean.getResourceId();
            List<ContentValues> existing = readRows(db, "resourceId = " + HistoryResources.quote(resourceId));
            ContentValues keeper = null;
            for (ContentValues row : existing) {
                if (!HistoryResources.sameDownloadSelection(value(row, "subjectId"), (int) number(row, "se"),
                        (int) number(row, "ep"), (int) number(row, "resolution"), bean.getSubjectId(),
                        bean.getSe(), bean.getEp(), bean.getResolution())) continue;
                if (protectedDownload(row) || number(row, "status") == 5) {
                    if (keeper == null || (isFileOnDisk(value(row, "path")) && !isFileOnDisk(value(keeper, "path")))) keeper = row;
                }
            }
            if (keeper != null && !isFileOnDisk(value(keeper, "path")) && number(keeper, "status") == 5) {
                for (ContentValues local : protectedRows) {
                    if (value(local, "url").equals(value(keeper, "url"))
                            || !isFileOnDisk(value(local, "path")) || number(local, "status") != 5
                            || number(local, "se") != se || number(local, "ep") != ep
                            || number(local, "resolution") != bean.getResolution()
                            || !value(local, "subjectId").equals(bean.getSubjectId())) continue;
                    db.J("UPDATE download_table SET path=?, size=?, sizeFormat=?, progress=?, rootPath=?, rootPathType=? WHERE url=?",
                            new Object[]{value(local, "path"), local.get("size"), local.get("sizeFormat"), local.get("progress"),
                                    local.get("rootPath"), local.get("rootPathType"), value(keeper, "url")});
                    for (String k : new String[]{"path", "sizeFormat", "rootPath"}) keeper.put(k, value(local, k));
                    for (String k : new String[]{"size", "progress", "rootPathType"}) keeper.put(k, Long.valueOf(number(local, k)));
                    db.J("DELETE FROM download_table WHERE url=?", new Object[]{value(local, "url")});
                    changes.remove(local); // Metadata only. No physical file is deleted or moved.
                    break;
                }
            }
            if (keeper != null) {
                changes.put(storedBean(keeper, bean));
                continue; // Includes native rows at this quality, even when their file has been removed.
            }
            boolean activeLegacy = false;
            for (ContentValues row : protectedRows) {
                if (number(row, "se") != se || number(row, "ep") != ep
                        || !value(row, "subjectId").equals(bean.getSubjectId())) continue;
                if (number(row, "status") != 5) {
                    activeLegacy = true; // Do not change resource IDs/ranges under a running/paused download.
                    break;
                }
                if (number(row, "resolution") == bean.getResolution()) {
                    // Re-key our own completed row, retaining the actual file, bytes and watch position.
                    ContentValues preserved = new ContentValues(row);
                    preserved.put("resourceId", bean.getResourceId());
                    preserved.put("postId", bean.getPostId());
                    preserved.put("name", bean.getName());
                    preserved.put("subjectName", bean.getSubjectName());
                    changes.remove(row);
                    bean = storedBean(preserved, bean);
                    break;
                }
            }
            if (activeLegacy) continue;
            // Any status-0 catalog shells with this ID are replaced, not native downloads at other qualities.
            for (ContentValues row : existing) {
                if (!protectedDownload(row) && number(row, "status") == 0) {
                    db.J("DELETE FROM download_table WHERE url = ?", new Object[]{value(row, "url")});
                    changes.remove(row);
                }
            }
            if (db.j0("download_table", 5, toContentValues(bean)) < 0) {
                throw new IllegalStateException("Could not insert repaired history rank " + entry.rank);
            }
            changes.put(bean);
        }
    }

    private static void mergeDuplicatesForSubjectId(a4.d db, CacheChanges changes, String sid) {
        if (sid == null || sid.isEmpty() || sid.startsWith("ported_")) return;
        Map<String, ContentValues> winners = new LinkedHashMap<String, ContentValues>();
        for (ContentValues row : readRows(db, "subjectId = " + HistoryResources.quote(sid))) {
            String key = HistoryResources.duplicateKey(value(row, "resourceId"),
                    (int) number(row, "se"), (int) number(row, "ep"), (int) number(row, "resolution"));
            ContentValues winner = winners.get(key);
            if (winner == null) { winners.put(key, row); continue; }
            // Never delete real files, active tasks, or native rows. Only redundant history metadata.
            if ((!owned(row) || protectedDownload(row)) && owned(winner) && !protectedDownload(winner)) {
                ContentValues tmp = winner; winner = row; row = tmp;
                winners.put(key, winner);
            }
            if (!owned(row) || protectedDownload(row)) continue;
            long watched = number(row, "readProgress");
            long duration = number(row, "duration"), winnerDuration = number(winner, "duration");
            if (duration > 0 && winnerDuration > 0) watched = (long) (Math.min(1.0d, (double) watched / duration) * winnerDuration);
            long progress = Math.max(watched, number(winner, "readProgress"));
            winner.put("readProgress", Long.valueOf(progress));
            changes.watchProgress.put(value(winner, "url"), Long.valueOf(progress));
            db.J("UPDATE download_table SET readProgress = ? WHERE url = ?",
                    new Object[]{Long.valueOf(progress), value(winner, "url")});
            db.J("DELETE FROM download_table WHERE url = ?", new Object[]{value(row, "url")});
            changes.remove(row);
        }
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
        boolean isSeries = match != null && match.matchedSubjectType > 0
                ? match.matchedSubjectType == 2
                : (se > 0 || ep > 0 || entry.isSeriesType());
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

        HistoryResources.Resource nativeResource = match != null && match.userConfirmed && !match.markedRemoved
                ? match.nativeResources.get(HistoryResources.key(se, ep)) : null;
        if (nativeResource != null && (!beanSubjectId.equals(nativeResource.subjectId) || !nativeResource.isUsable())) {
            nativeResource = null;
        }
        boolean unresolvedSelection = nativeResource == null && match != null && match.userConfirmed
                && !match.markedRemoved && isSeries && !match.selectedEpisodesSpec.isEmpty();
        if (unresolvedSelection) epSize = 0; // The screenshot total divided by episode count is not a real file size.
        if (nativeResource != null) epSize = nativeResource.size;
        int res = nativeResource != null ? nativeResource.resolution
                : (isSeries ? entry.resolution : movieQuality(entry, match));
        int dlRes = res > 0 ? res : 720;
        String url = DashServer.buildUrl(beanSubjectId, se, ep, dlRes, epSize, "")
                + "&histRank=" + entry.rank + "&histEp=" + epIdx;
        String historyTaskId = "ported_res_" + entry.rank + "_" + epIdx;
        String resourceId = nativeResource != null ? nativeResource.resourceId : historyTaskId;
        String postId = nativeResource != null ? nativeResource.postId : "ported_post_" + entry.rank + "_" + epIdx;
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
        if (nativeResource != null) {
            String nativeName = FileNameHelper.formatVideoFileName(isSeries, se, ep,
                    isSeries ? se * 100 + ep : 0, res, beanSubjectId, displayTitle,
                    nativeResource.title, releaseDate, resourceId) + ".mp4";
            File existing = new File(rootDir, nativeName);
            // Series filenames omit quality: only reuse an unindexed file when the catalog size agrees.
            if (existing.isFile() && existing.length() > 0
                    && (!isSeries || existing.length() == nativeResource.size)) path = existing.getAbsolutePath();
        }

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
                        unresolvedSelection ? "Resolving…" : formatBytes(epSize), // per-file size, never an episode average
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
                        historyTaskId,              // taskId (ownership survives canonical resource IDs)
                        0L,                         // sessionTime
                        1,                          // reportStatus
                        0L,                         // downloadHeaderSize
                        rootDir,                    // rootPath
                        1,                          // rootPathType (native direct-to-selected-directory)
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
        if (nativeResource != null) {
            bean.setName(nativeResource.title.isEmpty() ? displayTitle : nativeResource.title);
            bean.setSourceUrl(nativeResource.sourceUrl);
            bean.setUploadBy(nativeResource.uploadBy);
            bean.setResourcePosition(nativeResource.position);
            bean.setMultiresolution(nativeResource.multiresolution);
            bean.setTotalEpisode(nativeResource.totalEpisode);
            bean.setReportStatus(5);
            if (nativeResource.duration > 0) {
                bean.setDuration(Long.valueOf(nativeResource.duration));
                // Historical watch progress is a percentage, not 100-second media duration.
                bean.setReadProgress(Math.round((double) entry.readProgress / Math.max(1L, entry.duration)
                        * nativeResource.duration));
            }
            if (!nativeResource.releaseDate.isEmpty()) bean.setReleaseDate(nativeResource.releaseDate);
            FileNameHelper.recordMetadata(beanSubjectId, displayTitle, bean.getReleaseDate(),
                    nativeResource.resourceId, se, ep, nativeResource.title);
        }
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

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void clearEsHelperSeriesMap() {
        try {
            Object helper = com.transsnet.downloader.manager.DownloadEsHelper.m.a();
            // q(resourceId) reads a; K(subjectId,se,ep) reads e; x(subjectId,ep) reads d.
            // e is NOT subjectId -> List<DownloadBean>. The old reflective V() call built wrong keys.
            Map<String, Map> indexes = new HashMap<String, Map>();
            for (String fieldName : new String[]{"c", "d", "e"}) {
                Field f = helper.getClass().getDeclaredField(fieldName);
                f.setAccessible(true);
                Map m = (Map) f.get(helper);
                m.clear();
                indexes.put(fieldName, m);
            }
            ConcurrentHashMap<Object, Object> cache = getEsHelperMainMap();
            if (cache == null) return;
            Set<String> seen = new HashSet<String>();
            for (Object value : cache.values()) {
                if (!(value instanceof com.transsion.baselib.db.download.DownloadBean)) continue;
                com.transsion.baselib.db.download.DownloadBean bean =
                        (com.transsion.baselib.db.download.DownloadBean) value;
                String id = bean.getResourceId(), sid = bean.getSubjectId();
                if (id == null || sid == null || sid.isEmpty() || !seen.add(id)
                        || bean.getStatus() == 10 || bean.getStatus() == 0) continue;
                putBestCached(indexes.get("e"), HistoryResources.episodeCacheKey(sid, bean.getSe(), bean.getEp()), bean);
                putBestCached(indexes.get("d"), sid + bean.getEp(), bean);
            }
        } catch (Exception e) {
            Log.e(TAG, "Cannot rebuild native download indexes", e);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void putBestCached(Map index, String key,
            com.transsion.baselib.db.download.DownloadBean bean) {
        if (index == null) return;
        com.transsion.baselib.db.download.DownloadBean old =
                (com.transsion.baselib.db.download.DownloadBean) index.get(key);
        if (old == null || bean.getResolution() > old.getResolution()
                || (bean.getResolution() == old.getResolution() && isFileOnDisk(bean.getPath())
                    && !isFileOnDisk(old.getPath()))) index.put(key, bean);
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

        boolean isUnmatched = rank > 0 && !verifiedCatalogMatch(match);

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
        if (bean == null || !isHistoryBean(bean)) return; // Native downloads keep their original re-download path.
        registerDownloadCompletionListener();
        try {
            int rank = extractRankFromBean(bean);
            HistoryEntry entry = rank > 0 ? getEntryByRank(rank) : null;
            MatchRecord match = rank > 0 ? getMatchRecord(rank) : null;
            if (rank > 0 && catalogBlocksDownloads(match)) {
                // Re-downloading a row that points at a trailer-only subject can only produce
                // another 0-byte failure. The ring shows the reason; the Fix Match action re-links.
                return;
            }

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
                } else {
                    String movieStem = FileNameHelper.formatVideoFileName(
                            false, 0, 0, 0, res, cleanSid,
                            bean.getSubjectName(), bean.getName(), bean.getReleaseDate(), bean.getResourceId());
                    SynopsisManager.onMovieDownloadFileNameResolved(getAppContext(), cleanSid, movieStem);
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
            bean.setRootPath(currentHistoryRoot(getAppContext()));
            bean.setRootPathType(1);
            bean.setPath("");
            bean.setProgress(0L);
            bean.setStatus(0);
            long now = System.currentTimeMillis();
            bean.setUpdateTimeStamp(Long.valueOf(now));

            Context ctx = getAppContext();
            if (ctx != null) {
                synchronized (DB_LOCK) {
                    a4.d writableDb = com.transsion.baselib.db.AppDatabase.p.b(ctx).z().getWritableDatabase();
                    writableDb.A(); // beginTransaction()
                    try {
                        if (oldUrl != null && !oldUrl.isEmpty() && !oldUrl.equals(newUrl)) {
                            writableDb.J("DELETE FROM download_table WHERE url = ?", new Object[]{oldUrl});
                        }
                        if (writableDb.j0("download_table", 5, toContentValues(bean)) < 0) {
                            throw new IllegalStateException("Could not prepare history re-download");
                        }
                        writableDb.I(); // setTransactionSuccessful()
                    } finally { writableDb.L(); }
                    ConcurrentHashMap<Object, Object> esMap = getEsHelperMainMap();
                    if (esMap != null && bean.getResourceId() != null) esMap.put(bean.getResourceId(), bean);
                    clearEsHelperSeriesMap();
                }
            }
        } catch (Throwable t) {
            Log.e(TAG, "prepareBeanForRedownload error", t);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onUpdateDownloadedList(Object fragment, Object adapterObj, List<?> newList) {
        if (adapterObj == null || newList == null) return;
        ensureInitializedAsync();
        boolean isDownloadingList = fragment != null
                && fragment.getClass().getName().endsWith("DownloadingListFragment");
        if (!isDownloadingList) {
            lastDownloadedFragment = new WeakReference<Object>(fragment);
            lastDownloadedAdapter = new WeakReference<Object>(adapterObj);
        }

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
            if (isDownloadingList) {
                adapter.n1((java.util.Collection) newList);
                return;
            }
            List currentData = adapter.getData();

            androidx.recyclerview.widget.RecyclerView rv = findRecyclerViewInFragment(fragment);
            int savedPos = -1;
            int savedOffset = 0;
            androidx.recyclerview.widget.LinearLayoutManager lm = null;

            if (rv != null && rv.getScrollState() == androidx.recyclerview.widget.RecyclerView.SCROLL_STATE_IDLE
                    && rv.getLayoutManager() instanceof androidx.recyclerview.widget.LinearLayoutManager) {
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
                    final androidx.recyclerview.widget.RecyclerView anchorView = rv;
                    rv.post(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                if (anchorView.getScrollState() == androidx.recyclerview.widget.RecyclerView.SCROLL_STATE_IDLE)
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
        if (!isHistoryBean(bean) && bean.getStatus() != 10 && !bean.isSeriesCollection()) return;
        if (isFileOnDisk(bean.getPath()) || (bean.getStatus() >= 1 && bean.getStatus() <= 4)) return;
        String expectedSid = getBeanSubjectIdForRank(entry, match);
        bean.setSubjectId(expectedSid);
        if (match.matchedTitle != null && !match.matchedTitle.isEmpty() && !match.markedRemoved) {
            bean.setSubjectName(match.matchedTitle);
            if (!bean.isSeries()) bean.setName(match.matchedTitle);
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
                if (child != null && isHistoryBean(child)) {
                    child.setSubjectId(expectedSid);
                    if (match.matchedTitle != null && !match.matchedTitle.isEmpty() && !match.markedRemoved) {
                        child.setSubjectName(match.matchedTitle);
                        if (!child.isSeries()) child.setName(match.matchedTitle);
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
                    info.catalogBacked = true;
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
        return HistoryMatcherCatalog.search(query, subjectType, fallbackQuery,
                new HistoryMatcherRequests.Operation(), false).candidates;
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

    static List<CandidateSubject> recentSearchCandidates(String query, int type) {
        List<CandidateSubject> out = new ArrayList<CandidateSubject>();
        if (query == null || query.trim().isEmpty()) return out;
        String lower = query.trim().toLowerCase(Locale.ROOT);
        List<String> snapshot;
        synchronized (LIVE_SEARCH_RESPONSES) { snapshot = new ArrayList<String>(LIVE_SEARCH_RESPONSES); }
        Set<String> seen = new HashSet<String>();
        for (String raw : snapshot) {
            List<CandidateSubject> parsed = new ArrayList<CandidateSubject>();
            parseSearchResponseInto(raw, parsed, new HashSet<String>());
            for (CandidateSubject candidate : parsed) {
                if (candidate.title.toLowerCase(Locale.ROOT).contains(lower)
                        && (type <= 0 || candidate.subjectTypeKnown && candidate.subjectType == type)
                        && seen.add(candidate.subjectId)) out.add(candidate);
            }
        }
        return out;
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
                    c.subjectTypeKnown = extractJsonIntField(slice, "subjectType", 0) > 0;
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
        } else {
            for (CandidateSubject existing : out) if (c.subjectId.equals(existing.subjectId)) {
                if (!existing.subjectTypeKnown && c.subjectTypeKnown) {
                    existing.subjectType = c.subjectType;
                    existing.subjectTypeKnown = true;
                }
                if (existing.releaseDate.isEmpty()) existing.releaseDate = c.releaseDate;
                break;
            }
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
        c.subjectTypeKnown = subj.optInt("subjectType", 0) > 0 || subj.has("series");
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
        c.setQualities(HistoryCatalogQualities.parse(subj.toString(), c.subjectId));
        c.catalogCapability = CatalogSubjectCapability.parseHasResource(subj.toString());
        return c;
    }

    /**
     * Enriches a CandidateSubject with full stills gallery, trailer URL, and downloadable
     * resolution sizes from /subject-api/get and /subject-api/resource.
     */
    public static void enrichCandidateDetails(CandidateSubject candidate) {
        HistoryMatcherCatalog.enrich(candidate, true);
    }

    public static void enrichCandidateDetails(CandidateSubject candidate, boolean refresh) {
        HistoryMatcherCatalog.enrich(candidate, refresh);
    }

    public static boolean isUniqueExactMatch(HistoryEntry entry, MatchRecord match) {
        return entry != null && match != null && !match.markedRemoved && match.exactMatchComplete
                && match.exactMatchSafe && match.exactMatchCount == 1 && !match.exactMatchSubjectId.isEmpty()
                && HistoryMatchPolicy.normalize(entry.cleanTitle).equals(match.exactMatchQuery)
                && (!match.userConfirmed || match.subjectId.equals(match.exactMatchSubjectId));
    }

    public static boolean needsManualReview(HistoryEntry entry, MatchRecord match) {
        return (match == null || !match.userConfirmed) && !isUniqueExactMatch(entry, match);
    }

    public interface ExactScanListener {
        void onProgress(int checked, int total, int unique, int verified, int incomplete, boolean finished, boolean cancelled);
    }

    public static final class ExactScanJob {
        private final AtomicBoolean cancelled = new AtomicBoolean(false);
        public void cancel() { cancelled.set(true); }
        public boolean isCancelled() { return cancelled.get(); }
    }

    private static final class ExactSearch {
        final List<CandidateSubject> candidates = new ArrayList<CandidateSubject>();
        boolean complete;
    }

    private static ExactSearch searchForExactAssessment(HistoryEntry entry, ExactScanJob job) {
        ExactSearch result = new ExactSearch();
        Set<String> seen = new HashSet<String>();
        // V2 groups can be truncated (showMore/moreTabId). V1 supplies a fully paged subject list.
        for (int api = 0; api < 2 && !job.isCancelled(); api++) {
            Set<String> responses = new HashSet<String>();
            for (int page = 1; page <= 20 && !job.isCancelled(); page++) {
                String raw = CloudFrontPlayInfoClient.fetchHistorySearchPage(entry.cleanTitle,
                        entry.getSubjectType(), page, 50, api == 0);
                if (raw == null || raw.isEmpty() || !responses.add(raw)) break;
                parseSearchResponseInto(raw, result.candidates, seen);
                int state = HistoryMatchPolicy.pageState(raw);
                if (state == 1) { result.complete = true; return result; }
                if (state < 0) break;
            }
        }
        return result;
    }

    private static void saveExactAssessment(Context context, HistoryEntry entry, ExactSearch search) {
        HistoryMatchPolicy.Assessment a = HistoryMatchPolicy.assess(entry.cleanTitle, entry.getSubjectType(),
                entry.hintYear, search.candidates, search.complete);
        synchronized (MATCH_LOCK) {
            MatchRecord old = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
            MatchRecord rec = old == null ? new MatchRecord() : old.copy();
            rec.exactMatchCount = a.exactCount;
            rec.exactMatchComplete = a.complete;
            rec.exactMatchSafe = a.safe;
            rec.exactMatchSubjectId = a.unique == null ? "" : a.unique.subjectId;
            rec.exactMatchQuery = HistoryMatchPolicy.normalize(entry.cleanTitle);
            rec.exactCheckedAt = System.currentTimeMillis();
            saveMatchRecord(context, entry.rank, rec);
        }
    }

    /** User-triggered only. Never silently confirms a fuzzy, paginated, failed, or ambiguous result. */
    public static ExactScanJob startExactScan(Context context, final boolean verify, final ExactScanListener listener) {
        if (!EXACT_SCAN_RUNNING.compareAndSet(false, true)) return null;
        final Context app = context == null ? getAppContext() : context.getApplicationContext();
        final ExactScanJob job = new ExactScanJob();
        final List<HistoryEntry> entries = getEntries(app);
        Thread worker = new Thread(new Runnable() {
            @Override public void run() {
                int checked = 0, unique = 0, verified = 0, incomplete = 0;
                try {
                    int consecutiveFailures = 0;
                    for (HistoryEntry entry : entries) {
                        if (job.isCancelled()) break;
                        MatchRecord before = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
                        if (before != null && (before.markedRemoved || (verify && before.userConfirmed))) {
                            checked++;
                            if (isUniqueExactMatch(entry, before)) unique++;
                            notifyExactScan(listener, checked, entries.size(), unique, verified, incomplete, false, false);
                            continue;
                        }
                        ExactSearch search = searchForExactAssessment(entry, job);
                        if (job.isCancelled()) break;
                        saveExactAssessment(app, entry, search);
                        checked++;
                        if (!search.complete) incomplete++;
                        consecutiveFailures = search.candidates.isEmpty() && !search.complete ? consecutiveFailures + 1 : 0;
                        synchronized (MATCH_LOCK) {
                            MatchRecord current = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
                            if (isUniqueExactMatch(entry, current)) {
                                unique++;
                                if (verify && !current.userConfirmed && !current.markedRemoved) {
                                    HistoryMatchPolicy.Assessment a = HistoryMatchPolicy.assess(entry.cleanTitle,
                                            entry.getSubjectType(), entry.hintYear, search.candidates, search.complete);
                                    if (a.safe && a.unique != null) {
                                        // A title match does not invent which seasons the user owned.
                                        String spec = current.subjectId.equals(a.unique.subjectId) ? current.selectedEpisodesSpec : "";
                                        applyMatchToEntry(app, entry.rank, a.unique, search.candidates.size(), true, spec);
                                        MatchRecord confirmed = MATCH_BY_RANK.get(Integer.valueOf(entry.rank)).copy();
                                        confirmed.autoVerified = true;
                                        saveMatchRecord(app, entry.rank, confirmed);
                                        verified++;
                                    }
                                }
                            }
                        }
                        notifyExactScan(listener, checked, entries.size(), unique, verified, incomplete, false, false);
                        // Avoid hammering a disconnected service for all 485 titles. Results already checked remain saved.
                        if (consecutiveFailures >= 3) break;
                    }
                } catch (Exception e) {
                    Log.e(TAG, "Exact-title scan stopped", e);
                    incomplete++;
                } finally {
                    EXACT_SCAN_RUNNING.set(false);
                    notifyExactScan(listener, checked, entries.size(), unique, verified, incomplete, true, job.isCancelled());
                    if (verify) postDownloadRefreshEvent();
                }
            }
        }, "mb-history-exact-scan");
        worker.setDaemon(true);
        worker.start();
        return job;
    }

    private static void notifyExactScan(final ExactScanListener listener, final int checked, final int total,
            final int unique, final int verified, final int incomplete, final boolean finished, final boolean cancelled) {
        if (listener == null) return;
        postMain(new Runnable() {
            @Override public void run() {
                listener.onProgress(checked, total, unique, verified, incomplete, finished, cancelled);
            }
        });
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

    /**
     * Among the exact-title, same-type candidates for an entry, prefer one whose catalog
     * response says it owns files. A trailer-only twin ("Trailer-Big Little Lies") has the same
     * title, year and poster, so title scoring alone links history to a subject that can never
     * be downloaded. Order is preserved and nothing is returned when no exact match exists.
     */
    public static List<CandidateSubject> preferResourceBearingExact(
            HistoryEntry entry, List<CandidateSubject> candidates) {
        List<CandidateSubject> out = new ArrayList<CandidateSubject>();
        if (entry == null || candidates == null || candidates.isEmpty()) return out;
        String target = normalizeTitleForCompare(entry.cleanTitle);
        String alt = normalizeTitleForCompare(entry.altSearchTitle);
        int expectedType = entry.getSubjectType();
        boolean anyUsable = false;
        for (CandidateSubject c : candidates) {
            if (c == null || c.subjectId.isEmpty() || c.subjectId.startsWith("ported_")) continue;
            String title = normalizeTitleForCompare(c.title);
            boolean exact = (!target.isEmpty() && target.equals(title))
                    || (!alt.isEmpty() && alt.equals(title));
            if (!exact || c.subjectType != expectedType) continue;
            out.add(c);
            if (c.catalogCapability != CatalogSubjectCapability.NO_RESOURCES) anyUsable = true;
        }
        if (!anyUsable) return out;
        List<CandidateSubject> preferred = new ArrayList<CandidateSubject>();
        for (CandidateSubject c : out) {
            if (c.catalogCapability != CatalogSubjectCapability.NO_RESOURCES) preferred.add(c);
        }
        // Unknown-capability exact matches stay in play; only confirmed-empty twins are dropped,
        // and only when something else with the same exact title exists.
        return preferred.isEmpty() ? out : preferred;
    }

    /**
     * True when every exact-title, same-type match is positively empty (a trailer-only subject)
     * and at least one exists. Used to explain the failure instead of silently showing 0 B.
     */
    public static boolean exactMatchesAreAllEmpty(HistoryEntry entry, List<CandidateSubject> candidates) {
        if (entry == null || candidates == null || candidates.isEmpty()) return false;
        String target = normalizeTitleForCompare(entry.cleanTitle);
        String alt = normalizeTitleForCompare(entry.altSearchTitle);
        int expectedType = entry.getSubjectType();
        boolean sawEmpty = false;
        for (CandidateSubject c : candidates) {
            if (c == null || c.subjectId.isEmpty() || c.subjectId.startsWith("ported_")) continue;
            String title = normalizeTitleForCompare(c.title);
            boolean exact = (!target.isEmpty() && target.equals(title))
                    || (!alt.isEmpty() && alt.equals(title));
            if (!exact || c.subjectType != expectedType) continue;
            if (c.catalogCapability != CatalogSubjectCapability.NO_RESOURCES) return false;
            sawEmpty = true;
        }
        return sawEmpty;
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
            Context context, final int rank, CandidateSubject candidate, int candidateCount,
            boolean userConfirmed, String selectedEpisodesSpec) {
        applyMatchToEntry(context, rank, candidate, candidateCount, userConfirmed, selectedEpisodesSpec, 0);
    }

    public static void applyMatchToEntry(Context context, final int rank, CandidateSubject candidate,
            int candidateCount, boolean userConfirmed, String selectedEpisodesSpec, int selectedQuality) {
        if (context == null) context = getAppContext();
        HistoryEntry entry = getEntryByRank(rank);
        if (entry == null || candidate == null) return;
        synchronized (MATCH_LOCK) {
            MatchRecord previous = MATCH_BY_RANK.get(Integer.valueOf(rank));
            if (!userConfirmed && previous != null && (previous.userConfirmed || previous.markedRemoved)) return;
            MatchRecord rec = previous == null ? new MatchRecord() : previous.copy();
            String sid = CloudFrontPlayInfoClient.stripRankSuffix(candidate.subjectId);
            String spec = candidate.subjectType == 2 && selectedEpisodesSpec != null ? selectedEpisodesSpec : "";
            if (!sid.equals(rec.subjectId)) rec.selectedMovieResolution = 0;
            boolean qualityChanged = selectedQuality > 0 && selectedQuality != rec.selectedMovieResolution;
            if (!sid.equals(rec.subjectId) || !spec.equals(rec.selectedEpisodesSpec) || qualityChanged) {
                rec.nativeResources.clear();
                rec.nativeSyncComplete = false;
                rec.resourceVersion = 0;
            }
            if (selectedQuality > 0 && candidate.subjectType == 1 && entry.resolution <= 0) {
                rec.selectedMovieResolution = selectedQuality;
            }
            if (!sid.equals(rec.subjectId)) {
                // A different subject was chosen: stale capability/alternate evidence does not apply.
                rec.catalogCapability = CatalogSubjectCapability.UNKNOWN;
                rec.catalogAlternateAvailable = false;
                rec.catalogAlternateTitle = "";
            }
            if (candidate.catalogCapability != CatalogSubjectCapability.UNKNOWN) {
                rec.catalogCapability = candidate.catalogCapability;
            }
            rec.subjectId = sid;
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
            rec.autoVerified = false;
            rec.markedRemoved = false;
            rec.selectedEpisodesSpec = spec;
            if (!rec.nativeSyncComplete) rec.nativeSyncMessage = "Syncing catalog resource IDs and per-file sizes…";
            saveMatchRecord(context, rank, rec);
            if (!rec.releaseDate.isEmpty()) {
                FileNameHelper.recordMetadata(rec.subjectId, rec.matchedTitle, rec.releaseDate, null, 0, 0, null);
            }
            if (!updateRankInDbAndCache(context, entry, rec)) {
                rec.nativeSyncComplete = false;
                rec.nativeSyncMessage = "Could not save native download rows. Retry Sync.";
                saveMatchRecord(context, rank, rec);
            }
            if (userConfirmed) {
                postDownloadRefreshEvent();
                queueNativeSync(rank, false);
            } else refreshVisibleAdapterRowOnMainThread(rank, entry, rec);
        }
    }

    public static void markEntryAsRemoved(Context context, int rank) {
        if (context == null) context = getAppContext();
        HistoryEntry entry = getEntryByRank(rank);
        if (entry == null) return;
        synchronized (MATCH_LOCK) {
            MatchRecord old = MATCH_BY_RANK.get(Integer.valueOf(rank));
            MatchRecord rec = old == null ? new MatchRecord() : old.copy();
            rec.subjectId = "ported_" + rank;
            rec.matchedTitle = entry.cleanTitle;
            rec.userConfirmed = true;
            rec.markedRemoved = true;
            rec.nativeResources.clear();
            rec.nativeSyncComplete = false;
            rec.nativeSyncMessage = "Catalog entry marked removed.";
            saveMatchRecord(context, rank, rec);
            updateRankInDbAndCache(context, entry, rec);
            refreshVisibleAdapterRowOnMainThread(rank, entry, rec);
        }
    }

    private static boolean updateRankInDbAndCache(Context context, HistoryEntry entry, MatchRecord rec) {
        if (context == null || entry == null || rec == null) return false;
        recordActivityContext(context);
        try {
            synchronized (DB_LOCK) {
                a4.d writableDb = com.transsion.baselib.db.AppDatabase.p.b(context).z().getWritableDatabase();
                CacheChanges changes = new CacheChanges();
                long baseTs = computePortedBaseTimestampMs(writableDb);
                writableDb.A(); // beginTransaction()
                try {
                    writeEntryRowsToDb(writableDb, changes, currentHistoryRoot(context), entry, rec, baseTs);
                    mergeDuplicatesForSubjectId(writableDb, changes, getBeanSubjectIdForRank(entry, rec));
                    writableDb.I(); // setTransactionSuccessful()
                } finally {
                    writableDb.L(); // endTransaction()
                }
                changes.publish();
            }
            return true;
        } catch (Throwable t) {
            Log.e(TAG, "updateRankInDbAndCache failed for rank " + entry.rank, t);
            return false;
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
                    Object adapterObj = lastDownloadedAdapter.get();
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
                                        findRecyclerViewInFragment(lastDownloadedFragment.get());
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
                    if (!verifiedCatalogMatch(match) || needsEpisodeSelection(entry, match)) return;
                    final String blockedReason = catalogBlocksDownloads(match) ? downloadBlockReason(rank) : "";
                    if (!blockedReason.isEmpty()) {
                        postMain(new Runnable() {
                            @Override public void run() {
                                android.widget.Toast.makeText(ctx, blockedReason, android.widget.Toast.LENGTH_LONG).show();
                            }
                        });
                        return;
                    }
                    String selection = selectionIdentity(match);
                    if (!match.nativeSyncComplete && !syncNativeResources(rank, false)) {
                        postMain(new Runnable() {
                            @Override public void run() {
                                android.widget.Toast.makeText(ctx, "Could not resolve exact catalog files yet. Check connection and retry Sync.",
                                        android.widget.Toast.LENGTH_LONG).show();
                            }
                        });
                        return;
                    }
                    match = getMatchRecord(rank);
                    if (!selection.equals(selectionIdentity(match))) return;
                    String rootDir = currentHistoryRoot(ctx);
                    List<int[]> epPairs = resolveEpisodesForEntry(entry, match);
                    int epCount = epPairs.size();
                    Application app = com.blankj.utilcode.util.Utils.a();
                    for (int idx = 0; idx < epCount; idx++) {
                        int se = epPairs.get(idx)[0];
                        int ep = epPairs.get(idx)[1];
                        com.transsion.baselib.db.download.DownloadBean bean =
                                buildDownloadBeanForEpisode(
                                        rootDir, entry, match, idx + 1, epCount, se, ep, computedBaseTimestampMs);
                        ConcurrentHashMap<Object, Object> cache = getEsHelperMainMap();
                        Object known = cache == null ? null : cache.get(bean.getResourceId());
                        if (known instanceof com.transsion.baselib.db.download.DownloadBean) {
                            com.transsion.baselib.db.download.DownloadBean existing = (com.transsion.baselib.db.download.DownloadBean) known;
                            boolean sameSelection = HistoryResources.sameDownloadSelection(existing.getSubjectId(),
                                    existing.getSe(), existing.getEp(), existing.getResolution(), bean.getSubjectId(),
                                    bean.getSe(), bean.getEp(), bean.getResolution());
                            boolean active = (existing.getStatus() >= 1 && existing.getStatus() <= 4)
                                    || (existing.getStatus() != 5 && existing.getProgress() > 0);
                            if (active || (sameSelection && isFileOnDisk(existing.getPath()))) continue;
                            // Keep the freshly resolved bean: a cached row with this resourceId can be
                            // another quality/episode. Reusing it silently restores its old URL and size.
                        }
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

    public static int movieQuality(HistoryEntry entry, MatchRecord match) {
        return entry.resolution > 0 ? entry.resolution : (match == null ? 0 : match.selectedMovieResolution);
    }

    public static boolean needsEpisodeSelection(HistoryEntry entry, MatchRecord match) {
        return entry != null && match != null && match.matchedSubjectType == 2
                && !"TV Episode".equals(entry.type) && match.selectedEpisodesSpec.trim().isEmpty();
    }

    private static boolean verifiedCatalogMatch(MatchRecord match) {
        return match != null && match.userConfirmed && !match.markedRemoved
                && !match.subjectId.isEmpty() && !match.subjectId.startsWith("ported_");
    }

    /**
     * A verified link to a subject the catalog says owns no files must not reach the native
     * downloader: every episode would stay "0 B" and fail. Rows created before the emptiness was
     * known are left exactly as they are; this only refuses new work until the link is repaired.
     */
    static boolean catalogBlocksDownloads(MatchRecord match) {
        return verifiedCatalogMatch(match)
                && CatalogSubjectCapability.blocksDownloads(match.catalogCapability);
    }

    /** User-facing reason for a blocked rank, or "" when downloads are allowed. */
    public static String downloadBlockReason(int rank) {
        MatchRecord match = getMatchRecord(rank);
        if (!catalogBlocksDownloads(match)) return "";
        String title = match.matchedTitle == null || match.matchedTitle.isEmpty()
                ? "This title" : match.matchedTitle;
        String alt = match.catalogAlternateTitle == null ? "" : match.catalogAlternateTitle.trim();
        if (alt.isEmpty()) {
            return title + " is linked to a catalog entry that has a trailer but no downloadable "
                    + "files. Pick another exact title match below; nothing on disk was changed.";
        }
        return title + " is linked to a trailer-only catalog entry. \"" + alt
                + "\" is the exact-title entry that actually has the files. Use \"Fix Match\" "
                + "to switch; existing rows and files are preserved.";
    }

    /**
     * One-tap repair for a rank linked to a trailer-only twin: re-search the catalog, keep only
     * exact-title, same-type candidates that are not positively empty, and re-link to the best
     * one. The episode selection is preserved; resolved per-file resources are re-synced.
     * Returns true when the rank was re-linked to a different subject.
     */
    public static boolean repairEmptyCatalogMatch(final Context context, final int rank) {
        final Context ctx = context != null ? context : getAppContext();
        final HistoryEntry entry = getEntryByRank(rank);
        if (ctx == null || entry == null) return false;
        List<CandidateSubject> candidates = searchCatalog(entry.cleanTitle, 0, entry.altSearchTitle);
        List<CandidateSubject> usable = preferResourceBearingExact(entry, candidates);
        CandidateSubject best = pickBestCandidate(entry, usable);
        MatchRecord current = getMatchRecord(rank);
        if (best == null || best.subjectId.startsWith("ported_")) return false;
        String bestSid = CloudFrontPlayInfoClient.stripRankSuffix(best.subjectId);
        if (current != null && bestSid.equals(current.subjectId)
                && best.catalogCapability != CatalogSubjectCapability.NO_RESOURCES) return false;
        // Enriching fills per-quality sizes; it never invents them.
        try { enrichCandidateDetails(best, true); } catch (Throwable ignored) {}
        String spec = current != null && current.selectedEpisodesSpec != null ? current.selectedEpisodesSpec : "";
        applyMatchToEntry(ctx, rank, best, Math.max(1, candidates.size()), true, spec);
        return true;
    }

    /**
     * Finds another exact-title, same-type catalog subject that explicitly owns files. Returns
     * null rather than guessing when the search fails or every candidate is equally empty.
     * Bounded: one search, no retries, no downloads.
     */
    static CandidateSubject findResourceBearingExact(HistoryEntry entry, MatchRecord match) {
        if (entry == null) return null;
        try {
            List<CandidateSubject> candidates = searchCatalog(entry.cleanTitle, 0, entry.altSearchTitle);
            String currentSid = match == null ? "" : CloudFrontPlayInfoClient.stripRankSuffix(match.subjectId);
            for (CandidateSubject c : candidates) {
                if (c == null || c.subjectId.isEmpty() || c.subjectId.startsWith("ported_")) continue;
                if (c.catalogCapability != CatalogSubjectCapability.HAS_RESOURCES) continue;
                if (c.subjectType != entry.getSubjectType()) continue;
                String title = normalizeTitleForCompare(c.title);
                String target = normalizeTitleForCompare(entry.cleanTitle);
                String alt = normalizeTitleForCompare(entry.altSearchTitle);
                if (title.isEmpty() || (!title.equals(target) && (alt.isEmpty() || !title.equals(alt)))) continue;
                if (c.subjectId.equals(currentSid)) continue;
                return c;
            }
        } catch (Throwable ignored) {
            // A repair hint is optional; never let it break the sync result it annotates.
        }
        return null;
    }

    private static String selectionIdentity(MatchRecord match) {
        return match == null ? "" : match.subjectId + "|" + match.matchedSubjectType + "|"
                + match.selectedEpisodesSpec + "|" + match.selectedMovieResolution
                + "|" + match.userConfirmed + "|" + match.markedRemoved;
    }

    public static void queueVerifiedNativeSync(boolean force) {
        for (Map.Entry<Integer, MatchRecord> e : MATCH_BY_RANK.entrySet()) {
            if (verifiedCatalogMatch(e.getValue())) queueNativeSync(e.getKey().intValue(), force);
        }
    }

    private static void queueNativeSync(final int rank, final boolean force) {
        MatchRecord record = MATCH_BY_RANK.get(Integer.valueOf(rank));
        if (!verifiedCatalogMatch(record) || (!force && record.nativeSyncComplete
                && record.resourceVersion == HistoryResources.SCHEMA_VERSION)) return;
        if (!NATIVE_SYNC_QUEUED.add(Integer.valueOf(rank))) return;
        final String requestedSelection = selectionIdentity(record);
        NATIVE_SYNC.execute(new Runnable() {
            @Override public void run() {
                try { syncNativeResources(rank, force); }
                catch (Exception e) { Log.e(TAG, "Native history sync failed for rank " + rank, e); }
                finally {
                    NATIVE_SYNC_QUEUED.remove(Integer.valueOf(rank));
                    // A user changed the selection while a request was in flight: reconcile the new one.
                    if (!requestedSelection.equals(selectionIdentity(MATCH_BY_RANK.get(Integer.valueOf(rank))))) {
                        queueNativeSync(rank, false);
                    }
                }
            }
        });
    }

    /** Network work is bounded and always outside the DB transaction / UI thread. */
    private static boolean syncNativeResources(final int rank, boolean force) {
        final HistoryEntry entry = ENTRY_BY_RANK.get(Integer.valueOf(rank));
        final MatchRecord original = MATCH_BY_RANK.get(Integer.valueOf(rank));
        if (entry == null || !verifiedCatalogMatch(original)) return false;
        if (catalogBlocksDownloads(original)) {
            // The catalog already said this subject owns no files. Do not re-query it and do not
            // publish a sync message that implies a download is being prepared.
            synchronized (MATCH_LOCK) {
                MatchRecord current = MATCH_BY_RANK.get(Integer.valueOf(rank));
                if (current != null && selectionIdentity(original).equals(selectionIdentity(current))) {
                    MatchRecord blocked = current.copy();
                    blocked.nativeSyncComplete = false;
                    blocked.nativeSyncMessage = downloadBlockReason(rank);
                    saveMatchRecord(getAppContext(), rank, blocked);
                    notifyHistoryChanged();
                }
            }
            return false;
        }
        if (!force && original.nativeSyncComplete && original.resourceVersion == HistoryResources.SCHEMA_VERSION) return true;
        if (needsEpisodeSelection(entry, original) || (original.matchedSubjectType == 1 && movieQuality(entry, original) <= 0)) {
            synchronized (MATCH_LOCK) {
                MatchRecord current = MATCH_BY_RANK.get(Integer.valueOf(rank));
                if (current != null && selectionIdentity(original).equals(selectionIdentity(current))) {
                    MatchRecord pending = current.copy();
                    pending.nativeSyncMessage = original.matchedSubjectType == 2
                            ? "Title verified. Choose seasons/episodes to sync their highest qualities."
                            : "Title verified. Select its original quality to sync the native download.";
                    saveMatchRecord(getAppContext(), rank, pending);
                    notifyHistoryChanged();
                }
            }
            return false;
        }
        final String identity = selectionIdentity(original);
        List<int[]> episodes = resolveEpisodesForEntry(entry, original);
        HistoryResourceResolver.Result result = HistoryResourceResolver.resolve(original.subjectId,
                episodes, movieQuality(entry, original), original.matchedSubjectType == 2,
                new HistoryResourceResolver.Source() {
                    @Override public HistoryResources.Page fetch(String sid, int quality, String page, int start) {
                        if (original.matchedSubjectType == 1 && "1".equals(page)) {
                            HistoryResources.Page cached = HistoryMatcherCatalog.cachedMovieResources(sid, quality);
                            if (cached != null) return cached;
                        }
                        return HistoryResources.parse(CloudFrontPlayInfoClient.fetchHistoryResourcePage(
                                sid, quality, page, start, original.matchedSubjectType == 2), sid);
                    }
                    @Override public boolean cancelled() {
                        return !identity.equals(selectionIdentity(MATCH_BY_RANK.get(Integer.valueOf(rank))))
                                || Thread.currentThread().isInterrupted();
                    }
                });
        synchronized (MATCH_LOCK) {
            MatchRecord current = MATCH_BY_RANK.get(Integer.valueOf(rank));
            if (!identity.equals(selectionIdentity(current))) return false;
            MatchRecord next = current.copy();
            boolean resourcesChanged = current.resourceVersion != HistoryResources.SCHEMA_VERSION;
            for (Map.Entry<String, HistoryResources.Resource> item : result.resources.entrySet()) {
                HistoryResources.Resource old = next.nativeResources.get(item.getKey());
                if (old == null || item.getValue().resolution >= old.resolution || result.complete) {
                    resourcesChanged |= !HistoryResources.sameResource(old, item.getValue());
                    next.nativeResources.put(item.getKey(), item.getValue());
                }
            }
            next.resourceVersion = HistoryResources.SCHEMA_VERSION;
            // A transient failed refresh must not undo a previously completed, unchanged selection.
            next.nativeSyncComplete = result.complete || current.nativeSyncComplete;
            next.nativeSyncMessage = result.complete ? "Native download identities and sizes synced."
                    : (current.nativeSyncComplete ? "Using previously synced files. " : "") + result.message;
            if (result.catalogEmpty && result.resources.isEmpty()) {
                // The catalog answered successfully with no files: record the capability so the
                // row stops presenting itself as a pending download, and offer the exact-title
                // alternative when one exists. Nothing on disk is removed and no row is rewritten
                // to a fake size.
                next.catalogCapability = CatalogSubjectCapability.NO_RESOURCES;
                next.nativeSyncComplete = false;
                next.nativeSyncMessage = "This catalog entry has a trailer but no downloadable files.";
                // Naming the alternative requires a catalog search. Queue it after this transaction
                // so a slow catalog can never stall or fail the capability write.
                queueAlternateLookup(rank);
            }
            Context context = getAppContext();
            boolean writeRows = !next.nativeResources.isEmpty() && (resourcesChanged
                    || "Could not save native download rows. Retry Sync.".equals(current.nativeSyncMessage));
            boolean rowsChanged = writeRows && updateRankInDbAndCache(context, entry, next);
            if (writeRows && !rowsChanged) {
                next.nativeSyncComplete = false;
                next.nativeSyncMessage = "Could not save native download rows. Retry Sync.";
            }
            saveMatchRecord(context, rank, next);
            if (rowsChanged) postDownloadRefreshEvent();
            else notifyHistoryChanged();
            return next.nativeSyncComplete;
        }
    }

    /**
     * A normal browse of a series/movie page produced a successful, subject-scoped answer with no
     * files. Record it on every rank linked to that subject so the row explains itself instead of
     * silently showing 0 B, and offer the exact-title alternative when one exists. No file, row or
     * selection is modified here.
     */
    static void noteEmptyCatalogSubject(String subjectId) {
        if (subjectId == null || subjectId.isEmpty()) return;
        String cleanSid = CloudFrontPlayInfoClient.stripRankSuffix(subjectId);
        for (HistoryEntry entry : new ArrayList<HistoryEntry>(ENTRIES)) {
            MatchRecord snapshot = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
            if (!verifiedCatalogMatch(snapshot) || !cleanSid.equals(snapshot.subjectId)) continue;
            if (snapshot.catalogCapability == CatalogSubjectCapability.NO_RESOURCES) continue;
            synchronized (MATCH_LOCK) {
                MatchRecord current = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
                if (current == null || !cleanSid.equals(current.subjectId)
                        || current.catalogCapability == CatalogSubjectCapability.NO_RESOURCES) continue;
                MatchRecord next = current.copy();
                next.catalogCapability = CatalogSubjectCapability.NO_RESOURCES;
                next.nativeSyncComplete = false;
                next.nativeSyncMessage = "This catalog entry has a trailer but no downloadable files.";
                saveMatchRecord(getAppContext(), entry.rank, next);
                refreshVisibleAdapterRowOnMainThread(entry.rank, entry, next);
            }
            // Naming the alternative needs one bounded catalog search. That search must never run
            // on the OkHttp interceptor thread or the UI thread that reported the empty answer.
            queueAlternateLookup(entry.rank);
        }
    }

    /** One bounded, deduplicated catalog search that names the resource-bearing exact twin. */
    private static void queueAlternateLookup(final int rank) {
        if (!ALTERNATE_LOOKUP_QUEUED.add(Integer.valueOf(rank))) return;
        HISTORY_IO.execute(new Runnable() {
            @Override public void run() {
                try {
                    final MatchRecord cur = MATCH_BY_RANK.get(Integer.valueOf(rank));
                    final HistoryEntry row = ENTRY_BY_RANK.get(Integer.valueOf(rank));
                    if (cur == null || row == null || !verifiedCatalogMatch(cur)
                            || cur.catalogCapability != CatalogSubjectCapability.NO_RESOURCES) return;
                    if (cur.catalogAlternateAvailable) return;
                    final String sid = cur.subjectId;
                    CandidateSubject alternate = findResourceBearingExact(row, cur);
                    if (alternate == null) return;
                    synchronized (MATCH_LOCK) {
                        MatchRecord now = MATCH_BY_RANK.get(Integer.valueOf(rank));
                        if (now == null || !sid.equals(now.subjectId)
                                || now.catalogCapability != CatalogSubjectCapability.NO_RESOURCES) return;
                        MatchRecord withAlt = now.copy();
                        withAlt.catalogAlternateAvailable = true;
                        withAlt.catalogAlternateTitle = alternate.title;
                        withAlt.nativeSyncMessage = "This catalog entry has a trailer but no downloadable files. \""
                                + alternate.title + "\" has the files; use Fix Match.";
                        saveMatchRecord(getAppContext(), rank, withAlt);
                    }
                    notifyHistoryChanged();
                } catch (Throwable ignored) {
                    // A repair hint is optional; the Fix Match button still re-searches on demand.
                } finally {
                    ALTERNATE_LOOKUP_QUEUED.remove(Integer.valueOf(rank));
                }
            }
        });
    }

    /** Refresh canonical identities from ordinary search/detail resource responses BEFORE their UI binds. */
    public static void observeCatalogResources(String subjectId, String body) {
        if (subjectId == null || subjectId.isEmpty()) return;
        ensureLoaded(getAppContext());
        HistoryResources.Page page = HistoryResources.parse(body, subjectId);
        if (page.valid && page.catalogEmpty) {
            noteEmptyCatalogSubject(subjectId);
            return;
        }
        if (!page.valid || page.resources.isEmpty()) return;
        for (HistoryEntry entry : new ArrayList<HistoryEntry>(ENTRIES)) {
            MatchRecord snapshot = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
            if (!verifiedCatalogMatch(snapshot) || !subjectId.equals(snapshot.subjectId)
                    || needsEpisodeSelection(entry, snapshot)
                    || (snapshot.matchedSubjectType == 1 && movieQuality(entry, snapshot) <= 0)) continue;
            synchronized (MATCH_LOCK) {
                MatchRecord match = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
                if (!selectionIdentity(snapshot).equals(selectionIdentity(match))) continue;
                MatchRecord next = match.copy();
                boolean changed = false;
                List<int[]> pairs = resolveEpisodesForEntry(entry, match);
                for (int[] pair : pairs) {
                    HistoryResources.Resource r = HistoryResources.choose(page.resources, subjectId,
                            pair[0], pair[1], movieQuality(entry, match), match.matchedSubjectType == 2);
                    if (r == null) continue;
                    HistoryResources.Resource old = next.nativeResources.get(r.episodeKey());
                    if (old != null && old.resolution > r.resolution) continue;
                    if (match.matchedSubjectType == 2 && (old == null || r.resolution != old.resolution)
                            && (!page.qualitiesKnown || (!page.qualities.isEmpty()
                                && r.resolution < page.qualities.iterator().next().intValue()))) continue;
                    if (old == null || !old.resourceId.equals(r.resourceId) || old.size != r.size) {
                        next.nativeResources.put(r.episodeKey(), r);
                        changed = true;
                    }
                }
                if (changed) {
                    next.resourceVersion = HistoryResources.SCHEMA_VERSION;
                    if (match.matchedSubjectType == 1 && next.nativeResources.size() == pairs.size()) {
                        next.nativeSyncComplete = true;
                        next.nativeSyncMessage = "Native download identities and sizes synced.";
                    }
                    if (updateRankInDbAndCache(getAppContext(), entry, next)) {
                        saveMatchRecord(getAppContext(), entry.rank, next);
                        postDownloadRefreshEvent();
                    }
                }
            }
            queueNativeSync(entry.rank, false);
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
                    int failures = 0;
                    for (int i = 0; i < ENTRIES.size(); i++) {
                        if (HistoryMatcherCatalog.interactive()) break; // foreground matching has priority
                        HistoryEntry entry = ENTRIES.get(i);
                        MatchRecord existing = MATCH_BY_RANK.get(Integer.valueOf(entry.rank));
                        if (existing != null && (!existing.coverUrl.isEmpty() || existing.userConfirmed || existing.markedRemoved)) {
                            continue;
                        }
                        String cacheKey = entry.cleanTitle.toLowerCase(Locale.US);
                        List<CandidateSubject> candidates = queryCache.get(cacheKey);
                        if (candidates == null) {
                            HistoryMatcherRequests.Operation operation = new HistoryMatcherRequests.Operation();
                            backgroundSearch = operation;
                            if (HistoryMatcherCatalog.interactive()) operation.cancel();
                            HistoryMatcherCatalog.SearchResult result;
                            try {
                                result = HistoryMatcherCatalog.search(entry.cleanTitle, 0, entry.altSearchTitle, operation, false);
                            } finally { backgroundSearch = null; }
                            if (operation.isCancelled()) break;
                            candidates = result.candidates;
                            failures = result.validResponse ? 0 : failures + 1;
                            if (failures >= 3) break;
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
                            CandidateSubject best = pickBestCandidate(entry,
                                    preferResourceBearingExact(entry, candidates));
                            if (best != null) {
                                applyMatchToEntry(context, entry.rank, best, Math.max(sameNameCount, candidates.size()), false);
                                if (CatalogSubjectCapability.blocksDownloads(best.catalogCapability)) {
                                    // Title/year/type matched, but the catalog says this subject has
                                    // only a trailer. Look once for the exact-title twin that owns
                                    // the files instead of silently leaving every episode at 0 B.
                                    CandidateSubject usable = findResourceBearingExact(entry,
                                            MATCH_BY_RANK.get(Integer.valueOf(entry.rank)));
                                    if (usable != null) {
                                        applyMatchToEntry(context, entry.rank, usable,
                                                Math.max(sameNameCount, candidates.size()), false);
                                    }
                                }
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

    /** Status-only updates must not requery every download and every local file. */
    public static void notifyHistoryChanged() { LOCAL_REFRESH.request(); }

    public static void postDownloadRefreshEvent() {
        notifyHistoryChanged();
        NATIVE_REFRESH.request();
    }

    private static void dispatchNativeRefresh() {
        try {
            com.transsnet.flow.event.FlowEventBus bus =
                    com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
                            .getApplicationScopeViewModel(com.transsnet.flow.event.FlowEventBus.class);
            // Native observers are lifecycle-aware. M/P/j are completion-coalesced in native DEX,
            // so the two event types cannot fan out into parallel copies of the same list load.
            try { bus.postEvent(my.a.class.getName(), new my.a(), 0L); } catch (Throwable ignored) {}
            try {
                com.transsnet.flow.event.sync.event.DownloadRefreshEvent event =
                        new com.transsnet.flow.event.sync.event.DownloadRefreshEvent("", "", false, false, 12, null);
                bus.postEvent(event.getClass().getName(), event, 0L);
            } catch (Throwable ignored) {}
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
