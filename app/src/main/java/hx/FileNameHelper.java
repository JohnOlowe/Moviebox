package hx;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Custom download file naming helper for MovieBox:
 *
 * 1. Standalone movie (not a series):
 *    - Video:    "Brand_New_Day_2020_1080P.mp4" if year is known, else "Brand_New_Day_1080P.mp4"
 *    - Subtitle: "Brand_New_Day_2020_English.srt" if year is known, else "Brand_New_Day_English.srt"
 *
 * 2. Series episode:
 *    - Video with episode title:    "Outer_Banks - 1x9 - The Episode Title - 2020.MVB.IMDB.en.mp4"
 *    - Video without episode title: "Outer_Banks - 1x9 - 2020.MVB.IMDB.en.mp4"
 */
public final class FileNameHelper {
    public static final char VIDEO_SEP = '\u001f';
    public static final char SUBTITLE_SEP = '\u001e';
    public static final char TIME_SEP = '\u001d';

    private static final String PREFS_NAME = "mb_filename_meta";
    private static final Pattern YEAR_PATTERN = Pattern.compile("\\b(19\\d{2}|20\\d{2})\\b");
    private static final Pattern ILLEGAL_CHARS = Pattern.compile("[\\\\!/:#*?\"<>|&,]");
    private static final Pattern GENERIC_EP_TITLE = Pattern.compile(
            "(?i)^(s0*\\d+\\s*[_.-]?\\s*e0*\\d+|e0*\\d+|ep\\.?\\s*0*\\d+|episode\\s*0*\\d+|\\d+x0*\\d+|\\d+p|\\d+)$");

    private static final ConcurrentHashMap<String, String> YEAR_BY_SUBJECT_ID = new ConcurrentHashMap<String, String>();
    private static final ConcurrentHashMap<String, String> YEAR_BY_SUBJECT_SEASON = new ConcurrentHashMap<String, String>();
    private static final ConcurrentHashMap<String, String> YEAR_BY_SUBJECT_SE_EP = new ConcurrentHashMap<String, String>();
    private static final ConcurrentHashMap<String, String> YEAR_BY_RESOURCE_ID = new ConcurrentHashMap<String, String>();
    private static final ConcurrentHashMap<String, String> YEAR_BY_TITLE = new ConcurrentHashMap<String, String>();
    private static final ConcurrentHashMap<String, String> EP_TITLE_BY_SUBJECT_SE_EP = new ConcurrentHashMap<String, String>();
    private static final ConcurrentHashMap<String, String> EP_TITLE_BY_RESOURCE_ID = new ConcurrentHashMap<String, String>();

    private static volatile Context appContext;
    private static volatile boolean hookInstalled;

    static {
        install();
    }

    private FileNameHelper() {}

    public static synchronized void install() {
        try {
            Properties current = System.getProperties();
            if (current instanceof HookProperties) {
                hookInstalled = true;
                return;
            }
            HookProperties hooked = new HookProperties(current);
            System.setProperties(hooked);
            hookInstalled = true;
        } catch (Throwable ignored) {}
    }

    public static void init(Context context) {
        if (context != null) {
            Context app = context.getApplicationContext();
            appContext = (app != null) ? app : context;
            DownloadHistoryManager.ensureInitializedAsync(appContext);
        }
        install();
    }

    public static void clearCacheForTesting() {
        YEAR_BY_SUBJECT_ID.clear();
        YEAR_BY_SUBJECT_SEASON.clear();
        YEAR_BY_SUBJECT_SE_EP.clear();
        YEAR_BY_RESOURCE_ID.clear();
        YEAR_BY_TITLE.clear();
        EP_TITLE_BY_SUBJECT_SE_EP.clear();
        EP_TITLE_BY_RESOURCE_ID.clear();
    }

    /**
     * Extracts a 4-digit year (1900..2099) from a releaseDate string such as "2020-04-15" or "2020".
     */
    public static String extractYear(String releaseDate) {
        if (releaseDate == null) return null;
        String s = releaseDate.trim();
        if (s.isEmpty() || "null".equalsIgnoreCase(s)) return null;
        Matcher m = YEAR_PATTERN.matcher(s);
        if (m.find()) {
            return m.group(1);
        }
        return null;
    }

    /**
     * Normalizes a movie or series title for filename use (strips illegal chars and replaces spaces with '_').
     */
    public static String cleanSubjectToken(String raw) {
        if (raw == null) return "";
        String s = raw.trim();
        if (s.isEmpty() || "null".equalsIgnoreCase(s)) return "";
        s = ILLEGAL_CHARS.matcher(s).replaceAll("").trim();
        s = s.replace(' ', '_');
        return s;
    }

    private static String normalizeLookupKey(String raw) {
        String clean = cleanSubjectToken(raw);
        if (clean.isEmpty()) return "";
        return clean.toLowerCase(java.util.Locale.US).replace("_", "").replace("-", "");
    }

    /**
     * Cleans and validates an episode title. Returns null if the episode title is unknown or generic.
     */
    public static String cleanEpisodeTitle(String rawEpTitle, String rawSubjectName, int se, int ep, int resolution) {
        if (rawEpTitle == null) return null;
        String t = rawEpTitle.trim();
        if (t.isEmpty() || "null".equalsIgnoreCase(t)) return null;
        t = ILLEGAL_CHARS.matcher(t).replaceAll("").trim();
        t = t.replaceAll("\\s+", " ");
        if (t.isEmpty()) return null;

        if (GENERIC_EP_TITLE.matcher(t).matches()) {
            return null;
        }

        String normEp = t.toLowerCase(java.util.Locale.US).replace("_", "").replace("-", "").replace(" ", "");
        String normSubj = normalizeLookupKey(rawSubjectName);
        if (!normSubj.isEmpty()) {
            if (normEp.equals(normSubj)) {
                return null;
            }
            if (resolution > 0 && normEp.equals(normSubj + resolution + "p")) {
                return null;
            }
            if (normEp.equals(normSubj + "360p")
                    || normEp.equals(normSubj + "480p")
                    || normEp.equals(normSubj + "720p")
                    || normEp.equals(normSubj + "1080p")
                    || normEp.equals(normSubj + "2160p")) {
                return null;
            }
            if (ep > 0) {
                String s1 = String.format(java.util.Locale.US, "s%02de%02d", Math.max(1, se), ep);
                String s2 = String.format(java.util.Locale.US, "s%de%d", Math.max(1, se), ep);
                if (normEp.equals(normSubj + s1) || normEp.equals(normSubj + s2)) {
                    return null;
                }
            }
        }
        return t;
    }

    private static String normalizeSubjectId(String subjectId) {
        if (subjectId == null) return null;
        String s = subjectId.trim();
        int hash = s.indexOf('#');
        if (hash > 0) {
            s = s.substring(0, hash).trim();
        }
        return s;
    }

    /** Warm saved local history into memory, without rewriting hundreds of preferences at startup. */
    static void primeHistoryMetadata(String subjectId, String title, String releaseDate) {
        String sid = normalizeSubjectId(subjectId), year = extractYear(releaseDate);
        if (year == null) return;
        if (isValidStr(sid)) YEAR_BY_SUBJECT_ID.put(sid.trim(), year);
        String name = normalizeLookupKey(title);
        if (!name.isEmpty()) YEAR_BY_TITLE.put(name, year);
    }

    public static void recordMetadata(
            String subjectId,
            String subjectName,
            String releaseDateOrYear,
            String resourceId,
            int se,
            int ep,
            String episodeTitle) {
        subjectId = normalizeSubjectId(subjectId);
        String year = extractYear(releaseDateOrYear);
        if (year != null) {
            if (isValidStr(subjectId)) {
                YEAR_BY_SUBJECT_ID.put(subjectId.trim(), year);
                savePref("y_sid_" + subjectId.trim(), year);
                if (se > 0) {
                    YEAR_BY_SUBJECT_SEASON.put(subjectId.trim() + ":" + se, year);
                }
                if (se > 0 && ep > 0) {
                    YEAR_BY_SUBJECT_SE_EP.put(subjectId.trim() + ":" + se + ":" + ep, year);
                }
            }
            if (isValidStr(resourceId)) {
                YEAR_BY_RESOURCE_ID.put(resourceId.trim(), year);
            }
            String normTitle = normalizeLookupKey(subjectName);
            if (!normTitle.isEmpty()) {
                YEAR_BY_TITLE.put(normTitle, year);
                savePref("y_title_" + normTitle, year);
            }
        }

        if (ep > 0 && isValidStr(episodeTitle)) {
            String cleanEp = cleanEpisodeTitle(episodeTitle, subjectName, se, ep, 0);
            if (cleanEp != null) {
                if (isValidStr(subjectId)) {
                    int effSe = se > 0 ? se : 1;
                    EP_TITLE_BY_SUBJECT_SE_EP.put(subjectId.trim() + ":" + effSe + ":" + ep, cleanEp);
                    savePref("ep_" + subjectId.trim() + "_" + effSe + "_" + ep, cleanEp);
                }
                if (isValidStr(resourceId)) {
                    EP_TITLE_BY_RESOURCE_ID.put(resourceId.trim(), cleanEp);
                }
            }
        }
    }

    public static String resolveYear(
            String subjectId,
            String subjectName,
            String releaseDate,
            String resourceId,
            int se,
            int ep) {
        subjectId = normalizeSubjectId(subjectId);
        if (isValidStr(subjectId)) {
            String sid = subjectId.trim();
            if (se > 0 && ep > 0) {
                String epYear = YEAR_BY_SUBJECT_SE_EP.get(sid + ":" + se + ":" + ep);
                if (epYear != null) return epYear;
            }
            if (se > 0) {
                String seYear = YEAR_BY_SUBJECT_SEASON.get(sid + ":" + se);
                if (seYear != null) return seYear;
            }
        }

        String directYear = extractYear(releaseDate);
        if (directYear != null) {
            recordMetadata(subjectId, subjectName, directYear, resourceId, se, ep, null);
            return directYear;
        }

        if (isValidStr(resourceId)) {
            String rYear = YEAR_BY_RESOURCE_ID.get(resourceId.trim());
            if (rYear != null) return rYear;
        }

        if (isValidStr(subjectId)) {
            String sid = subjectId.trim();
            String sYear = YEAR_BY_SUBJECT_ID.get(sid);
            if (sYear != null) return sYear;
            String prefYear = loadPref("y_sid_" + sid);
            if (prefYear != null) {
                YEAR_BY_SUBJECT_ID.put(sid, prefYear);
                return prefYear;
            }
        } else {
            String normTitle = normalizeLookupKey(subjectName);
            if (!normTitle.isEmpty()) {
                String tYear = YEAR_BY_TITLE.get(normTitle);
                if (tYear != null) return tYear;
                String prefYear = loadPref("y_title_" + normTitle);
                if (prefYear != null) {
                    YEAR_BY_TITLE.put(normTitle, prefYear);
                    return prefYear;
                }
            }
        }

        return null;
    }

    public static String resolveEpisodeTitle(
            String subjectId,
            String subjectName,
            String rawBeanName,
            String resourceId,
            int se,
            int ep,
            int resolution) {
        subjectId = normalizeSubjectId(subjectId);
        String fromBean = cleanEpisodeTitle(rawBeanName, subjectName, se, ep, resolution);
        if (fromBean != null) {
            recordMetadata(subjectId, subjectName, null, resourceId, se, ep, fromBean);
            return fromBean;
        }
        if (isValidStr(resourceId)) {
            String cachedRes = EP_TITLE_BY_RESOURCE_ID.get(resourceId.trim());
            String clean = cleanEpisodeTitle(cachedRes, subjectName, se, ep, resolution);
            if (clean != null) return clean;
        }
        if (isValidStr(subjectId) && ep > 0) {
            int effSe = se > 0 ? se : 1;
            String key = subjectId.trim() + ":" + effSe + ":" + ep;
            String cached = EP_TITLE_BY_SUBJECT_SE_EP.get(key);
            String clean = cleanEpisodeTitle(cached, subjectName, effSe, ep, resolution);
            if (clean != null) return clean;
            String pref = loadPref("ep_" + subjectId.trim() + "_" + effSe + "_" + ep);
            clean = cleanEpisodeTitle(pref, subjectName, effSe, ep, resolution);
            if (clean != null) {
                EP_TITLE_BY_SUBJECT_SE_EP.put(key, clean);
                return clean;
            }
        }
        return null;
    }

    /**
     * Formats the video filename (without extension, as DownloadUtil.s appends .mp4).
     */
    public static String formatVideoFileName(
            boolean isSeries,
            int se,
            int ep,
            int epse,
            int resolution,
            String subjectId,
            String subjectName,
            String name,
            String releaseDate,
            String resourceId) {
        boolean seriesEpisode = isSeries || ep > 0 || epse > 0 || se > 0;
        if (seriesEpisode && (ep > 0 || epse > 0 || se > 0)) {
            int effSe = se;
            int effEp = ep;
            if (effSe <= 0 && epse >= 100) {
                effSe = epse / 100;
            }
            if (effSe <= 0) {
                effSe = 1;
            }
            if (effEp <= 0 && epse > 0) {
                effEp = (epse >= 100) ? (epse % 100) : epse;
            }

            String seriesTitle = cleanSubjectToken(subjectName);
            if (seriesTitle.isEmpty()) {
                seriesTitle = cleanSubjectToken(name);
            }

            String epTitle = resolveEpisodeTitle(subjectId, subjectName, name, resourceId, effSe, effEp, resolution);
            String year = resolveYear(subjectId, subjectName, releaseDate, resourceId, effSe, effEp);

            StringBuilder sb = new StringBuilder();
            sb.append(seriesTitle);
            sb.append(" - ");
            sb.append(effSe).append('x').append(effEp);
            if (epTitle != null && !epTitle.isEmpty()) {
                sb.append(" - ").append(epTitle);
            }
            if (year != null && !year.isEmpty()) {
                sb.append(" - ").append(year);
            }
            sb.append(".MVB.IMDB.en");
            return sb.toString();
        }

        // Standalone movie (or series header fallback when ep == 0 && epse == 0)
        String movieTitle = cleanSubjectToken(subjectName);
        if (movieTitle.isEmpty()) {
            movieTitle = cleanSubjectToken(name);
        }

        String year = (!isSeries) ? resolveYear(subjectId, subjectName, releaseDate, resourceId, 0, 0) : null;
        StringBuilder sb = new StringBuilder();
        sb.append(movieTitle);
        if (year != null && !year.isEmpty() && !movieTitle.endsWith("_" + year)) {
            if (sb.length() > 0) {
                sb.append('_');
            }
            sb.append(year);
        }
        if (resolution > 0 && !movieTitle.isEmpty()) {
            sb.append('_').append(resolution).append('P');
        }
        return sb.toString();
    }

    /**
     * Formats SubtitleDownloadTable.getSubjectFileName():
     * - For standalone movie (ep <= 0): appends "_<year>" if the movie's year is known,
     *   so "<subjectFileName>_<lanName>.srt" becomes "Brand_New_Day_2020_English.srt".
     * - If the year is not known (or ep > 0): returns "Brand_New_Day".
     */
    public static String formatSubtitleSubjectFileName(int ep, String subjectId, String subjectName) {
        String base = cleanSubjectToken(subjectName);
        if (ep <= 0 && !base.isEmpty()) {
            String year = resolveYear(subjectId, subjectName, null, null, 0, 0);
            if (year != null && !year.isEmpty() && !base.endsWith("_" + year)) {
                return base + "_" + year;
            }
        }
        return base;
    }

    /**
     * Handles the encoded query from DownloadBean.getFileName():
     * "<isSeries>\u001f<se>\u001f<ep>\u001f<epse>\u001f<resolution>\u001f<subjectId>\u001f<subjectName>\u001f<name>\u001f<releaseDate>\u001f<resourceId>"
     */
    public static String handleVideoFileNameQuery(String query) {
        String[] parts = splitPreservingAll(query, VIDEO_SEP);
        if (parts.length < 9) {
            return "";
        }
        boolean isSeries = "true".equalsIgnoreCase(parts[0]);
        int se = parseIntSafe(parts[1], 0);
        int ep = parseIntSafe(parts[2], 0);
        int epse = parseIntSafe(parts[3], 0);
        int resolution = parseIntSafe(parts[4], 0);
        String subjectId = unnull(parts[5]);
        String subjectName = unnull(parts[6]);
        String name = unnull(parts[7]);
        String releaseDate = unnull(parts[8]);
        String resourceId = parts.length > 9 ? unnull(parts[9]) : null;
        String stem = formatVideoFileName(
                isSeries, se, ep, epse, resolution, subjectId, subjectName, name, releaseDate, resourceId);
        if (!isSeries && se <= 0 && ep <= 0 && epse <= 0 && !stem.isEmpty()) {
            SynopsisManager.onMovieDownloadFileNameResolved(appContext, subjectId, stem);
        }
        return stem;
    }

    /**
     * Handles the encoded query from SubtitleDownloadTable.getSubjectFileName():
     * "<ep>\u001e<subjectId>\u001e<subjectName>"
     */
    public static String handleSubtitleSubjectFileNameQuery(String query) {
        String[] parts = splitPreservingAll(query, SUBTITLE_SEP);
        if (parts.length < 3) {
            return "";
        }
        int ep = parseIntSafe(parts[0], 0);
        String subjectId = unnull(parts[1]);
        String subjectName = unnull(parts[2]);
        return formatSubtitleSubjectFileName(ep, subjectId, subjectName);
    }

    /**
     * Formats remaining download time (in seconds) into a meaningful human-readable string:
     * - <= 1 second: "Almost done"
     * - 2..59 seconds: "10 seconds left"
     * - 1..59 minutes: "14 minutes left" or "3 minutes 30 seconds left"
     * - 1..23 hours: "10 hours left" or "2 hours 15 minutes left"
     * - >= 1 day: "1 day left" or "1 day 4 hours left"
     */
    public static String formatTimeLeft(long totalSeconds) {
        if (totalSeconds <= 1L) {
            return "Almost done";
        }
        if (totalSeconds < 60L) {
            return totalSeconds + " seconds left";
        }
        if (totalSeconds < 3600L) {
            long minutes = totalSeconds / 60L;
            long seconds = totalSeconds % 60L;
            String minPart = (minutes == 1L) ? "1 minute" : (minutes + " minutes");
            if (seconds == 0L) {
                return minPart + " left";
            }
            String secPart = (seconds == 1L) ? "1 second" : (seconds + " seconds");
            return minPart + " " + secPart + " left";
        }
        if (totalSeconds < 86400L) {
            long hours = totalSeconds / 3600L;
            long minutes = (totalSeconds % 3600L) / 60L;
            String hourPart = (hours == 1L) ? "1 hour" : (hours + " hours");
            if (minutes == 0L) {
                return hourPart + " left";
            }
            String minPart = (minutes == 1L) ? "1 minute" : (minutes + " minutes");
            return hourPart + " " + minPart + " left";
        }
        long days = totalSeconds / 86400L;
        long hours = (totalSeconds % 86400L) / 3600L;
        String dayPart = (days == 1L) ? "1 day" : (days + " days");
        if (hours == 0L) {
            return dayPart + " left";
        }
        String hourPart = (hours == 1L) ? "1 hour" : (hours + " hours");
        return dayPart + " " + hourPart + " left";
    }

    /**
     * Formats "<speedStr>/s <meaningful time left>" for the download item status line.
     */
    public static String formatSpeedAndTimeLeft(String speedStr, long remainingSeconds) {
        String s = (speedStr != null && !speedStr.isEmpty()) ? speedStr : "0KB";
        return s + "/s " + formatTimeLeft(remainingSeconds);
    }

    /**
     * Handles the encoded query from ly.g.C and DownloadingHolder.u:
     * "<speedStr>\u001d<remainingSeconds>"
     */
    public static String handleTimeLeftQuery(String query) {
        String[] parts = splitPreservingAll(query, TIME_SEP);
        if (parts.length < 2) {
            return "";
        }
        String speedStr = parts[0];
        long remainingSeconds = parseLongSafe(parts[1], 0L);
        return formatSpeedAndTimeLeft(speedStr, remainingSeconds);
    }

    /**
     * Inspects any MovieBox API JSON payload to cache release dates (years) and episode titles.
     */
    public static void inspectJson(String json, String hintSubjectId) {
        if (json == null || json.isEmpty()) return;
        try {
            JSONObject root = new JSONObject(json);
            inspectJsonNode(root, hintSubjectId);
            return;
        } catch (Throwable ignored) {
            // Fallback regex scanner for host-JVM tests where org.json.JSONObject is a stub
            inspectJsonRegexFallback(json, hintSubjectId);
        }
    }

    private static void inspectJsonNode(Object node, String inheritedSubjectId) {
        if (node instanceof JSONObject) {
            JSONObject obj = (JSONObject) node;
            String sid = obj.optString("subjectId", "");
            if (sid.isEmpty()) {
                sid = inheritedSubjectId != null ? inheritedSubjectId : "";
            }
            String title = obj.optString("title", "");
            String releaseDate = obj.optString("releaseDate", "");
            int season = obj.optInt("season", 0);
            int se = obj.optInt("se", 0);
            int ep = obj.optInt("ep", 0);
            int epse = obj.optInt("episode", 0);
            String resourceId = obj.optString("resourceId", "");

            if (se <= 0 && epse >= 100) {
                se = epse / 100;
            }
            if (ep <= 0 && epse > 0) {
                ep = (epse >= 100) ? (epse % 100) : epse;
            }

            if (!releaseDate.isEmpty()) {
                String year = extractYear(releaseDate);
                if (year != null) {
                    recordMetadata(sid, title, year, resourceId, season > 0 ? season : se, ep, null);
                    JSONArray dubs = obj.optJSONArray("dubs");
                    if (dubs != null) {
                        for (int i = 0; i < dubs.length(); i++) {
                            JSONObject dub = dubs.optJSONObject(i);
                            if (dub != null) {
                                String dubSid = dub.optString("subjectId", "");
                                if (!dubSid.isEmpty()) {
                                    recordMetadata(dubSid, title, year, null, season, 0, null);
                                }
                            }
                        }
                    }
                }
            }

            if (ep > 0 && (!resourceId.isEmpty() || obj.has("resourceLink") || obj.has("resolution"))) {
                // This is an episode resource item; its "title" field is the episode title.
                recordMetadata(sid, null, releaseDate, resourceId, se > 0 ? se : 1, ep, title);
            }

            JSONArray names = obj.names();
            if (names != null) {
                for (int i = 0; i < names.length(); i++) {
                    String k = names.optString(i, "");
                    Object child = obj.opt(k);
                    if (child instanceof JSONObject || child instanceof JSONArray) {
                        inspectJsonNode(child, sid);
                    }
                }
            }
        } else if (node instanceof JSONArray) {
            JSONArray arr = (JSONArray) node;
            for (int i = 0; i < arr.length(); i++) {
                Object el = arr.opt(i);
                if (el instanceof JSONObject || el instanceof JSONArray) {
                    inspectJsonNode(el, inheritedSubjectId);
                }
            }
        }
    }

    private static void inspectJsonRegexFallback(String json, String hintSubjectId) {
        String sid = hintSubjectId;
        Matcher sidM = Pattern.compile("\"subjectId\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
        if (sidM.find()) {
            sid = sidM.group(1);
        }
        Matcher relM = Pattern.compile("\"releaseDate\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
        String title = null;
        Matcher titleM = Pattern.compile("\"title\"\\s*:\\s*\"([^\"]+)\"").matcher(json);
        if (titleM.find()) {
            title = titleM.group(1);
        }
        if (relM.find()) {
            recordMetadata(sid, title, relM.group(1), null, 0, 0, null);
        }
    }

    private static boolean isValidStr(String s) {
        return s != null && !s.trim().isEmpty() && !"null".equalsIgnoreCase(s.trim());
    }

    private static String unnull(String s) {
        if (s == null || s.isEmpty() || "null".equalsIgnoreCase(s)) return null;
        return s;
    }

    private static int parseIntSafe(String s, int def) {
        if (s == null || s.isEmpty()) return def;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static long parseLongSafe(String s, long def) {
        if (s == null || s.isEmpty()) return def;
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static String[] splitPreservingAll(String str, char sep) {
        int count = 1;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == sep) count++;
        }
        String[] out = new String[count];
        int idx = 0;
        int start = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == sep) {
                out[idx++] = str.substring(start, i);
                start = i + 1;
            }
        }
        out[idx] = str.substring(start);
        return out;
    }

    public static String dispatch(String query) {
        if (query == null) {
            return CloudFrontPlayInfoClient.CLIENT_BUILD;
        }
        DashServer.ensureDownloadClientInstalled();
        try {
            String res = null;
            if (query.indexOf(VIDEO_SEP) >= 0) {
                res = handleVideoFileNameQuery(query);
            } else if (query.indexOf(SUBTITLE_SEP) >= 0) {
                res = handleSubtitleSubjectFileNameQuery(query);
            } else if (query.indexOf(TIME_SEP) >= 0) {
                res = handleTimeLeftQuery(query);
            }
            return res != null ? res : "";
        } catch (Throwable t) {
            return "";
        }
    }

    private static Context getContext() {
        Context ctx = appContext;
        if (ctx != null) return ctx;
        try {
            android.app.Application app = com.blankj.utilcode.util.Utils.a();
            if (app != null) {
                appContext = app;
                return app;
            }
        } catch (Throwable ignored) {}
        return null;
    }

    private static void savePref(String key, String value) {
        Context ctx = getContext();
        if (ctx == null || key == null || value == null) return;
        try {
            SharedPreferences sp = ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            if (!value.equals(sp.getString(key, null))) sp.edit().putString(key, value).apply();
        } catch (Throwable ignored) {}
    }

    private static String loadPref(String key) {
        Context ctx = getContext();
        if (ctx == null || key == null) return null;
        try {
            SharedPreferences sp = ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            return sp.getString(key, null);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static final class HookProperties extends Properties {
        HookProperties(Properties defaults) {
            super(defaults);
            if (defaults != null) {
                try {
                    putAll(defaults);
                } catch (Throwable ignored) {}
            }
        }

        @Override
        public String getProperty(String key) {
            if (key != null) {
                if (key.indexOf(VIDEO_SEP) >= 0) {
                    return handleVideoFileNameQuery(key);
                }
                if (key.indexOf(SUBTITLE_SEP) >= 0) {
                    return handleSubtitleSubjectFileNameQuery(key);
                }
                if (key.indexOf(TIME_SEP) >= 0) {
                    return handleTimeLeftQuery(key);
                }
            }
            return super.getProperty(key);
        }

        @Override
        public String getProperty(String key, String defaultValue) {
            if (key != null) {
                if (key.indexOf(VIDEO_SEP) >= 0) {
                    return handleVideoFileNameQuery(key);
                }
                if (key.indexOf(SUBTITLE_SEP) >= 0) {
                    return handleSubtitleSubjectFileNameQuery(key);
                }
                if (key.indexOf(TIME_SEP) >= 0) {
                    return handleTimeLeftQuery(key);
                }
            }
            return super.getProperty(key, defaultValue);
        }
    }
}
