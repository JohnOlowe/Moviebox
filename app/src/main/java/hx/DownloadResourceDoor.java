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
    /**
     * The other list endpoint, and the one this build never asked.
     *
     * The phone's own log (current_build_logs.txt, 2026-12-10 12:43:13-15) shows the app on this
     * device calling `/subject-api/resource` - no `/v2` - and getting rows back for subjects where
     * our `/v2` call answered an empty list minutes apart:
     *
     *   Frozen 3361412976908583976   our /v2: 0 rows    app's /resource: 2 rows (480p + 2160p)
     *   Cheaper by the Dozen 4785208963543501304  our /v2: 1 row   app's /resource: 2 rows
     *
     * The reference app reaches for /v2 and gets a full ladder; on this account and this region
     * /v2 answers `code:0` with an empty list for some titles. An empty list is not "no source".
     */
    static final String PATH_V1 = "/wefeed-mobile-bff/subject-api/resource";

    /**
     * 824,720 bytes is the notice clip that user-uploaded rows are seeded with - the same number
     * on two different films at two different qualities in the device log (12:43:14-15). A row
     * carrying it has no known length yet, and treating it as one is how a sheet shows a real
     * size for a file it will never download.
     */
    static final long PLACEHOLDER_BYTES = 824720L;

    /**
     * The list endpoint refuses more than 20 rows a page: `{"code":400,"reason":"LIMIT_EXCEED",
     * "message":"Up to 20"}` on v1 and `{"code":400,"reason":"PARAMS_ERROR","message":"exceed
     * limit"}` on the positional call. Asking for 50 was a guaranteed 400 dressed up as "0 rows".
     */
    static final int MAX_PER_PAGE = 20;
    static final String PATH_START = "/wefeed-mobile-bff/subject-api/start-download-resource";

    /**
     * The app's own list call, byte for byte from the device log:
     *
     *   subjectId=1827142679541564408&page=1&perPage=20&all=0&startPosition=1&endPosition=20
     *     &pagerMode=1&resolution=0&se=1&epFrom=1&epTo=1
     *
     * Note what it does not carry: `isVip`. The /v2 call adds it; this one does not.
     */
    static String resourceQueryV1(String subjectId, int resolution, int se, int ep, int all, int perPage) {
        int querySe = se > 0 ? se : 1;
        int end = ep > 1 ? ep : 20;
        int page = Math.min(perPage, MAX_PER_PAGE);
        return "subjectId=" + subjectId + "&page=1&perPage=" + page + "&all=" + all
                + "&startPosition=1&endPosition=" + end + "&pagerMode=1&resolution=" + resolution
                + "&se=" + querySe + "&epFrom=1&epTo=1";
    }

    /** The same call with the VIP flag set to the opposite of what the account claims to be. */
    static String withVip(String query, boolean vip) {
        if (query == null) return null;
        int at = query.lastIndexOf("&isVip=");
        return at < 0 ? query + "&isVip=" + vip : query.substring(0, at) + "&isVip=" + vip;
    }

    /** The same /v2 call with the VIP flag removed, to see whether the flag is what empties it. */
    static String withoutVip(String query) {
        if (query == null) return null;
        String flag = "&isVip=true";
        return query.endsWith(flag) ? query.substring(0, query.length() - flag.length()) : query;
    }

    /** Same shape as the official call, with its own numbers. */
    static String resourceQuery(String subjectId, int resolution, int se, int ep) {
        return resourceQuery(subjectId, resolution, se, ep, 0, 10);
    }

    /**
     * The same call with the knobs the app leaves at their defaults.
     *
     * `all=0` is what the app sends, and it asks for one quality per answer on a movie. `all=1`
     * is the obvious other reading of that parameter and it costs one small JSON answer to find
     * out whether it hands back the whole ladder - if it does, every quality the catalogue has
     * becomes visible in one call, which is the difference between offering 360p and offering
     * 1080p. `perPage` matters for a series: ten episodes per page, so a 22-episode season needs
     * `perPage=50`. Both are tried, and the answer with the most rows wins.
     */
    static String resourceQuery(String subjectId, int resolution, int se, int ep, int all, int perPage) {
        return resourceQuery(subjectId, resolution, se, ep, all, perPage, 0, 1);
    }

    /**
     * The exact call, with the two knobs the app actually varies.
     *
     * Read off the official app's own log (BuildTools `2026-12-09.log`, the San Andreas 1080P
     * download at 16:37:01):
     *
     *   /subject-api/resource/v2?subjectId=8897005422016611368&page=1&perPage=20&all=0
     *     &startPosition=1&endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
     *
     * and for a series, windows of episodes: `pagerMode=1&startPosition=1&endPosition=12
     * &resolution=720`. The thing this build got wrong for months is `se`: a movie has no season,
     * so we sent `se=0&epFrom=0&epTo=0`, while the app sends `se=1&epFrom=1&epTo=1` for everything
     * and only then receives the row whose resourceId it downloads - 3343204751356970288, "1080P
     * San Andreas", the 1,000,156,881-byte file. Same endpoint, same everything else, two rows
     * instead of five.
     */
    static String resourceQuery(String subjectId, int resolution, int se, int ep, int all,
                                int perPage, int pagerMode, int endPosition) {
        int querySe = se > 0 ? se : 1;
        // The app never puts the wanted episode in epFrom/epTo. Its series calls are
        //   perPage=1 &resolution=2160  (does this quality exist?)
        //   perPage=20&pagerMode=1&startPosition=1&endPosition=12  (give me the window up to ep 12)
        // with se=1&epFrom=1&epTo=1 in both. Sending epFrom=epTo=<ep> instead is what made this
        // build's series rows disagree with the episode it asked for.
        return "subjectId=" + subjectId
                + "&page=1&perPage=" + Math.min(perPage, MAX_PER_PAGE) + "&all=" + all
                + "&startPosition=1&endPosition=" + endPosition + "&pagerMode=" + pagerMode
                + "&resolution=" + resolution
                + "&se=" + querySe
                + "&epFrom=1&epTo=1"
                + "&isVip=" + VipState.claimVip();
    }

    /** How many episodes the mod asks for in one list call: its windows are 1-10, 11-20. */
    static final int WINDOW = 10;

    /** The first episode of the window that covers `ep`, or 1 for a movie. */
    static int windowStartFor(int se, int ep) {
        if (se <= 0 && ep <= 0) return 1;
        int e = ep <= 0 ? 1 : ep;
        return ((e - 1) / WINDOW) * WINDOW + 1;
    }

    /** The last episode of that window, or 1 for a movie. */
    static int windowEndFor(int se, int ep) {
        if (se <= 0 && ep <= 0) return 1;
        return windowStartFor(se, ep) + WINDOW - 1;
    }

    /** A movie is asked for one row at a time; a series is asked for a window. */
    static int perPageFor(int se, int ep) {
        return (se <= 0 && ep <= 0) ? 1 : 20;
    }

    static int pagerModeFor(int se, int ep) {
        return (se <= 0 && ep <= 0) ? 0 : 1;
    }

    /**
     * The mod's own list call, parameter for parameter.
     *
     * From the 2026-12-13 log (the mod build, free account, 37 calls to `/resource/v2`, all of
     * them answered). Every one of them has this shape:
     *
     *   movie     perPage=1 &all=0&startPosition=1 &endPosition=1 &pagerMode=0&resolution=0
     *   series    perPage=20&all=0&startPosition=1 &endPosition=10&pagerMode=1&resolution=360
     *             perPage=20&all=0&startPosition=11&endPosition=20&pagerMode=1&resolution=1080
     *
     * with `se=1&epFrom=1&epTo=1&isVip=false` on both. This build sent `perPage=20` with
     * `endPosition=20` for everything - a movie, and every episode - and the server answered
     * `code:406 "find no content"` to all three subjects in the 14 December log. A window the
     * catalogue does not have has no content; that is the whole of the refusal.
     */
    static String resourceQueryFor(String subjectId, int resolution, int se, int ep) {
        return "subjectId=" + subjectId + "&page=1&perPage=" + perPageFor(se, ep) + "&all=0"
                + "&startPosition=" + windowStartFor(se, ep)
                + "&endPosition=" + windowEndFor(se, ep)
                + "&pagerMode=" + pagerModeFor(se, ep)
                + "&resolution=" + resolution
                + "&se=" + (se > 0 ? se : 1)
                + "&epFrom=1&epTo=1&isVip=" + VipState.claimVip();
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
        /** `requireMemberType`: 0 is a free, user-uploaded row; above 0 needs a paid member. */
        final int requireMemberType;
        final String uploadBy;

        Row(String resourceId, String url, int resolution, long size, int episode, int linkType,
            int se, int ep) {
            this(resourceId, url, resolution, size, episode, linkType, se, ep, 0, "");
        }

        Row(String resourceId, String url, int resolution, long size, int episode, int linkType,
            int se, int ep, int requireMemberType, String uploadBy) {
            this.resourceId = resourceId;
            this.url = url;
            this.resolution = resolution;
            this.size = size;
            this.episode = episode;
            this.linkType = linkType;
            this.se = se;
            this.ep = ep;
            this.requireMemberType = requireMemberType;
            this.uploadBy = uploadBy == null ? "" : uploadBy;
        }

        /** A row the server will serve to this account, whatever its tier. */
        boolean free() {
            return requireMemberType <= 0;
        }

        /** The anti-mod notice clip, standing in for a file that was withheld. */
        boolean poisoned() {
            return size == PLACEHOLDER_BYTES || looksLikeNotice(url);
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
            return (se > 0 || ep > 0 ? "s" + se + "e" + ep + " " : "") + resolution + "p "
                    + (poisoned() ? "poisoned" : size + "B")
                    + (free() ? "" : " vip" + requireMemberType)
                    + (uploadBy.isEmpty() ? "" : " by " + uploadBy);
        }
    }

    /**
     * Every usable row in a list answer, in the order the catalogue sent them.
     *
     * A row's `resourceLink` is not always the film. The catalogue sometimes puts a source-page
     * URL there (`extto.com/watch/...`, `fzmovies.cms/movie-...`) and the signed file in
     * `downloadUrl` instead - the Purple Hearts row (3316745909735673432) is exactly that, and a
     * build that reads only `resourceLink` hands the downloader a web page. So both keys are
     * read, once per object, and the one that is actually a media URL wins.
     */
    static java.util.List<Row> rows(String json) {
        java.util.ArrayList<Row> out = new java.util.ArrayList<Row>();
        if (json == null || json.isEmpty()) return out;
        java.util.List<int[]> spans = objectSpans(json);
        java.util.Set<String> seen = new java.util.HashSet<String>();
        for (String key : new String[]{"resourceLink", "downloadUrl"}) {
            int at = json.indexOf("\"" + key + "\"");
            while (at >= 0) {
                int[] span = innermostSpanAround(spans, at);
                String object = span != null ? json.substring(span[0], span[1] + 1) : json;
                if (!seen.add(object)) { at = json.indexOf("\"" + key + "\"", at + key.length()); continue; }
                String url = mediaUrlOf(object);
                if (url != null) {
                    out.add(new Row(firstStringAfter(object, "resourceId"), url,
                            asInt(firstNumberAfter(object, "resolution")),
                            asLong(firstNumberAfter(object, "size")),
                            asInt(firstNumberAfter(object, "episode")),
                            asInt(firstNumberAfter(object, "linkType")),
                            asInt(firstNumberAfter(object, "se")),
                            asInt(firstNumberAfter(object, "ep")),
                            asInt(firstNumberAfter(object, "requireMemberType")),
                            firstStringAfter(object, "uploadBy")));
                }
                at = json.indexOf("\"" + key + "\"", at + key.length());
            }
        }
        return out;
    }

    /** True for a URL a player or a downloader can open as a film. */
    static boolean looksLikeMedia(String url) {
        if (url == null || !url.startsWith("http") || looksLikeImage(url)) return false;
        String path = url.toLowerCase();
        int query = path.indexOf('?');
        if (query >= 0) path = path.substring(0, query);
        if (path.endsWith(".mp4") || path.endsWith(".m3u8") || path.endsWith(".mpd")
                || path.endsWith(".mkv") || path.endsWith(".ts")) return true;
        return path.contains("/resource/") || path.contains("/h265/") || path.contains("/media/")
                || path.contains("/search-youtube/");
    }

    /** `resourceLink` when it is the film, otherwise `downloadUrl` when that is. */
    static String mediaUrlOf(String object) {
        if (object == null) return null;
        String link = firstStringAfter(object, "resourceLink");
        if (looksLikeMedia(link)) return link;
        String download = firstStringAfter(object, "downloadUrl");
        if (looksLikeMedia(download)) return download;
        if (link != null && link.startsWith("http") && !looksLikeImage(link)) return link;
        return null;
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
        // A paid row is not an option on a free session, and offering one is how a sheet shows a
        // 1080p chip whose download can never start. Free rows are what this account can actually
        // have; the paid ones are only reachable while the membership is active.
        // claimVip() is always true, so this no longer runs: with the flag sent as true the list
        // returns the sponsored rows, and filtering them out here would throw away the 1080p row
        // we went to the trouble of asking for. Kept because the day the flag can be trusted
        // again, this is the check that stops a chip being offered whose download cannot start.
        if (!VipState.claimVip()) {
            java.util.ArrayList<Row> free = new java.util.ArrayList<Row>();
            for (Row row : candidates) if (row.free() && !row.poisoned()) free.add(row);
            if (!free.isEmpty()) candidates = free;
            else {
                boolean anyFreeAtAll = false;
                for (Row row : candidates) if (row.free()) anyFreeAtAll = true;
                if (!anyFreeAtAll) return null;   // everything here needs a member
            }
        }
        Row best = null;
        if (height > 0) {
            Row exact = null;
            Row below = null;
            Row above = null;
            for (Row row : candidates) {
                if (row.resolution == height) exact = better(exact, row);
                else if (row.resolution < height) {
                    if (below == null || row.resolution > below.resolution) below = row;
                    else if (row.resolution == below.resolution) below = better(below, row);
                } else if (above == null || row.resolution < above.resolution) above = row;
                else if (row.resolution == above.resolution) above = better(above, row);
            }
            best = exact != null ? exact : below != null ? below : above;
        } else {
            for (Row row : candidates) {
                if (row.resolution > 1080) continue;
                if (best == null || row.resolution > best.resolution) best = row;
                else if (row.resolution == best.resolution) best = better(best, row);
            }
        }
        return best;
    }

    /** Same height and both usable? Take the one whose size is known. */
    private static Row better(Row incumbent, Row candidate) {
        if (incumbent == null) return candidate;
        if (incumbent.size > 1) return incumbent;
        return candidate.size > 1 ? candidate : incumbent;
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
        Row picked = pick(rows, se, ep, height);
        if (height <= 0 || (picked != null && picked.resolution >= height)) return picked;
        // The list did not carry the height that was asked for. The app asks this same call once
        // per quality chip, with `resolution=<chip>` - so ask it that way before concluding the
        // quality does not exist. San Andreas answered two rows with resolution=0 while the sheet
        // offered 720p, 1080p and 2160p.
        java.util.List<Row> asked = fetchForHeight(transport, subjectId, se, ep, height);
        if (asked.isEmpty()) return picked;
        java.util.List<Row> merged = merge(rows, asked);
        CACHE.put(subjectId + ":" + se + ":" + ep, new CachedRows(merged, System.currentTimeMillis()));
        return pick(merged, se, ep, height);
    }

    private static final java.util.Set<String> HEIGHT_ASKED = java.util.Collections.newSetFromMap(
            new java.util.concurrent.ConcurrentHashMap<String, Boolean>());

    /** One call with `resolution=<height>`, once per coordinate and height per process. */
    static java.util.List<Row> fetchForHeight(Transport transport, String subjectId, int se, int ep,
                                              int height) {
        if (height <= 0) return java.util.Collections.emptyList();
        String key = subjectId + ":" + se + ":" + ep + ":" + height;
        if (!HEIGHT_ASKED.add(key)) return java.util.Collections.emptyList();
        java.util.List<Row> rows;
        String note = "";
        try {
            // The app's own list call at that height first - it is the one that answers on this
            // account - then the /v2 probe, whose perPage=1 is what MB_DownloadRes asks.
            String first = transport.get(PATH_V1 + "?"
                    + resourceQueryV1(subjectId, height, se, ep, 0, 20));
            // (v1 is this build's fallback endpoint; the mod only ever calls /v2, whose shape is
            //  resourceQueryFor below.)
            rows = rows(bodyOf(first));
            note = "v1 [" + answerNote(first) + "]";
            if (rows.isEmpty()) {
                String second = transport.get(PATH_V2 + "?"
                        + resourceQueryFor(subjectId, height, se, ep));
                rows = rows(bodyOf(second));
                note += ", v2 [" + answerNote(second) + "]";
            }
            if (rows.isEmpty()) {
                String flipped = transport.get(PATH_V2 + "?"
                        + withVip(resourceQuery(subjectId, height, se, ep, 0, 1, 0, 1), !VipState.claimVip()));
                rows = rows(bodyOf(flipped));
                note += ", v2 flipped vip [" + answerNote(flipped) + "]";
            }
        } catch (Throwable t) {
            rows = java.util.Collections.emptyList();
        }
        final String noteForLog = note;
        try {
            DashServer.logI("DashServer routeF list " + subjectId + ":" + se + ":" + ep
                    + ": resolution=" + height + " -> " + rows.size() + " rows"
                    + (rows.isEmpty() ? " (" + noteForLog + ")" : ""));
        } catch (Throwable ignored) {
        }
        return rows;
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
        if (row == null || row.size <= 1L) return 0L;
        // The seeded notice length is not this film's length.
        return row.size == PLACEHOLDER_BYTES ? 0L : row.size;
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
        if (cached != null && !cached.rows.isEmpty() && now - cached.at < CACHE_TTL_MS) {
            return cached.rows;
        }
        // A refusal is remembered too, but only briefly: one list call per minute per coordinate,
        // not one per range request.
        if (cached != null && cached.rows.isEmpty() && now - cached.at < EMPTY_TTL_MS) {
            return sibling(subjectId);
        }
        java.util.List<Row> rows = fetch(transport, subjectId, se, ep);
        CACHE.put(key, new CachedRows(rows, now));
        if (!rows.isEmpty()) return rows;
        // Nothing came back. A row list we already had is better than none: the app's own sheet
        // answered this subject a moment ago (observe() below), and a second call being refused
        // is not evidence that the file stopped existing.
        return sibling(subjectId);
    }

    private static final long EMPTY_TTL_MS = 60L * 1000L;

    /** Any coordinate of this subject we already know about, for when the exact key is empty. */
    private static java.util.List<Row> sibling(String subjectId) {
        java.util.List<Row> found = new java.util.ArrayList<Row>();
        for (java.util.Map.Entry<String, CachedRows> entry : CACHE.entrySet()) {
            if (entry.getKey().startsWith(subjectId + ":") && !entry.getValue().rows.isEmpty()) {
                found.addAll(entry.getValue().rows);
            }
        }
        return found;
    }

    /**
     * Ask the list, then ask it two more ways if the first answer is thin.
     *
     * Each shape is logged once per coordinate with its row count, so the next field log says
     * which call actually carries the whole ladder instead of leaving us to guess.
     */
    static java.util.List<Row> fetch(Transport transport, String subjectId, int se, int ep) {
        java.util.List<Row> best = new java.util.ArrayList<Row>();
        String shapes = "";
        // Exactly the working app's call first (all=0, perPage=20, pagerMode=0), then the episode
        // window it uses for a series (pagerMode=1, endPosition=ep), then a wider all=1 answer.
        // {all, perPage, pagerMode, endPosition}
        // {endpoint, all, perPage, pagerMode, endPosition}
        //   endpoint 0 = /resource/v2, 1 = /resource (the app's own), 2 = /resource/v2 without isVip
        int[][] knobs = ep > 1
                ? new int[][]{{1, 0, 20, 1, ep}, {0, 0, 20, 0, 1}, {0, 0, 20, 1, ep}, {2, 0, 20, 0, 1},
                        {1, 1, 20, 1, ep}, {0, 1, 20, 0, 1}}
                : new int[][]{{1, 0, 20, 1, 20}, {0, 0, 20, 0, 1}, {2, 0, 20, 0, 1},
                        {1, 1, 20, 1, 20}, {0, 1, 20, 0, 1}};
        for (int i = 0; i < knobs.length; i++) {
            if (i > 0 && best.size() > 1) break;   // the plain answer was already plural
            int endpoint = knobs[i][0];
            String query = endpoint == 1
                    ? resourceQueryV1(subjectId, 0, se, ep, knobs[i][1], knobs[i][2])
                    : resourceQuery(subjectId, 0, se, ep, knobs[i][1], knobs[i][2],
                            knobs[i][3], knobs[i][4]);
            if (endpoint == 2) query = withVip(query, !VipState.claimVip());
            String path = endpoint == 1 ? PATH_V1 : PATH_V2;
            String answer = null;
            java.util.List<Row> got;
            try {
                answer = transport.get(path + "?" + query);
                got = rows(bodyOf(answer));
            } catch (Throwable t) {
                got = java.util.Collections.emptyList();
            }
            if (shapes.length() > 0) shapes += ", ";
            shapes += (endpoint == 1 ? "v1" : endpoint == 2 ? "v2-novip" : "v2")
                    + "/all=" + knobs[i][1] + "/perPage=" + knobs[i][2] + " -> " + got.size() + " rows"
                    + (got.isEmpty() ? " [" + answerNote(answer) + "]" : "");
            if (got.size() > best.size()) best = got;
        }
        if (best.isEmpty()) shapes += " (" + VipState.describe() + ")";
        logShapes(subjectId + ":" + se + ":" + ep, shapes, best.size());
        logOffer(subjectId + ":" + se + ":" + ep, best);
        logIdentityOnce();
        return best;
    }

    private static final java.util.Set<String> SHAPES_LOGGED = java.util.Collections.newSetFromMap(
            new java.util.concurrent.ConcurrentHashMap<String, Boolean>());

    /**
     * What this account can actually get, rather than what the catalogue happens to list.
     *
     * One line per coordinate: every row with its height, its real length or `poisoned` when the
     * anti-mod notice clip is standing in for the file, and `vip<n>` when it needs a paid member.
     * That is the line that answers "why can they get 1080p and I cannot" without another round of
     * guessing: a `1080p poisoned` or a `1080p vip2` says which wall was hit.
     */
    private static void logOffer(String key, java.util.List<Row> rows) {
        if (rows == null || rows.isEmpty()) return;
        StringBuilder line = new StringBuilder("DashServer routeF offer " + key + ":");
        int poisoned = 0;
        int paid = 0;
        for (Row row : rows) {
            line.append(' ').append(row.brief()).append(';');
            if (row.poisoned()) poisoned++;
            if (!row.free()) paid++;
        }
        if (poisoned == rows.size()) {
            line.append(" POISONED: every row is the anti-mod notice clip, so the client identity is")
                    .append(" suspect rather than the title being unavailable (ACCOUNT_NOTES.md 4)");
            // A burned device_id never un-burns itself. Rotate once per process so the next start
            // presents a device the backend has not judged; a loop here would be worse than the
            // taint, so this happens at most once and says so.
            if (POISON_ROTATED.compareAndSet(false, true)) {
                try {
                    DeviceIdentity.rotateNow(null);
                    line.append(" -> rotating the device identity now; restart the app to use it");
                } catch (Throwable ignored) {
                }
            }
        } else if (paid == rows.size()) {
            line.append(" all of these need a paid member; this account is ")
                    .append(VipState.describe());
        }
        try {
            DashServer.logI(line.toString());
        } catch (Throwable ignored) {
        }
    }

    private static final java.util.concurrent.atomic.AtomicBoolean POISON_ROTATED =
            new java.util.concurrent.atomic.AtomicBoolean(false);

    private static volatile boolean identityLogged;

    /** Once a process: the identity every list answer is judged by. */
    private static void logIdentityOnce() {
        if (identityLogged) return;
        identityLogged = true;
        try {
            DashServer.logI("DashServer identity: " + CloudFrontPlayInfoClient.identitySummary());
        } catch (Throwable ignored) {
        }
    }

    private static void logShapes(String key, String shapes, int rows) {
        if (!SHAPES_LOGGED.add(key)) return;
        try {
            DashServer.logI("DashServer routeF list " + key + ": " + shapes
                    + (rows == 0 ? " (nothing: sheet answer, if any, is the only source)" : ""));
        } catch (Throwable ignored) {
        }
    }

    /**
     * Learn the list from the answer the app itself received.
     *
     * The popup's rows are a `/resource/v2` answer: they carry resourceLink, resolution and size
     * for every quality the server was willing to hand over. Capturing them here means the door
     * still has rows when our own copy of the same call is refused or rate-limited - which is
     * exactly what happened to the Land Shark download in the 2026-12-10 10:13 log: two rows on
     * the sheet, an empty answer for us, a failed download.
     */
    static int observe(String subjectId, org.json.JSONArray list) {
        if (subjectId == null || subjectId.isEmpty() || list == null) return 0;
        java.util.Map<String, java.util.List<Row>> byCoordinate =
                new java.util.LinkedHashMap<String, java.util.List<Row>>();
        for (int i = 0; i < list.length(); i++) {
            collectRows(subjectId, list.optJSONObject(i), 0, 0, byCoordinate);
        }
        int learned = 0;
        long now = System.currentTimeMillis();
        StringBuilder brief = new StringBuilder();
        for (java.util.Map.Entry<String, java.util.List<Row>> entry : byCoordinate.entrySet()) {
            java.util.List<Row> merged = merge(existing(entry.getKey()), entry.getValue());
            CACHE.put(entry.getKey(), new CachedRows(merged, now));
            learned += entry.getValue().size();
            for (Row row : entry.getValue()) {
                if (brief.length() > 0) brief.append(", ");
                brief.append(row.brief());
            }
        }
        if (learned > 0) {
            try {
                DashServer.logI("DashServer routeF learned " + learned + " row(s) from the sheet for "
                        + subjectId + ": " + brief);
            } catch (Throwable ignored) {
            }
        }
        return learned;
    }

    /**
     * One sheet row, or the quality chips underneath it.
     *
     * A row in a download list is sometimes a container: `resolutions` / `resolutionList` hold the
     * per-quality children, each with its own resourceLink and size, while the container itself
     * carries neither. Reading only the top level is why the fix11 build learned nothing at all
     * from the sheet (`routed 8 items`, no learned line) - the eight items were containers.
     */
    private static void collectRows(String subjectId, org.json.JSONObject item, int parentRes,
                                    int parentEp, java.util.Map<String, java.util.List<Row>> into) {
        if (item == null) return;
        org.json.JSONArray kids = null;
        for (String name : new String[]{"resolutions", "resolutionList", "items", "list"}) {
            org.json.JSONArray candidate = item.optJSONArray(name);
            if (candidate != null) { kids = candidate; break; }
        }
        if (kids != null) {
            for (int i = 0; i < kids.length(); i++) {
                collectRows(subjectId, kids.optJSONObject(i), item.optInt("resolution", parentRes),
                        item.optInt("ep", parentEp), into);
            }
        }
        String link = "";
        for (String name : new String[]{"downloadUrl", "resourceLink", "url"}) {
            String value = item.optString(name, "");
            if (value.isEmpty() || DashServer.isPlaceholderUrl(value) || looksLikeAnImage(value)) continue;
            link = value;
            break;
        }
        if (link.isEmpty()) return;
        int resolution = item.optInt("resolution", parentRes);
        if (resolution <= 0) return;
        int rowSe = item.optInt("se", 0);
        int rowEp = item.optInt("ep", parentEp);
        long size = item.optLong("size", 0);
        String key = subjectId + ":" + rowSe + ":" + rowEp;
        java.util.List<Row> bucket = into.get(key);
        if (bucket == null) {
            bucket = new java.util.ArrayList<Row>();
            into.put(key, bucket);
        }
        bucket.add(new Row(item.optString("resourceId", ""), link, resolution, size,
                item.optInt("episode", 0), item.optInt("linkType", 0), rowSe, rowEp));
    }

    /** A poster is not a film: the bean carries a cover whose `url` is a jpg. */
    static boolean looksLikeAnImage(String url) {
        String lower = url.toLowerCase(java.util.Locale.ROOT);
        int query = lower.indexOf('?');
        if (query >= 0) lower = lower.substring(0, query);
        return lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".png")
                || lower.endsWith(".webp") || lower.endsWith(".gif");
    }

    private static java.util.List<Row> existing(String key) {
        CachedRows cached = CACHE.get(key);
        return cached == null ? null : cached.rows;
    }

    /** Union by URL, keeping the newest copy of a row that appears in both. */
    static java.util.List<Row> merge(java.util.List<Row> first, java.util.List<Row> second) {
        java.util.List<Row> out = new java.util.ArrayList<Row>();
        java.util.LinkedHashMap<String, Row> byUrl = new java.util.LinkedHashMap<String, Row>();
        if (first != null) for (Row row : first) byUrl.put(row.url, row);
        if (second != null) for (Row row : second) byUrl.put(row.url, row);
        out.addAll(byUrl.values());
        return out;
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

        String first = transport.get(PATH_V2 + "?" + resourceQueryFor(subjectId, 0, se, ep));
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

        String again = transport.get(PATH_V2 + "?" + resourceQueryFor(subjectId, 0, se, ep));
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

    /**
     * What an answer actually said, for the log: `code=0 msg=ok list=2`.
     *
     * "0 rows" on its own cannot tell an empty catalogue from a refusal, and a refusal is exactly
     * what we needed to see in the 2026-12-10 12:43 log for five titles in a row.
     */
    static String answerNote(String statusAndBody) {
        if (statusAndBody == null) return "no answer";
        String body = bodyOf(statusAndBody);
        if (body == null || body.isEmpty()) return "empty body";
        String code = firstNumberAfter(body, "code");
        String message = firstStringAfter(body, "message");
        String reason = firstStringAfter(body, "reason");
        String total = firstNumberAfter(body, "totalCount");
        StringBuilder out = new StringBuilder();
        out.append("code=").append(code == null ? "absent" : code);
        if (message != null && !message.isEmpty()) out.append(" msg=").append(message);
        if (reason != null && !reason.isEmpty()) out.append(" reason=").append(reason);
        out.append(" list=").append(rows(body).size());
        if (total != null) out.append(" total=").append(total);
        return out.toString();
    }

    private static String oneLine(String body) {
        if (body == null) return "";
        String flat = body.replace('\n', ' ').replace('\r', ' ').trim();
        return flat.length() > 160 ? flat.substring(0, 160) + "…" : flat;
    }

    private DownloadResourceDoor() {}
}
