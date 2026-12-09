package hx;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Before;
import org.junit.Test;

import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.*;

public class DownloadResourceMetadataTest {
    static final String SID = "3410163139030274272";
    static final String NOTICE = "https://cdn.example.test/notice.mp4";
    static final int[] QUALITIES = {1080, 720, 480};
    static final long[] SIZES = {900_003L, 600_002L, 300_001L};

    static JSONObject row(int quality, long size, String link) throws Exception {
        return new JSONObject().put("resourceId", "r" + quality).put("postId", "post")
                .put("resolution", quality).put("size", size).put("resourceLink", link);
    }

    static String detail(String sid, int type, JSONArray rows, long duration) throws Exception {
        return new JSONObject().put("code", 0).put("data", new JSONObject().put("subjectId", sid)
                .put("subjectType", type).put("title", "Fixture Movie").put("releaseDate", "2020-01-01")
                .put("durationSeconds", duration).put("resourceDetectors", new JSONArray().put(new JSONObject()
                        .put("type", type - 1).put("resourceId", "r1080").put("resourceLink", "https://cdn.example.test/1080.mp4")
                        .put("resolutionList", rows)))).toString();
    }

    static String movieDetail() throws Exception {
        JSONArray rows = new JSONArray();
        for (int i = 0; i < QUALITIES.length; i++) rows.put(row(QUALITIES[i], SIZES[i], "https://cdn.example.test/" + QUALITIES[i] + ".mp4"));
        return detail(SID, 1, rows, 5400);
    }

    static JSONObject popup() throws Exception {
        JSONArray choices = new JSONArray();
        for (int quality : QUALITIES) choices.put(new JSONObject().put("resolution", quality).put("averageSize", 12345));
        return new JSONObject().put("subjectId", SID).put("subjectType", 1).put("resolution", 720)
                .put("list", new JSONArray().put(new JSONObject().put("resourceId", "r720").put("postId", "post")
                        .put("size", 12345).put("resourceLink", NOTICE)))
                .put("collectionResolutions", choices);
    }

    private static final class Routes implements DownloadResourceMetadata.Routes {
        final Map<Integer, Long> sizes = new HashMap<Integer, Long>();
        @Override public long knownLength(String sid, int se, int ep, int quality) { Long n = sizes.get(quality); return n == null ? 0 : n; }
        @Override public String url(String sid, int se, int ep, int quality, long size, String origin) {
            try { return "http://127.0.0.1:47291/stream.mp4?subjectId=" + sid + "&se=" + se + "&ep=" + ep
                    + "&res=" + quality + "&size=" + size + "&origin=" + URLEncoder.encode(origin, "UTF-8"); }
            catch (Exception e) { throw new AssertionError(e); }
        }
    }
    private final Routes routes = new Routes();

    @Before public void clear() { DownloadResourceMetadata.clear(); }

    @Test public void moviePopupInheritsQualityAndKeepsDistinctCatalogSizes() throws Exception {
        DownloadResourceMetadata.observeSubject(movieDetail(), SID);
        JSONObject popup = popup();
        DownloadResourceMetadata.rewriteResources(popup, SID, 1080, 1, 1, routes);
        JSONObject item = popup.getJSONArray("list").getJSONObject(0);
        assertEquals(720, item.getInt("resolution"));
        assertEquals(0, item.getInt("se")); assertEquals(0, item.getInt("ep"));
        assertEquals(SIZES[1], item.getLong("size"));
        assertEquals("r720", item.getString("resourceId"));
        assertEquals("post", item.getString("postId"));
        assertTrue(item.getString("resourceLink").contains("&res=720&"));
        assertEquals("https://cdn.example.test/720.mp4", DashServer.unwrapOrigin(item.getString("resourceLink")));
        for (int i = 0; i < QUALITIES.length; i++) assertEquals(SIZES[i], popup.getJSONArray("collectionResolutions").getJSONObject(i).getLong("averageSize"));
    }

    @Test public void requestQualityIsUsedWhenTheResponseOnlyContainsAFile() throws Exception {
        DownloadResourceMetadata.observeSubject(movieDetail(), SID);
        JSONObject data = popup(); data.remove("resolution"); data.remove("subjectType");
        data.getJSONArray("list").getJSONObject(0).put("resourceId", "r1080");
        DownloadResourceMetadata.rewriteResources(data, SID, 1080, -1, -1, routes);
        JSONObject item = data.getJSONArray("list").getJSONObject(0);
        assertEquals(1080, item.getInt("resolution")); assertEquals(SIZES[0], item.getLong("size"));
        JSONArray all = new JSONArray();
        for (int q : QUALITIES) all.put(new JSONObject().put("resourceId", "r" + q).put("size", 12)
                .put("resourceLink", "https://cdn.example.test/new-opaque-notice.mp4"));
        data.put("list", all).put("resolution", 720);
        DownloadResourceMetadata.rewriteResources(data, SID, 720, 0, 0, routes);
        for (int i = 0; i < 3; i++) {
            assertEquals(QUALITIES[i], all.getJSONObject(i).getInt("resolution"));
            assertEquals(SIZES[i], all.getJSONObject(i).getLong("size"));
        }
    }

    @Test public void nestedEpisodeVariantsRetainCoordinatesAndPerFileSizes() throws Exception {
        JSONArray rows = new JSONArray().put(row(1080, 700005, NOTICE).put("se", 2).put("ep", 4))
                .put(row(480, 200004, NOTICE).put("se", 2).put("ep", 4));
        DownloadResourceMetadata.observeSubject(detail("series", 2, rows, 100000), "series");
        JSONObject item = new JSONObject().put("se", 2).put("ep", 4).put("resolutions", new JSONArray()
                .put(row(1080, 1, NOTICE)).put(row(480, 1, NOTICE)));
        DownloadResourceMetadata.routeItem("series", item, 720, 1, 1, routes);
        for (int i = 0; i < 2; i++) {
            JSONObject variant = item.getJSONArray("resolutions").getJSONObject(i);
            assertEquals(2, variant.getInt("se")); assertEquals(4, variant.getInt("ep"));
            assertEquals(i == 0 ? 700005 : 200004, variant.getLong("size"));
        }
        assertEquals(0, DownloadResourceMetadata.expectedDuration("series"));
    }

    @Test public void normalSeriesSearchInheritsEpisodeCoordinatesForCatalogSizeAndDownloadRoute() throws Exception {
        DownloadResourceMetadata.clear();
        JSONObject detector = new JSONObject().put("type", 1).put("resourceId", "episode-r720")
                .put("resolution", 720).put("firstSize", 700005).put("resourceLink", NOTICE)
                .put("resolutionList", new JSONArray().put(new JSONObject().put("resourceId", "episode-r720")
                        .put("resolution", 720).put("size", 700005).put("resourceLink", NOTICE)));
        JSONObject episode = new JSONObject().put("ep", 4).put("resourceDetectors", new JSONArray().put(detector));
        JSONObject season = new JSONObject().put("se", 2).put("episodes", new JSONArray().put(episode));
        JSONObject searchDetail = new JSONObject().put("code", 0).put("data", new JSONObject()
                .put("subjectId", "series-search").put("subjectType", 2).put("seasons", new JSONArray().put(season)));

        JSONObject rewritten = new JSONObject(AppPatch.rewriteSubjectResponse(searchDetail.toString()));
        JSONObject rewrittenEpisode = rewritten.getJSONObject("data").getJSONArray("seasons")
                .getJSONObject(0).getJSONArray("episodes").getJSONObject(0);
        JSONObject rewrittenVariant = rewrittenEpisode.getJSONArray("resourceDetectors").getJSONObject(0)
                .getJSONArray("resolutionList").getJSONObject(0);
        assertEquals(700005, rewrittenVariant.getLong("size"));
        assertEquals(2, rewrittenVariant.getInt("se")); assertEquals(4, rewrittenVariant.getInt("ep"));
        assertEquals("https://cdn.example.test/notice.mp4", DashServer.unwrapOrigin(rewrittenVariant.getString("resourceLink")));

        JSONObject resource = new JSONObject().put("subjectId", "series-search").put("subjectType", 2)
                .put("list", new JSONArray().put(new JSONObject().put("resourceId", "episode-r720")
                        .put("resolution", 720).put("size", 1).put("resourceLink", NOTICE)));
        DownloadResourceMetadata.rewriteResources(resource, "series-search", 720, -1, -1, routes);
        JSONObject routed = resource.getJSONArray("list").getJSONObject(0);
        assertEquals(700005, routed.getLong("size"));
        assertEquals(2, routed.getInt("se")); assertEquals(4, routed.getInt("ep"));
        assertTrue(routed.getString("resourceLink").contains("&se=2&ep=4&res=720&size=700005&"));
        assertEquals("https://cdn.example.test/notice.mp4", DashServer.unwrapOrigin(routed.getString("resourceLink")));
    }

    @Test public void seriesAverageAndUnknownEpisodeAreNotInventedAsMovieSizes() throws Exception {
        JSONArray rows = new JSONArray().put(row(1080, 50000000, NOTICE).put("averageSize", 50000000));
        DownloadResourceMetadata.observeSubject(detail("series", 2, rows, 90000), "series");
        JSONObject item = row(1080, 1, NOTICE).put("se", 3).put("ep", 6);
        DownloadResourceMetadata.routeItem("series", item, 1080, -1, -1, routes);
        assertEquals(0, item.getLong("size"));
        JSONObject unknown = row(1080, 1, NOTICE);
        DownloadResourceMetadata.routeItem("series", unknown, 1080, -1, -1, routes);
        assertEquals("", unknown.getString("resourceLink"));
    }

    @Test public void ambiguousFileIdentitiesDoNotBorrowAnotherReleasesSize() throws Exception {
        JSONArray rows = new JSONArray().put(row(720, 10000, NOTICE).put("resourceId", "a"))
                .put(row(720, 20000, NOTICE).put("resourceId", "b"));
        DownloadResourceMetadata.observeSubject(detail(SID, 1, rows, 5400), SID);
        JSONObject unknown = row(720, 1, NOTICE).put("resourceId", "unknown");
        DownloadResourceMetadata.routeItem(SID, unknown, 720, 0, 0, routes);
        assertEquals(0, unknown.getLong("size"));
        JSONObject exact = row(720, 1, NOTICE).put("resourceId", "b");
        DownloadResourceMetadata.routeItem(SID, exact, 720, 0, 0, routes);
        assertEquals(20000, exact.getLong("size"));
    }

    @Test public void validApiSizeIsPreservedUntilTheExactTransportLengthIsKnown() throws Exception {
        DownloadResourceMetadata.observeSubject(movieDetail(), SID);
        JSONObject item = row(720, 812345, "https://cdn.example.test/new.mp4");
        DownloadResourceMetadata.routeItem(SID, item, 0, 0, 0, routes);
        assertEquals(812345, item.getLong("size"));
        routes.sizes.put(720, 812999L);
        DownloadResourceMetadata.routeItem(SID, item, 0, 0, 0, routes);
        assertEquals(812999, item.getLong("size"));
        assertEquals("https://cdn.example.test/new.mp4", DashServer.unwrapOrigin(item.getString("resourceLink")));
        assertFalse(item.getString("resourceLink").contains("origin=http%3A%2F%2F127"));
    }

    @Test public void unknownNoticeSizesAreUnknownNotCertifiedAsRealFiles() throws Exception {
        JSONObject data = popup();
        DownloadResourceMetadata.rewriteResources(data, SID, 720, 0, 0, routes);
        assertEquals(0, data.getJSONArray("list").getJSONObject(0).getLong("size"));
        for (int i = 0; i < 3; i++) assertEquals(0, data.getJSONArray("collectionResolutions").getJSONObject(i).getLong("averageSize"));
    }

    @Test public void subjectDetectorFollowsItsResourceIdNotTheLastQuality() throws Exception {
        JSONObject root = new JSONObject(AppPatch.rewriteSubjectResponse(movieDetail()));
        JSONObject detector = root.getJSONObject("data").getJSONArray("resourceDetectors").getJSONObject(0);
        assertTrue(detector.getString("resourceLink").contains("&res=1080&"));
        assertEquals(SIZES[0], detector.getLong("firstSize"));
        assertEquals(SIZES[2], detector.getJSONArray("resolutionList").getJSONObject(2).getLong("size"));
    }

    @Test public void purpleHeartsSingleQualityDetectorWithEmptyResolutionListPreservesSizeAndCdnUrl() throws Exception {
        String ph2 = "3316745909735673432";
        String realMp4 = "https://bcdn.hakunaymatata.com/resource/h265/47eaecd34e24f17d9ab19ff5011eb3ff.mp4?sign=abc&t=1";
        String scraperPage = "https://www.extto.com//93a63b5bdc51319e5700545440ec00ee/Purple Hearts-en-1080P-h265";
        String antiModNotice = "https://macdn.aoneroom.com/other/2026/10/10/80da52722ee7de7a4303290af6783424.mp4";

        JSONObject subject = new JSONObject()
                .put("subjectId", ph2)
                .put("subjectType", 1)
                .put("title", "Purple Hearts")
                .put("releaseDate", "2022-07-29")
                .put("duration", 7320)
                .put("resolutions", new JSONArray().put(new JSONObject().put("resolution", 1080).put("epNum", 1)));
        JSONObject detector = new JSONObject()
                .put("type", 0)
                .put("postId", "1653520877185106576")
                .put("subjectId", ph2)
                .put("totalEpisode", 1)
                .put("totalSize", "1580496280")
                .put("firstSize", "1580496280")
                .put("resourceId", "1514605225888339040")
                .put("resourceLink", scraperPage)
                .put("downloadUrl", realMp4)
                .put("resolutionList", new JSONArray());
        String rawDetail = new JSONObject()
                .put("code", 0)
                .put("data", new JSONObject().put("subject", subject).put("resourceDetectors", new JSONArray().put(detector)))
                .toString();

        DownloadResourceMetadata.observeSubject(rawDetail, ph2);

        HistoryCatalogQualities fromDetail = HistoryCatalogQualities.parse(rawDetail, ph2);
        assertEquals(1, fromDetail.choices().size());
        assertNotNull(fromDetail.get(1080));
        assertEquals(1580496280L, fromDetail.get(1080).size);
        assertFalse(fromDetail.hasMissingSizes());

        HistoryResources.Page detailPage = HistoryResources.parse(rawDetail, ph2);
        assertEquals(1, detailPage.resources.size());
        assertEquals(1080, detailPage.resources.get(0).resolution);
        assertEquals(1580496280L, detailPage.resources.get(0).size);
        assertEquals(realMp4, detailPage.resources.get(0).url);

        JSONObject poisonedResourceData = new JSONObject()
                .put("subjectId", ph2)
                .put("subjectType", 1)
                .put("totalEpisode", 1)
                .put("totalSize", "1580496280")
                .put("list", new JSONArray().put(new JSONObject()
                        .put("resourceId", "1514605225888339040")
                        .put("postId", "1653520877185106576")
                        .put("se", 0)
                        .put("ep", 0)
                        .put("resolution", 1080)
                        .put("size", "824720")
                        .put("resourceLink", antiModNotice)
                        .put("sourceUrl", scraperPage)));
        DownloadResourceMetadata.rewriteResources(poisonedResourceData, ph2, 1080, 0, 0, routes);
        JSONObject item = poisonedResourceData.getJSONArray("list").getJSONObject(0);
        assertEquals(1580496280L, item.getLong("size"));
        assertEquals(realMp4, DashServer.unwrapOrigin(item.getString("resourceLink")));
    }

    @Test public void antiModSeriesPlaceholderIsNotReportedAsARealEpisodeFile() throws Exception {
        // Field regression: every episode of a series showed "0 B" after the catalog started
        // serving the anti-mod notice clip. A placeholder is unknown, never a real size, and it
        // must never be certified as a downloadable episode.
        String seriesSid = "1827142679541564408";
        String antiModNotice = "https://cdn.example.test/80da52722ee7de7a4303290af6783424.mp4";
        JSONArray rows = new JSONArray();
        for (int ep = 1; ep <= 3; ep++) {
            rows.put(new JSONObject().put("resourceId", "ported_res_2_" + ep).put("postId", "p" + ep)
                    .put("se", 1).put("ep", ep).put("resolution", 0).put("size", 824_720L)
                    .put("resourceLink", antiModNotice));
        }
        JSONObject data = new JSONObject().put("subjectId", seriesSid).put("subjectType", 2)
                .put("se", 1).put("list", rows);
        int changed = DownloadResourceMetadata.rewriteResources(data, seriesSid, 0, 1, 1, routes);
        assertTrue("the notice link must be rewritten out", changed > 0);
        JSONObject first = data.getJSONArray("list").getJSONObject(0);
        assertEquals(0L, first.getLong("size"));
        assertEquals("", first.getString("resourceLink"));
        for (int i = 0; i < 3; i++) {
            assertEquals("episode " + (i + 1) + " stays unknown, not 0-byte certified",
                    0L, data.getJSONArray("list").getJSONObject(i).getLong("size"));
        }
    }
}
