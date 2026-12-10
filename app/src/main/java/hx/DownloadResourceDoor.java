package hx;

import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * Route F: the two calls the official app makes before it downloads anything.
 *
 * Recovered from the old APK (classes8.dex, still readable) and confirmed against the phone's
 * own HTTP log:
 *
 *   GET  /wefeed-mobile-bff/subject-api/resource/v2?subjectId=..&page=1&perPage=10&all=0
 *        &startPosition=1&endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
 *   POST /wefeed-mobile-bff/subject-api/start-download-resource
 *        {"items":[{"subjectId":"..","resourceId":"..","episode":N}]}
 *
 * The first answer is a DownloadListBean. Its items are com.transsion.moviedetailapi.DownloadItem,
 * whose Gson names are the ones that matter here:
 *
 *   resourceLink -> the download URL   (field `url` in the class)
 *   sourceUrl    -> the source URL
 *   resourceId   -> what the claim call needs
 *   linkType, size, resolution, requireMemberType, episode, se, ep, extCaptions
 *
 * Read from the bean class in classes2.dex: `toDownloadBean()` puts `getUrl()` - i.e.
 * `resourceLink` - into DownloadBean.url, and that is the URL the downloader then opens. The
 * bean also carries a `cover` whose `url` is a poster jpg; taking the first "url" in the body is
 * how an earlier build reported a .jpg as the film (field log 2026-12-10, four times). This
 * class never returns an image.
 *
 * nextDlType: the claim answers {"code":0,"message":"ok","data":{"nextDlType":0}} and the app
 * does not branch on it - StartDownloadHelper's collector emits the bean into a flow, sleeps
 * 3000 ms and notifies the download manager - so the claim is a courtesy notification, and the
 * list call is the part that carries the URL.
 */
final class DownloadResourceDoor {

    static final String PATH_V2 = "/wefeed-mobile-bff/subject-api/resource/v2";
    static final String PATH_START = "/wefeed-mobile-bff/subject-api/start-download-resource";

    /** Same shape as the official call, with its own numbers. */
    static String resourceQuery(String subjectId, int resolution, int se, int ep) {
        return "subjectId=" + subjectId
                + "&page=1&perPage=10&all=0&startPosition=1&endPosition=1&pagerMode=0"
                + "&resolution=" + resolution
                + "&se=" + se
                + "&epFrom=" + ep + "&epTo=" + ep
                + "&isVip=true";
    }

    /**
     * Exactly the three fields the app's StartlDownloadBean carries - no more, no less - in the
     * order it declares them. Built by hand rather than with a JSONObject so the bytes are the
     * same on every run.
     */
    static String claimBody(String subjectId, String resourceId, int episode) {
        if (subjectId == null || resourceId == null) return null;
        return "{\"items\":[{\"subjectId\":\"" + escape(subjectId)
                + "\",\"resourceId\":\"" + escape(resourceId)
                + "\",\"episode\":" + episode + "}]}";
    }

    private static String escape(String value) {
        StringBuilder out = new StringBuilder(value.length() + 8);
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '"' || c == '\\') out.append('\\').append(c);
            else if (c < 0x20) out.append(' ');
            else out.append(c);
        }
        return out.toString();
    }

    /**
     * The download URL of the first item. `resourceLink` first, because that is the field the
     * app's own toDownloadBean() copies into DownloadBean.url; `sourceUrl` next; any .mp4 link
     * after that. An image is never a film, so a cover never wins.
     */
    static String firstMediaUrl(String json) {
        if (json == null || json.isEmpty()) return null;
        String[] declared = {"resourceLink", "sourceUrl", "downloadUrl", "resourceUrl", "playUrl", "mp4Url"};
        for (String key : declared) {
            String value = firstStringAfter(json, key);
            if (value != null && value.startsWith("http") && !looksLikeImage(value)) return value;
        }
        String[] suffixes = {".mp4", ".m3u8", ".mpd"};
        for (String suffix : suffixes) {
            String value = firstLinkEndingIn(json, suffix);
            if (value != null) return value;
        }
        return null;
    }

    /** True for something a player cannot open as a film. */
    static boolean looksLikeImage(String url) {
        if (url == null) return false;
        String path = url.toLowerCase();
        int query = path.indexOf('?');
        if (query >= 0) path = path.substring(0, query);
        return path.endsWith(".jpg") || path.endsWith(".jpeg") || path.endsWith(".png")
                || path.endsWith(".webp") || path.endsWith(".gif") || path.endsWith(".avif")
                || path.endsWith(".heic") || path.endsWith(".bmp");
    }

    /** resourceId of the first resource row, which the claim call needs. */
    static String firstResourceId(String json) {
        if (json == null) return null;
        String v = firstStringAfter(json, "resourceId");
        return v != null && !v.isEmpty() ? v : null;
    }

    /**
     * What the row says about itself: the numbers that decide whether a URL is usable as-is.
     * Logged because "the list answered 200" says nothing on its own.
     */
    static String itemFacts(String json) {
        if (json == null) return "no body";
        StringBuilder facts = new StringBuilder();
        appendFact(facts, "linkType", firstNumberAfter(json, "linkType"));
        appendFact(facts, "size", firstNumberAfter(json, "size"));
        appendFact(facts, "resolution", firstNumberAfter(json, "resolution"));
        appendFact(facts, "episode", firstNumberAfter(json, "episode"));
        appendFact(facts, "memberType", firstNumberAfter(json, "requireMemberType"));
        appendFact(facts, "source", firstStringAfter(json, "source"));
        return facts.length() == 0 ? "no item fields" : facts.toString();
    }

    private static void appendFact(StringBuilder out, String name, String value) {
        if (value == null || value.isEmpty()) return;
        if (out.length() > 0) out.append(' ');
        out.append(name).append('=').append(value);
    }

    /** Reads `"key":123` or `"key":"123"`. Returns null when absent or null. */
    private static String firstNumberAfter(String json, String key) {
        int i = json.indexOf("\"" + key + "\"");
        if (i < 0) return null;
        int colon = json.indexOf(':', i);
        if (colon < 0) return null;
        int at = colon + 1;
        while (at < json.length() && Character.isWhitespace(json.charAt(at))) at++;
        if (at >= json.length() || json.charAt(at) == 'n') return null;   // absent or null
        boolean quoted = json.charAt(at) == '"';
        int start = quoted ? at + 1 : at;
        int end = start;
        while (end < json.length() && "0123456789-+.".indexOf(json.charAt(end)) >= 0) end++;
        if (end == start) return null;
        return json.substring(start, end);
    }

    /**
     * Reads `"key":"value"` without a JSON parser, so it also works on the trimmed bodies we get
     * to log. Returns null when the key is absent.
     */
    private static String firstStringAfter(String json, String key) {
        if (json == null) return null;
        int i = json.indexOf("\"" + key + "\"");
        if (i < 0) return null;
        int colon = json.indexOf(':', i);
        if (colon < 0) return null;
        int q = json.indexOf('"', colon);
        if (q < 0) return null;
        int end = json.indexOf('"', q + 1);
        if (end < 0) return null;
        return json.substring(q + 1, end);
    }

    /** Url characters, so a link is not cut short by an 'n' in the middle of a filename. */
    private static final String URL_CHARS =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-._~:/?#[]@!$&()*+,;=%";

    private static String firstLinkEndingIn(String json, String suffix) {
        int at = json.indexOf("http");
        while (at >= 0) {
            int end = at;
            while (end < json.length() && URL_CHARS.indexOf(json.charAt(end)) >= 0) end++;
            String candidate = json.substring(at, end);
            if (candidate.endsWith(suffix) && !looksLikeImage(candidate)) return candidate;
            at = json.indexOf("http", end);
        }
        return null;
    }

    /**
     * A notice clip, for readability in logs only. The gate serves short clips from the
     * `other/` folder; real downloads in the log come from
     * `bcdn.hakunaymatata.com/resource/h265/<md5>.mp4`. Nothing is decided on this.
     */
    static boolean looksLikeNotice(String url) {
        if (url == null) return false;
        String lower = url.toLowerCase();
        return lower.contains("/other/") || lower.contains("notice") || lower.contains("placeholder");
    }

    /** "host/…last-segment" - enough to recognise the answer without pasting a signed URL. */
    static String describe(String url) {
        if (url == null) return "none";
        try {
            HttpUrl parsed = HttpUrl.parse(url);
            if (parsed == null) return url.length() > 60 ? url.substring(0, 60) + "…" : url;
            String path = parsed.encodedPath();
            String tail = path.substring(path.lastIndexOf('/') + 1);
            return parsed.host() + "/" + tail;
        } catch (Throwable t) {
            return "unparseable";
        }
    }

    /** Enough of the body to read the field names off, without pasting a whole catalogue page. */
    static String bodyPreview(String body) {
        if (body == null || body.isEmpty()) return "no body";
        String flat = body.replace('\n', ' ').replace('\r', ' ').trim();
        return flat.length() <= 400 ? flat : flat.substring(0, 400) + "…";
    }

    /**
     * One row of the download list: one resolution of one episode.
     *
     * Field log 2026-12-10 09:25: the list for 8897005422016611368:0:0 holds five rows and the
     * first is `linkType=2 size=227102823 resolution=360`, with a link that answers
     * 206 video/mp4. That is the film, whole, and it is the thing the DASH path could not find.
     */
    static final class Row {
        final String resourceId;
        final String url;
        final int resolution;
        final long size;
        final int episode;
        final int linkType;
        final int se;
        final int ep;

        Row(String resourceId, String url, int resolution, long size, int episode, int linkType,
            int se, int ep) {
            this.resourceId = resourceId;
            this.url = url;
            this.resolution = resolution;
            this.size = size;
            this.episode = episode;
            this.linkType = linkType;
            this.se = se;
            this.ep = ep;
        }

        /** True when this row is the episode the caller asked for, or a movie when neither side is. */
        boolean at(int wantedSe, int wantedEp) {
            if (wantedSe <= 0 && wantedEp <= 0) return se <= 0 && ep <= 0;
            return se == wantedSe && ep == wantedEp;
        }

        String describe() {
            return (se > 0 || ep > 0 ? "s" + se + "e" + ep + " " : "")
                    + resolution + "p " + size + "B " + DownloadResourceDoor.describe(url);
        }

        /** Short form for the "here is everything the catalogue offered" line. */
        String brief() {
            return (se > 0 || ep > 0 ? "s" + se + "e" + ep + " " : "") + resolution + "p " + size + "B";
        }
    }

    /** Every usable row in a list answer, in the order the catalogue sent them. */
    static java.util.List<Row> rows(String json) {
        java.util.ArrayList<Row> out = new java.util.ArrayList<Row>();
        if (json == null || json.isEmpty()) return out;
        java.util.List<int[]> spans = objectSpans(json);
        int at = json.indexOf("\"resourceLink\"");
        while (at >= 0) {
            int[] span = innermostSpanAround(spans, at);
            String object = span != null ? json.substring(span[0], span[1] + 1) : json;
            String url = firstStringAfter(object, "resourceLink");
            if (url != null && url.startsWith("http") && !looksLikeImage(url)) {
                out.add(new Row(firstStringAfter(object, "resourceId"), url,
                        asInt(firstNumberAfter(object, "resolution")),
                        asLong(firstNumberAfter(object, "size")),
                        asInt(firstNumberAfter(object, "episode")),
                        asInt(firstNumberAfter(object, "linkType")),
                        asInt(firstNumberAfter(object, "se")),
                        asInt(firstNumberAfter(object, "ep"))));
            }
            at = json.indexOf("\"resourceLink\"", at + 14);
        }
        return out;
    }

    /**
     * The row to download for one episode and one height.
     *
     * Coordinate first: a series list is one row per episode, so choosing by height alone served
     * whichever episode happened to be first - field log 2026-12-10 09:49 asked for 1x12 and the
     * list's first row was episode 101. Then the height: exact, else the best below it, else the
     * nearest above. A height of 0 means the caller did not pick one, so take the best row up to
     * 1080p - the catalogue also lists 2160p, and that is not a thing to spend data on by accident.
     */
    static Row pick(java.util.List<Row> rows, int se, int ep, int height) {
        if (rows == null || rows.isEmpty()) return null;
        java.util.ArrayList<Row> matching = new java.util.ArrayList<Row>();
        for (Row row : rows) {
            if (row.at(se, ep)) matching.add(row);
        }
        java.util.List<Row> candidates;
        if (se <= 0 && ep <= 0) {
            // A movie is one file; rows that do not carry a coordinate still describe it.
            candidates = matching.isEmpty() ? rows : matching;
        } else {
            // For an episode, a row for a different episode is the wrong film's bytes. Refuse to
            // guess: no match means the caller falls back to its own path, and the log says so.
            if (matching.isEmpty()) return null;
            candidates = matching;
        }
        Row best = null;
        if (height > 0) {
            Row exact = null;
            Row below = null;
            Row above = null;
            for (Row row : candidates) {
                if (row.resolution == height && exact == null) exact = row;
                else if (row.resolution < height && (below == null || row.resolution > below.resolution)) below = row;
                else if (row.resolution > height && (above == null || row.resolution < above.resolution)) above = row;
            }
            best = exact != null ? exact : below != null ? below : above;
        } else {
            for (Row row : candidates) {
                if (row.resolution > 1080) continue;
                if (best == null || row.resolution > best.resolution) best = row;
            }
        }
        return best;
    }

    /** The list for one coordinate, from an answer we already have. */
    static Row resolveFrom(String json, int se, int ep, int height) {
        return pick(rows(json), se, ep, height);
    }

    /** Every row in one answer, for a log line that shows what the catalogue really offers. */
    static String rowsLog(String json) {
        java.util.List<Row> rows = rows(json);
        if (rows.isEmpty()) return "no rows";
        StringBuilder out = new StringBuilder();
        for (Row row : rows) {
            if (out.length() > 0) out.append(", ");
            out.append(row.brief());
        }
        return out.toString();
    }

    /**
     * Rows for one coordinate, cached: the downloader asks for one range at a time and every
     * request must not cost a fresh list call. Fifteen minutes is long enough for a whole
     * download and short enough that a signed link is refreshed before it matters.
     */
    private static final java.util.Map<String, CachedRows> CACHE =
            new java.util.concurrent.ConcurrentHashMap<String, CachedRows>();
    private static final long CACHE_TTL_MS = 15L * 60L * 1000L;

    private static final class CachedRows {
        final java.util.List<Row> rows;
        final long at;

        CachedRows(java.util.List<Row> rows, long at) {
            this.rows = rows;
            this.at = at;
        }
    }

    /** Forget everything: used by tests and after a failed download. */
    static void clearCache() {
        CACHE.clear();
    }

    static Row resolve(String subjectId, int se, int ep, int height) {
        return resolve(httpTransport(), subjectId, se, ep, height);
    }

    static Row resolve(Transport transport, String subjectId, int se, int ep, int height) {
        java.util.List<Row> rows = rowsFor(transport, subjectId, se, ep);
        return pick(rows, se, ep, height);
    }

    /**
     * The exact length of the file that will actually be served for this coordinate, or 0.
     * This is what the download sheet asks for, so it must answer with the size of the row the
     * downloader will be given - not with a manifest's length and not with a guess.
     */
    /**
     * The qualities the catalogue really has for one coordinate, as a set of heights.
     *
     * Returns null when the list says nothing about that coordinate - one page covers ten
     * episodes, so a missing episode is not evidence that it has no qualities.
     */
    static java.util.Set<Integer> qualitiesFor(java.util.List<Row> rows, int se, int ep) {
        if (rows == null || rows.isEmpty()) return null;
        java.util.HashSet<Integer> present = new java.util.HashSet<Integer>();
        int matches = 0;
        for (Row row : rows) {
            if (!row.at(se, ep)) continue;
            matches++;
            if (row.resolution > 0) present.add(row.resolution);
        }
        return matches == 0 ? null : present;
    }

    static java.util.Set<Integer> qualitiesFor(String json, int se, int ep) {
        return qualitiesFor(rows(json), se, ep);
    }

    /** Same question against the live list (cached; a miss costs one call). */
    static java.util.Set<Integer> availableQualities(String subjectId, int se, int ep) {
        return qualitiesFor(rowsFor(subjectId, se, ep), se, ep);
    }

    static long knownSize(String subjectId, int se, int ep, int height) {
        Row row = resolve(subjectId, se, ep, height);
        return row != null && row.size > 1 ? row.size : 0L;
    }

    /** Rows for one coordinate, cached; a miss costs one list call. */
    static java.util.List<Row> rowsFor(String subjectId, int se, int ep) {
        return rowsFor(httpTransport(), subjectId, se, ep);
    }

    static java.util.List<Row> rowsFor(Transport transport, String subjectId, int se, int ep) {
        if (subjectId == null || subjectId.isEmpty()) return java.util.Collections.emptyList();
        String key = subjectId + ":" + se + ":" + ep;
        long now = System.currentTimeMillis();
        CachedRows cached = CACHE.get(key);
        if (cached != null && now - cached.at < CACHE_TTL_MS) return cached.rows;
        java.util.List<Row> rows;
        try {
            String body = bodyOf(transport.get(PATH_V2 + "?" + resourceQuery(subjectId, 0, se, ep)));
            rows = rows(body);
        } catch (Throwable t) {
            rows = new java.util.ArrayList<Row>();
        }
        CACHE.put(key, new CachedRows(rows, now));
        return rows;
    }

    /** Fill the cache in the background so the sheet has real sizes before it is opened. */
    static void prefetch(final String subjectId, final int se, final int ep) {
        if (subjectId == null || subjectId.isEmpty()) return;
        final String key = subjectId + ":" + se + ":" + ep;
        CachedRows cached = CACHE.get(key);
        if (cached != null && System.currentTimeMillis() - cached.at < CACHE_TTL_MS) return;
        if (!PREFETCHING.add(key)) return;
        Thread worker = new Thread(new Runnable() {
            @Override public void run() {
                try {
                    rowsFor(subjectId, se, ep);
                } finally {
                    PREFETCHING.remove(key);
                }
            }
        }, "mb-route-f");
        worker.setDaemon(true);
        worker.start();
    }

    private static final java.util.Set<String> PREFETCHING = java.util.Collections.newSetFromMap(
            new java.util.concurrent.ConcurrentHashMap<String, Boolean>());

    /**
     * Spans of every `{...}` in the body, string-aware, so an item's fields can be read as a unit
     * instead of taking the first key of that name anywhere in the page.
     */
    private static java.util.List<int[]> objectSpans(String json) {
        java.util.ArrayList<int[]> spans = new java.util.ArrayList<int[]>();
        java.util.ArrayDeque<int[]> open = new java.util.ArrayDeque<int[]>();
        boolean inString = false;
        boolean escaped = false;
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (inString) {
                if (escaped) escaped = false;
                else if (c == '\\') escaped = true;
                else if (c == '"') inString = false;
                continue;
            }
            if (c == '"') inString = true;
            else if (c == '{') open.push(new int[]{i, -1});
            else if (c == '}' && !open.isEmpty()) {
                int[] start = open.pop();
                spans.add(new int[]{start[0], i});
            }
        }
        return spans;
    }

    private static int[] innermostSpanAround(java.util.List<int[]> spans, int index) {
        int[] best = null;
        for (int[] span : spans) {
            if (span[0] < index && index < span[1]) {
                if (best == null || span[0] > best[0]) best = span;
            }
        }
        return best;
    }

    private static int asInt(String value) {
        if (value == null || value.isEmpty()) return 0;
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static long asLong(String value) {
        if (value == null || value.isEmpty()) return 0L;
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    /** What one probe found. Every field is already a log-ready string. */
    static final class Result {
        String v2Log = "not tried";
        String rowsLog = "not tried";
        String bodyLog = "not tried";
        String factsLog = "not tried";
        String url;
        String urlLog;
        String resourceId;
        String claimLog = "not tried";
        String v2AfterClaimLog = "not tried";
    }

    interface Transport {
        /** @return "status body" or null */
        String get(String pathAndQuery);
        /** @return "status body" or null */
        String post(String path, String jsonBody);
    }

    static Result probe(Transport transport, String subjectId, int se, int ep) {
        Result result = new Result();
        if (transport == null || subjectId == null || subjectId.isEmpty()) return result;

        String first = transport.get(PATH_V2 + "?" + resourceQuery(subjectId, 0, se, ep));
        String firstBody = bodyOf(first);
        result.url = firstMediaUrl(firstBody);
        result.urlLog = describe(result.url);
        result.bodyLog = bodyPreview(firstBody);
        result.rowsLog = rowsLog(firstBody);
        result.factsLog = itemFacts(firstBody);
        result.v2Log = statusOf(first) + " " + (result.url == null
                ? "no downloadable link" : result.urlLog + (looksLikeNotice(result.url) ? " (notice)" : ""));
        result.resourceId = firstResourceId(firstBody);
        if (result.resourceId == null) {
            result.claimLog = "skipped, no resourceId in the v2 body";
            return result;
        }

        String claim = transport.post(PATH_START, claimBody(subjectId, result.resourceId, ep));
        result.claimLog = statusOf(claim) + " " + oneLine(bodyOf(claim));

        String again = transport.get(PATH_V2 + "?" + resourceQuery(subjectId, 0, se, ep));
        String againBody = bodyOf(again);
        String againUrl = firstMediaUrl(againBody);
        result.v2AfterClaimLog = statusOf(again) + " " + (againUrl == null
                ? "no downloadable link" : describe(againUrl)
                        + (looksLikeNotice(againUrl) ? " (notice)" : ""));
        if (againUrl != null && !againUrl.equals(result.url)) {
            result.url = againUrl;
            result.urlLog = describe(againUrl);
        }
        return result;
    }

    /** Live transport built on the client this app already uses. */
    static Transport httpTransport() {
        return new Transport() {
            @Override public String get(String pathAndQuery) {
                return call("GET", pathAndQuery, null);
            }

            @Override public String post(String path, String jsonBody) {
                return call("POST", path, jsonBody);
            }

            private String call(String method, String pathAndQuery, String jsonBody) {
                OkHttpClient client = CloudFrontPlayInfoClient.getOrResolveHttpClient();
                HttpUrl base = CloudFrontPlayInfoClient.getOrResolveBaseUrl();
                if (client == null || base == null) return null;
                PlayInfoRequestGuard.Scope scope = PlayInfoRequestGuard.enter();
                try {
                    int q = pathAndQuery.indexOf('?');
                    String path = q < 0 ? pathAndQuery : pathAndQuery.substring(0, q);
                    String query = q < 0 ? null : pathAndQuery.substring(q + 1);
                    HttpUrl url = base.newBuilder().encodedPath(path).query(null)
                            .encodedQuery(query).build();
                    Request.Builder builder = new Request.Builder().url(url)
                            .header("Accept", "application/json")
                            .header("X-Client-Build", CloudFrontPlayInfoClient.CLIENT_BUILD);
                    if ("POST".equals(method)) {
                        builder.post(RequestBody.create(MediaType.parse("application/json"), jsonBody));
                    } else {
                        builder.get();
                    }
                    // The app's gateway signs its own bff calls; tag afterwards so an in-process
                    // signer that rebuilds the request still carries the raw-request marker.
                    Request request = CloudFrontPlayInfoClient.signIfAvailable(builder.build())
                            .newBuilder().tag(PlayInfoRequestGuard.RAW_REQUEST).build();
                    OkHttpClient bounded = client.newBuilder()
                            .connectTimeout(10L, java.util.concurrent.TimeUnit.SECONDS)
                            .readTimeout(10L, java.util.concurrent.TimeUnit.SECONDS)
                            .callTimeout(12L, java.util.concurrent.TimeUnit.SECONDS).build();
                    Response response = bounded.newCall(request).execute();
                    try {
                        ResponseBody body = response.body();
                        return response.code() + " " + (body == null ? "" : body.string());
                    } finally {
                        response.close();
                    }
                } catch (Throwable t) {
                    return "error " + t.getClass().getSimpleName();
                } finally {
                    scope.close();
                }
            }
        };
    }

    private static String bodyOf(String statusAndBody) {
        if (statusAndBody == null) return null;
        int space = statusAndBody.indexOf(' ');
        return space < 0 ? "" : statusAndBody.substring(space + 1);
    }

    private static String statusOf(String statusAndBody) {
        if (statusAndBody == null) return "no answer";
        int space = statusAndBody.indexOf(' ');
        return space < 0 ? statusAndBody : statusAndBody.substring(0, space);
    }

    private static String oneLine(String body) {
        if (body == null) return "";
        String flat = body.replace('\n', ' ').replace('\r', ' ').trim();
        return flat.length() > 160 ? flat.substring(0, 160) + "…" : flat;
    }

    private DownloadResourceDoor() {}
}
