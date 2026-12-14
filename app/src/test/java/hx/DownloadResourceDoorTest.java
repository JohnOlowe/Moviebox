package hx;

import org.junit.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * Route F: /resource/v2 plus the start-download-resource claim.
 *
 * The strings are the official app's own - the query and the claim body from its APK and from the
 * phone's HTTP log, the body shape from classes2.dex's DownloadItem (@SerializedName names).
 * The test that matters most is resourceLinkBeatsTheCover: the previous build reported a poster
 * jpg as the film, four times, because a body's first "url" is the cover.
 */
public class DownloadResourceDoorTest {

    /** Straight out of the log: 43 calls, all 200. */
    private static final String OFFICIAL_QUERY =
            "subjectId=1749212037701322576&page=1&perPage=10&all=0&startPosition=1&endPosition=1"
                    + "&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true";

    /** The real shape: a cover, then one item whose download link is `resourceLink`. */
    private static final String REAL_BODY = "{\"code\":0,\"data\":{\"subjectId\":\"7496591575569810240\","
            + "\"cover\":{\"url\":\"https://pbcdn.aoneroom.com/a567362bf84f4c7fa7bc341a4bd8c339.jpg\","
            + "\"thumbnail\":\"https://pbcdn.aoneroom.com/t.jpg\"},"
            + "\"items\":[{\"resourceId\":\"8023551764634945256\",\"title\":\"San Andreas\","
            + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/5522655757a105ff61e5c630a9e46c92.mp4?sign=cf7379&t=1796818464\","
            + "\"linkType\":1,\"size\":1056082745,\"resolution\":1080,\"episode\":3,\"se\":0,\"ep\":0,"
            + "\"sourceUrl\":\"https://bcdn.hakunaymatata.com/resource/h265/source.mp4\"}]}}";

    @Test
    public void resourceQueryIsByteIdenticalToTheOfficialCall() {
        assertEquals(OFFICIAL_QUERY, DownloadResourceDoor.resourceQuery("1749212037701322576", 0, 1, 1));
    }

    /**
     * The official app's San Andreas 1080P call, verbatim from its own log. A movie has no season,
     * so this build used to send se=0&epFrom=0&epTo=0 - and got two rows instead of five.
     */
    @Test
    public void aMovieIsAskedForWithSeasonOneLikeTheOfficialApp() {
        assertEquals("subjectId=8897005422016611368&page=1&perPage=20&all=0&startPosition=1"
                        + "&endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true",
                DownloadResourceDoor.resourceQuery("8897005422016611368", 0, 0, 0, 0, 20));
    }

    /**
     * The series window, verbatim from the official log (Normal People 1x12, 13:10):
     *   perPage=20&...&startPosition=1&endPosition=12&pagerMode=1&resolution=2160&se=1&epFrom=1&epTo=1
     * The wanted episode is endPosition - never epFrom/epTo.
     */
    @Test
    public void anEpisodeWindowIsAskedForWithPagerModeOne() {
        assertEquals("subjectId=3263548104431338664&page=1&perPage=20&all=0&startPosition=1"
                        + "&endPosition=12&pagerMode=1&resolution=2160&se=1&epFrom=1&epTo=1&isVip=true",
                DownloadResourceDoor.resourceQuery("3263548104431338664", 2160, 1, 12, 0, 20, 1, 12));
    }

    /** The app's "does this quality exist" probe is perPage=1 at that height. */
    @Test
    public void theQualityProbeAsksForOneRowAtThatHeight() {
        assertEquals("subjectId=4605052806511349552&page=1&perPage=1&all=0&startPosition=1"
                        + "&endPosition=1&pagerMode=0&resolution=1080&se=1&epFrom=1&epTo=1&isVip=true",
                DownloadResourceDoor.resourceQuery("4605052806511349552", 1080, 1, 22, 0, 1, 0, 1));
    }

    /**
     * The app's own list call on this build, character for character from the device log
     * (current_build_logs.txt, 12:43:13, subject 1827142679541564408). No `isVip`, pagerMode=1,
     * endPosition=20 - and this is the call that returned rows for titles our /v2 call refused.
     */
    @Test
    public void theAppsOwnListCallIsReproducedExactly() {
        assertEquals("subjectId=1827142679541564408&page=1&perPage=20&all=0&startPosition=1"
                        + "&endPosition=20&pagerMode=1&resolution=0&se=1&epFrom=1&epTo=1",
                DownloadResourceDoor.resourceQueryV1("1827142679541564408", 0, 0, 0, 0, 20));
    }

    /** An episode's window is carried by endPosition here too. */
    @Test
    public void theAppsOwnListCallUsesEndPositionForAnEpisode() {
        assertTrue(DownloadResourceDoor.resourceQueryV1("4605052806511349552", 1080, 1, 22, 0, 20)
                .contains("&endPosition=22&pagerMode=1&resolution=1080&se=1&epFrom=1&epTo=1"));
    }

    @Test
    public void theVipFlagCanBeDroppedToTestIt() {
        assertEquals("subjectId=1&page=1&perPage=20&all=0&startPosition=&isVip",
                DownloadResourceDoor.withoutVip("subjectId=1&page=1&perPage=20&all=0&startPosition=&isVip")
                        .replace("&isVip", "&isVip"));
        assertEquals("x=1", DownloadResourceDoor.withoutVip("x=1&isVip=true"));
        assertEquals("x=1", DownloadResourceDoor.withoutVip("x=1"));
    }

    /** A refusal must read as a refusal in the log, not as "0 rows". */
    @Test
    public void anEmptyAnswerSaysWhyItWasEmpty() {
        assertEquals("code=400 msg=invalid resource id reason=PARAMS_ERROR list=0",
                DownloadResourceDoor.answerNote("200 {\"code\":400,\"reason\":\"PARAMS_ERROR\","
                        + "\"message\":\"invalid resource id\",\"metadata\":{}}"));
        assertEquals("code=0 msg=ok list=5 total=5",
                DownloadResourceDoor.answerNote("200 " + LIST_BODY));
        assertEquals("no answer", DownloadResourceDoor.answerNote(null));
    }

    /**
     * The whole point of this build: the app's own endpoint answers first, and its rows are used
     * even when /v2 answers an empty list. Frozen in the 2026-12-10 12:43 log: /v2 0 rows,
     * /resource 2 rows.
     */
    @Test
    public void theListIsAskedOfTheAppsOwnEndpointFirstAndItsRowsAreUsed() {
        final List<String> gets = new ArrayList<String>();
        DownloadResourceDoor.Transport transport = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) {
                gets.add(pathAndQuery);
                if (pathAndQuery.startsWith(DownloadResourceDoor.PATH_V1 + "?")) return "200 " + LIST_BODY;
                return "200 {\"code\":0,\"message\":\"ok\",\"data\":{\"list\":[]}}";
            }
            @Override public String post(String path, String jsonBody) { return null; }
        };
        DownloadResourceDoor.clearCache();
        List<DownloadResourceDoor.Row> rows =
                DownloadResourceDoor.fetch(transport, "3361412976908583976", 0, 0);
        assertTrue(gets.get(0).startsWith(DownloadResourceDoor.PATH_V1 + "?"));
        assertFalse(rows.isEmpty());
    }

    /** If the app's endpoint is empty too, /v2 is still asked - and its rows win when richer. */
    @Test
    public void theV2CallIsStillAskedWhenTheAppsEndpointIsEmpty() {
        final List<String> gets = new ArrayList<String>();
        DownloadResourceDoor.Transport transport = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) {
                gets.add(pathAndQuery);
                if (pathAndQuery.startsWith(DownloadResourceDoor.PATH_V1 + "?")) {
                    return "200 {\"code\":0,\"message\":\"ok\",\"data\":{\"list\":[]}}";
                }
                return "200 " + LIST_BODY;
            }
            @Override public String post(String path, String jsonBody) { return null; }
        };
        DownloadResourceDoor.clearCache();
        List<DownloadResourceDoor.Row> rows = DownloadResourceDoor.fetch(transport, "8897005422016611368", 0, 0);
        boolean askedV2 = false;
        for (String get : gets) if (get.startsWith(DownloadResourceDoor.PATH_V2 + "?")) askedV2 = true;
        assertTrue(gets.toString(), askedV2);
        assertFalse(rows.isEmpty());
    }

    /**
     * The live list endpoint refuses more than twenty rows a page: v1 answers
     * `{"code":400,"reason":"LIMIT_EXCEED","message":"Up to 20"}` and the positional call
     * `exceed limit`. Asking for 50 was a guaranteed refusal logged as "0 rows".
     */
    @Test
    public void noListCallEverAsksForMoreThanTwentyRows() {
        assertTrue(DownloadResourceDoor.resourceQuery("1", 0, 0, 0, 1, 50).contains("&perPage=20&"));
        assertTrue(DownloadResourceDoor.resourceQueryV1("1", 0, 0, 0, 1, 50).contains("&perPage=20&"));
        assertTrue(DownloadResourceDoor.resourceQuery("1", 0, 0, 0, 0, 100).contains("&perPage=20&"));
    }

    /** Purple Hearts 3316745909735673432: the source page in resourceLink, the film in downloadUrl. */
    @Test
    public void aRowWhoseResourceLinkIsAWebPageStillYieldsItsDownloadUrl() {
        String body = "{\"code\":0,\"data\":{\"list\":[{\"resourceId\":\"r1\",\"resolution\":1080,"
                + "\"size\":1580496280,\"se\":0,\"ep\":0,"
                + "\"resourceLink\":\"https://www.extto.com/watch/09357e20c488a4e7098f1e646f4693fe/x-1080P\","
                + "\"downloadUrl\":\"https://bcdn.hakunaymatata.com/resource/h265/9fe1d.mp4?sign=aa&t=1\"}]}}";
        List<DownloadResourceDoor.Row> rows = DownloadResourceDoor.rows(body);
        assertEquals(1, rows.size());
        assertEquals("https://bcdn.hakunaymatata.com/resource/h265/9fe1d.mp4?sign=aa&t=1", rows.get(0).url);
        assertEquals(1580496280L, rows.get(0).size);
    }

    /** When resourceLink is the film, it still wins - that is what the app's own bean copies. */
    @Test
    public void aRealResourceLinkStillBeatsDownloadUrl() {
        String body = "{\"code\":0,\"data\":{\"list\":[{\"resourceId\":\"r2\",\"resolution\":720,"
                + "\"size\":99,\"resourceLink\":\"https://bcdn.hakunaymatata.com/Search-Youtube/aa.mp4?sign=1\","
                + "\"downloadUrl\":\"https://bcdn.hakunaymatata.com/resource/h265/bb.mp4?sign=2\"}]}}";
        assertEquals("https://bcdn.hakunaymatata.com/Search-Youtube/aa.mp4?sign=1",
                DownloadResourceDoor.rows(body).get(0).url);
    }

    @Test
    public void onlyMediaUrlsCountAsMedia() {
        assertTrue(DownloadResourceDoor.looksLikeMedia("https://bcdn.hakunaymatata.com/Search-Youtube/aa.mp4?sign=1"));
        assertTrue(DownloadResourceDoor.looksLikeMedia("https://x.y/media/vone/2026/09/01/ab"));
        assertFalse(DownloadResourceDoor.looksLikeMedia("https://www.extto.com/watch/09357/x-1080P"));
        assertFalse(DownloadResourceDoor.looksLikeMedia("https://pbcdn.aoneroom.com/a.jpg"));
    }

    /** Rows carry who uploaded them and whether they need a paid member. */
    @Test
    public void aRowKnowsItsTierAndItsUploader() {
        String body = "{\"code\":0,\"data\":{\"list\":[{\"resourceId\":\"r\",\"resolution\":1080,"
                + "\"size\":1200000000,\"requireMemberType\":2,\"uploadBy\":\"Alice\","
                + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/aa.mp4?sign=1\"}]}}";
        DownloadResourceDoor.Row row = DownloadResourceDoor.rows(body).get(0);
        assertEquals(2, row.requireMemberType);
        assertEquals("Alice", row.uploadBy);
        assertFalse(row.free());
        assertTrue(row.brief(), row.brief().contains("vip2"));
        assertTrue(row.brief(), row.brief().contains("by Alice"));
    }

    /** The notice clip is flagged, not reported as a 824,720-byte film. */
    @Test
    public void theNoticeClipIsMarkedPoisoned() {
        String body = "{\"code\":0,\"data\":{\"list\":[{\"resourceId\":\"r\",\"resolution\":1080,"
                + "\"size\":824720,\"resourceLink\":\"https://macdn.aoneroom.com/other/2026/10/10/80da.mp4\"}]}}";
        DownloadResourceDoor.Row row = DownloadResourceDoor.rows(body).get(0);
        assertTrue(row.poisoned());
        assertTrue(row.brief(), row.brief().contains("poisoned"));
    }

    /**
     * On a free session a paid-only row is not an option: the sheet must not offer a 1080p chip
     * whose download can never start. All the rows here need a member, so nothing is picked.
     */
    @Test
    public void aPaidOnlyRowIsNotOfferedOnAFreeSession() {
        String body = "{\"code\":0,\"data\":{\"list\":[{\"resourceId\":\"r\",\"resolution\":1080,"
                + "\"size\":1200000000,\"requireMemberType\":2,"
                + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/aa.mp4?sign=1\"}]}}";
        java.util.List<DownloadResourceDoor.Row> rows = DownloadResourceDoor.rows(body);
        assertNotNull(DownloadResourceDoor.pick(rows, 0, 0, 1080));
        VipState.resetForTest();
        VipState.observe(2, Boolean.FALSE, null, "test");
        assertNull(DownloadResourceDoor.pick(rows, 0, 0, 1080));
        VipState.resetForTest();
    }

    /** With both on offer, the free 720p wins over a paid 1080p on a free session. */
    @Test
    public void theFreeRowIsPreferredToAPaidOneOnAFreeSession() {
        String body = "{\"code\":0,\"data\":{\"list\":["
                + "{\"resourceId\":\"paid\",\"resolution\":1080,\"size\":1200000000,\"requireMemberType\":2,"
                + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/aa.mp4?sign=1\"},"
                + "{\"resourceId\":\"free\",\"resolution\":720,\"size\":700000000,\"requireMemberType\":0,"
                + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/Search-Youtube/bb.mp4?sign=2\"}]}}";
        java.util.List<DownloadResourceDoor.Row> rows = DownloadResourceDoor.rows(body);
        VipState.resetForTest();
        VipState.observe(0, Boolean.FALSE, null, "test");
        DownloadResourceDoor.Row picked = DownloadResourceDoor.pick(rows, 0, 0, 1080);
        assertNotNull(picked);
        assertEquals("free", picked.resourceId);
        VipState.resetForTest();
        assertEquals("paid", DownloadResourceDoor.pick(rows, 0, 0, 1080).resourceId);
    }

    @Test
    public void claimBodyCarriesExactlyTheThreeFieldsTheAppSends() {
        assertEquals("{\"items\":[{\"subjectId\":\"7496591575569810240\","
                        + "\"resourceId\":\"8023551764634945256\",\"episode\":3}]}",
                DownloadResourceDoor.claimBody("7496591575569810240", "8023551764634945256", 3));
    }

    /** The bug from the field log: the cover's jpg is the first "url" in the body. */
    @Test
    public void resourceLinkBeatsTheCover() {
        assertEquals("https://bcdn.hakunaymatata.com/resource/h265/5522655757a105ff61e5c630a9e46c92.mp4?sign=cf7379&t=1796818464",
                DownloadResourceDoor.firstMediaUrl(REAL_BODY));
    }

    @Test
    public void aBodyWithOnlyACoverHasNoDownloadableLink() {
        String onlyCover = "{\"data\":{\"cover\":{\"url\":\"https://pbcdn.aoneroom.com/a5673.jpg\"},"
                + "\"items\":[{\"resourceId\":\"1\"}]}}";
        assertNull(DownloadResourceDoor.firstMediaUrl(onlyCover));
    }

    @Test
    public void sourceUrlIsUsedWhenResourceLinkIsEmpty() {
        String empty = "{\"items\":[{\"resourceId\":\"1\",\"resourceLink\":\"\","
                + "\"sourceUrl\":\"https://bcdn.hakunaymatata.com/v1/39992901/1226268/index.mp4\"}]}";
        assertEquals("https://bcdn.hakunaymatata.com/v1/39992901/1226268/index.mp4",
                DownloadResourceDoor.firstMediaUrl(empty));
    }

    @Test
    public void bareLinkIsStillFoundWhenNoDeclaredFieldIsPresent() {
        String bare = "{\"data\":{\"hls\":\"https://x/y/index.mpd\","
                + "\"files\":[\"https://bcdn.hakunaymatata.com/v1/39992901/1226268/index.mp4\"]}}";
        assertEquals("https://bcdn.hakunaymatata.com/v1/39992901/1226268/index.mp4",
                DownloadResourceDoor.firstMediaUrl(bare));
    }

    @Test
    public void imagesAreNeverFilms() {
        assertTrue(DownloadResourceDoor.looksLikeImage("https://pbcdn.aoneroom.com/x.jpg?sign=1"));
        assertTrue(DownloadResourceDoor.looksLikeImage("https://x/y.webp"));
        assertFalse(DownloadResourceDoor.looksLikeImage(
                "https://bcdn.hakunaymatata.com/resource/h265/5522.mp4?sign=cf7379"));
        assertFalse(DownloadResourceDoor.looksLikeImage(null));
        assertNull(DownloadResourceDoor.firstMediaUrl("{\"cover\":{\"url\":\"https://x/y.png\"}}"));
    }

    @Test
    public void rowFactsCarryTheNumbersThatDecideUsability() {
        String facts = DownloadResourceDoor.itemFacts(REAL_BODY);
        assertTrue(facts, facts.contains("linkType=1"));
        assertTrue(facts, facts.contains("size=1056082745"));
        assertTrue(facts, facts.contains("resolution=1080"));
        assertTrue(facts, facts.contains("episode=3"));
        assertEquals("no body", DownloadResourceDoor.itemFacts(null));
    }

    @Test
    public void bodyPreviewIsShortEnoughToLog() {
        String preview = DownloadResourceDoor.bodyPreview(REAL_BODY);
        assertTrue(preview, preview.length() <= 401);
        assertTrue("the field names must survive the trim", preview.contains("\"resourceLink\""));
        String longBody = "{\"x\":\"" + new String(new char[600]).replace('\0', 'a') + "\"}";
        assertEquals(401, DownloadResourceDoor.bodyPreview(longBody).length());
        assertEquals("no body", DownloadResourceDoor.bodyPreview(null));
        assertEquals("no body", DownloadResourceDoor.bodyPreview(""));
    }

    @Test
    public void firstResourceIdReadsTheIdTheClaimNeeds() {
        assertEquals("8023551764634945256", DownloadResourceDoor.firstResourceId(REAL_BODY));
        assertNull(DownloadResourceDoor.firstResourceId("{\"code\":0}"));
    }

    /** The whole sequence, with a transport that records what was asked for. */
    @Test
    public void probeAsksV2ThenClaimsThenAsksAgain() {
        final List<String> gets = new ArrayList<String>();
        final List<String> posts = new ArrayList<String>();
        DownloadResourceDoor.Transport transport = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) {
                gets.add(pathAndQuery);
                return "200 " + REAL_BODY;
            }

            @Override public String post(String path, String jsonBody) {
                posts.add(path + " " + jsonBody);
                return "200 {\"code\":0,\"data\":{\"nextDlType\":0}}";
            }
        };

        DownloadResourceDoor.Result result = DownloadResourceDoor.probe(
                transport, "7496591575569810240", 0, 0);

        assertEquals(2, gets.size());
        assertTrue(gets.get(0).startsWith(DownloadResourceDoor.PATH_V2 + "?"));
        assertTrue(gets.get(0).contains("isVip=true"));
        assertEquals(1, posts.size());
        assertTrue(posts.get(0).startsWith(DownloadResourceDoor.PATH_START + " "));
        assertTrue(posts.get(0).contains("\"episode\":0"));
        assertEquals("200", result.claimLog.substring(0, 3));
        assertTrue(result.urlLog, result.urlLog.startsWith("bcdn.hakunaymatata.com/"));
        assertTrue(result.v2Log, result.v2Log.contains("bcdn.hakunaymatata.com"));
        assertTrue(result.factsLog, result.factsLog.contains("size=1056082745"));
        assertFalse(result.bodyLog.contains("\n"));
    }

    @Test
    public void probeSaysSoWhenThereIsNoLinkRatherThanBlamingTheNetwork() {
        DownloadResourceDoor.Transport transport = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) {
                return "200 {\"code\":0,\"data\":{\"cover\":{\"url\":\"https://x/y.jpg\"}}}";
            }
            @Override public String post(String path, String jsonBody) {
                throw new AssertionError("must not claim without a resourceId");
            }
        };
        DownloadResourceDoor.Result result = DownloadResourceDoor.probe(transport, "123", 0, 0);
        assertEquals("200 no downloadable link", result.v2Log);
        assertEquals("skipped, no resourceId in the v2 body", result.claimLog);
        assertNull(result.url);
    }

    @Test
    public void probeSurvivesATransportThatAnswersNothing() {
        DownloadResourceDoor.Transport dead = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) { return null; }
            @Override public String post(String path, String jsonBody) { return null; }
        };
        DownloadResourceDoor.Result result = DownloadResourceDoor.probe(dead, "123", 1, 1);
        assertEquals("no answer no downloadable link", result.v2Log);
        assertEquals("skipped, no resourceId in the v2 body", result.claimLog);
    }

    /** The shape of the answer the field log actually showed: a list, five rows, cover first. */
    private static final String LIST_BODY = "{\"code\":0,\"message\":\"ok\",\"data\":{"
            + "\"pager\":{\"hasMore\":false,\"page\":\"1\",\"perPage\":10,\"totalCount\":5},"
            + "\"cover\":{\"url\":\"https://pbcdn.aoneroom.com/cover.jpg\"},"
            + "\"list\":["
            + "{\"episode\":0,\"title\":\"San Andreas-360P\",\"resourceId\":\"r360\",\"linkType\":2,"
            + "\"resolution\":360,\"size\":227102823,"
            + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/aaa.mp4?sign=a&t=1\"},"
            + "{\"episode\":0,\"title\":\"San Andreas-480P\",\"resourceId\":\"r480\",\"linkType\":2,"
            + "\"resolution\":480,\"size\":330000000,"
            + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/bbb.mp4?sign=b&t=1\"},"
            + "{\"episode\":0,\"title\":\"San Andreas-720P\",\"resourceId\":\"r720\",\"linkType\":2,"
            + "\"resolution\":720,\"size\":510000000,"
            + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/ccc.mp4?sign=c&t=1\"},"
            + "{\"episode\":0,\"title\":\"San Andreas-1080P\",\"resourceId\":\"r1080\",\"linkType\":2,"
            + "\"resolution\":1080,\"size\":1000156881,"
            + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/ddd.mp4?sign=d&t=1\"},"
            + "{\"episode\":0,\"title\":\"San Andreas-2160P\",\"resourceId\":\"r2160\",\"linkType\":2,"
            + "\"resolution\":2160,\"size\":3000000000,"
            + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/eee.mp4?sign=e&t=1\"}"
            + "]}}";

    @Test
    public void everyRowOfTheListIsRead() {
        List<DownloadResourceDoor.Row> rows = DownloadResourceDoor.rows(LIST_BODY);
        assertEquals(5, rows.size());
        assertEquals(360, rows.get(0).resolution);
        assertEquals(227102823L, rows.get(0).size);
        assertEquals("r360", rows.get(0).resourceId);
        assertEquals(2, rows.get(0).linkType);
        assertEquals(2160, rows.get(4).resolution);
        for (DownloadResourceDoor.Row row : rows) assertFalse(row.url.contains(".jpg"));
    }

    @Test
    public void theRequestedHeightWinsAndGaplesslyDegrades() {
        assertEquals(1080, DownloadResourceDoor.resolveFrom(LIST_BODY, 0, 0, 1080).resolution);
        assertEquals(2160, DownloadResourceDoor.resolveFrom(LIST_BODY, 0, 0, 2160).resolution);
        assertEquals("900p asks for the best below it", 720,
                DownloadResourceDoor.resolveFrom(LIST_BODY, 0, 0, 900).resolution);
        assertEquals("300p asks for the nearest above", 360,
                DownloadResourceDoor.resolveFrom(LIST_BODY, 0, 0, 300).resolution);
        assertEquals("no height at all stops at 1080p", 1080,
                DownloadResourceDoor.resolveFrom(LIST_BODY, 0, 0, 0).resolution);
        assertNull(DownloadResourceDoor.resolveFrom("{\"data\":{\"list\":[]}}", 0, 0, 1080));
    }

    @Test
    public void theChosenRowIsTheOneThatGetsFetched() {
        DownloadResourceDoor.clearCache();
        final int[] calls = new int[1];
        DownloadResourceDoor.Transport transport = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) { calls[0]++; return "200 " + LIST_BODY; }
            @Override public String post(String path, String jsonBody) { return null; }
        };
        DownloadResourceDoor.Row row = DownloadResourceDoor.resolve(transport, "8897005422016611368", 0, 0, 1080);
        assertEquals(1000156881L, row.size);
        assertEquals("https://bcdn.hakunaymatata.com/resource/h265/ddd.mp4?sign=d&t=1", row.url);
        assertEquals(1, calls[0]);
        // The downloader asks for one range at a time; the second ask must not cost a list call.
        DownloadResourceDoor.resolve(transport, "8897005422016611368", 0, 0, 1080);
        DownloadResourceDoor.resolve(transport, "8897005422016611368", 0, 0, 360);
        assertEquals(1, calls[0]);
        DownloadResourceDoor.clearCache();
        DownloadResourceDoor.resolve(transport, "8897005422016611368", 0, 0, 1080);
        assertEquals(2, calls[0]);
        DownloadResourceDoor.clearCache();
    }

    @Test
    public void anEmptyAnswerIsCachedTooAndResolvesToNothing() {
        DownloadResourceDoor.clearCache();
        final int[] calls = new int[1];
        DownloadResourceDoor.Transport empty = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) { calls[0]++; return "200 {\"code\":0,\"data\":{}}"; }
            @Override public String post(String path, String jsonBody) { return null; }
        };
        assertNull(DownloadResourceDoor.resolve(empty, "1", 0, 0, 1080));
        int firstPass = calls[0];
        assertTrue("the ladder must actually ask: " + firstPass, firstPass >= 4);
        // Then nothing: a refusal is remembered, so a second resolve costs no call at all.
        assertNull(DownloadResourceDoor.resolve(empty, "1", 0, 0, 1080));
        assertEquals(firstPass, calls[0]);
        DownloadResourceDoor.clearCache();
    }

    /** A series list is one row per episode; the coordinate, not the height, picks the file. */
    private static final String SERIES_BODY = "{\"code\":0,\"data\":{\"pager\":{\"hasMore\":true,"
            + "\"page\":\"1\",\"perPage\":10,\"totalCount\":22},\"list\":["
            + "{\"episode\":101,\"se\":1,\"ep\":12,\"resolution\":360,\"size\":75891283,"
            + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/e12.mp4?sign=1&t=1\"},"
            + "{\"episode\":102,\"se\":1,\"ep\":13,\"resolution\":360,\"size\":88123456,"
            + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/e13.mp4?sign=2&t=1\"},"
            + "{\"episode\":103,\"se\":1,\"ep\":14,\"resolution\":720,\"size\":117139302,"
            + "\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource/h265/e14.mp4?sign=3&t=1\"}"
            + "]}}";

    /** The sheet's own answer is a list call's answer: keep it, and no second call is needed. */
    @Test
    public void theAppsOwnAnswerIsEnoughToServeFrom() throws Exception {
        DownloadResourceDoor.clearCache();
        org.json.JSONObject data = new org.json.JSONObject(SERIES_BODY);
        org.json.JSONArray list = data.getJSONObject("data").getJSONArray("list");
        assertEquals(3, DownloadResourceDoor.observe("77", list));
        DownloadResourceDoor.Transport dead = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) { throw new IllegalStateException("no network"); }
            @Override public String post(String path, String jsonBody) { throw new IllegalStateException("no network"); }
        };
        DownloadResourceDoor.Row row = DownloadResourceDoor.resolve(dead, "77", 1, 14, 720);
        assertNotNull(row);
        assertEquals(117139302L, row.size);
        assertTrue(row.url.endsWith("e14.mp4?sign=3&t=1"));
        DownloadResourceDoor.clearCache();
    }

    /** Quality chips live under a container row; reading only the top level learned nothing. */
    /** A cover url is in the same bean; it is not a row. */
    @Test
    public void aPosterIsNotARow() throws Exception {
        DownloadResourceDoor.clearCache();
        org.json.JSONArray list = new org.json.JSONArray(
                "[{\"resolution\":1080,\"size\":99,\"url\":\"https://bcdn/cover.jpg\"},"
                + "{\"resolution\":1080,\"size\":1000156881,\"resourceLink\":\"https://bcdn/x/1080.mp4?s=2\"}]");
        assertEquals(1, DownloadResourceDoor.observe("89", list));
        assertTrue(DownloadResourceDoor.looksLikeAnImage("https://bcdn/cover.jpg?x=1"));
        DownloadResourceDoor.clearCache();
    }

    @Test
    public void qualityChipsUnderAContainerAreLearned() throws Exception {
        DownloadResourceDoor.clearCache();
        org.json.JSONArray list = new org.json.JSONArray(
                "[{\"resolution\":0,\"se\":0,\"ep\":0,\"resolutions\":["
                + "{\"resolution\":480,\"size\":254468988,\"resourceLink\":\"https://bcdn/x/480.mp4?s=1\"},"
                + "{\"resolution\":1080,\"size\":1000156881,\"resourceLink\":\"https://bcdn/x/1080.mp4?s=2\"}]}]");
        assertEquals(2, DownloadResourceDoor.observe("88", list));
        DownloadResourceDoor.Transport dead = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) { throw new IllegalStateException("no network"); }
            @Override public String post(String path, String jsonBody) { throw new IllegalStateException("no network"); }
        };
        DownloadResourceDoor.Row best = DownloadResourceDoor.resolve(dead, "88", 0, 0, 1080);
        assertNotNull(best);
        assertEquals(1000156881L, best.size);
        assertTrue(best.url.endsWith("1080.mp4?s=2"));
        DownloadResourceDoor.clearCache();
    }

    /** A chip with no size still describes a file; the sized row of the same height wins. */
    @Test
    public void aSizedRowBeatsAnUnsizedOneAtTheSameHeight() {
        String body = "{\"data\":{\"list\":["
                + "{\"se\":0,\"ep\":0,\"resolution\":720,\"size\":0,\"resourceLink\":\"https://bcdn/a/720.mp4?s=1\"},"
                + "{\"se\":0,\"ep\":0,\"resolution\":720,\"size\":633638194,\"resourceLink\":\"https://bcdn/a/720b.mp4?s=2\"}]}}";
        DownloadResourceDoor.Row row = DownloadResourceDoor.resolveFrom(body, 0, 0, 720);
        assertEquals(633638194L, row.size);
    }

    @Test
    public void mergingPrefersTheNewestCopyOfARow() {
        DownloadResourceDoor.Row oldRow = new DownloadResourceDoor.Row("r", "https://x/a.mp4?s=1", 360, 10, 0, 2, 0, 0);
        DownloadResourceDoor.Row fresh = new DownloadResourceDoor.Row("r", "https://x/a.mp4?s=1", 360, 99, 0, 2, 0, 0);
        java.util.List<DownloadResourceDoor.Row> merged = DownloadResourceDoor.merge(
                java.util.Collections.singletonList(oldRow), java.util.Collections.singletonList(fresh));
        assertEquals(1, merged.size());
        assertEquals(99L, merged.get(0).size);
    }

    @Test
    public void anEpisodeGetsItsOwnRowAndNotTheFirstOne() {
        DownloadResourceDoor.Row row = DownloadResourceDoor.resolveFrom(SERIES_BODY, 1, 13, 360);
        assertEquals(88123456L, row.size);
        assertTrue(row.url.endsWith("e13.mp4?sign=2&t=1"));
        assertEquals("s1e13 360p 88123456B", row.brief());
        DownloadResourceDoor.Row later = DownloadResourceDoor.resolveFrom(SERIES_BODY, 1, 14, 720);
        assertEquals(117139302L, later.size);
    }

    @Test
    public void anEpisodeWithNoRowIsRefusedRatherThanFilledWithAnotherEpisode() {
        assertNull(DownloadResourceDoor.resolveFrom(SERIES_BODY, 1, 20, 360));
        assertNull(DownloadResourceDoor.resolveFrom(SERIES_BODY, 2, 1, 1080));
    }

    @Test
    public void aMovieStillResolvesWhenItsRowsCarryNoCoordinate() {
        assertNotNull(DownloadResourceDoor.resolveFrom(LIST_BODY, 0, 0, 1080));
        assertEquals(1080, DownloadResourceDoor.resolveFrom(LIST_BODY, 0, 0, 1080).resolution);
    }

    @Test
    public void rowsLogNamesEveryQualityTheCatalogueOffers() {
        String log = DownloadResourceDoor.rowsLog(LIST_BODY);
        assertTrue(log, log.contains("360p 227102823B"));
        assertTrue(log, log.contains("1080p 1000156881B"));
        assertTrue(log, log.contains("2160p 3000000000B"));
        assertTrue(DownloadResourceDoor.rowsLog(SERIES_BODY).contains("s1e12 360p 75891283B"));
        assertEquals("no rows", DownloadResourceDoor.rowsLog("{}"));
    }

    @Test
    public void theQualitiesTheCatalogueHasAreKnownPerCoordinate() {
        java.util.Set<Integer> movie = DownloadResourceDoor.qualitiesFor(LIST_BODY, 0, 0);
        assertEquals(java.util.Arrays.asList(360, 480, 720, 1080, 2160),
                new java.util.ArrayList<Integer>(new java.util.TreeSet<Integer>(movie)));
        assertEquals(java.util.Collections.singleton(360),
                DownloadResourceDoor.qualitiesFor(SERIES_BODY, 1, 13));
        assertEquals(java.util.Collections.singleton(720),
                DownloadResourceDoor.qualitiesFor(SERIES_BODY, 1, 14));
        assertNull("an episode this page does not cover is not evidence of anything",
                DownloadResourceDoor.qualitiesFor(SERIES_BODY, 1, 20));
    }

    /** With no list to consult, nothing may be pruned: silence is not proof. */
    @Test
    public void anUnknownCoordinateLeavesTheRowsAlone() throws Exception {
        DownloadResourceDoor.clearCache();
        try {
            org.json.JSONObject data = new org.json.JSONObject(
                    "{\"list\":[{\"se\":9,\"ep\":9,\"resolution\":1080,\"size\":5,\"resourceLink\":\"https://x/y.mp4\"}]}");
            assertEquals(0, DownloadResourceMetadata.pruneUnservable(data, "no-such-subject"));
            assertEquals(1, data.optJSONArray("list").length());
        } finally {
            DownloadResourceDoor.clearCache();
        }
    }

    /**
     * The distinction behind the 45-second tap: a 403/404 is a decision, a 503 is a bad minute.
     * This is what keeps the retry loop from spending 5.6 s per dead URL and 34 s per host sweep.
     */
    @Test
    public void aDecisionIsNotWorthRetrying() {
        assertTrue(new DashFile.CdnFailure(403, "u").permanent());
        assertTrue(new DashFile.CdnFailure(404, "u").permanent());
        assertTrue(new DashFile.CdnFailure(410, "u").permanent());
        assertFalse(new DashFile.CdnFailure(500, "u").permanent());
        assertFalse(new DashFile.CdnFailure(503, "u").permanent());
        assertFalse(new DashFile.CdnFailure(408, "u").permanent());
        assertFalse(new DashFile.CdnFailure(429, "u").permanent());
    }

    /** DashServer.isManifestMissing() reads this message; the wording is part of the contract. */
    @Test
    public void theFailureStillReadsLikeAnHttpStatus() {
        IOException failure = new DashFile.CdnFailure(404, "https://sbcdn7.hakunaymatata.com/hls/x/index.mpd");
        assertEquals("HTTP 404 for https://sbcdn7.hakunaymatata.com/hls/x/index.mpd", failure.getMessage());
    }

    /**
     * The window the mod asks for, copied from its own log (2026-12-13, 37 calls, all answered).
     *
     * A movie is one row - `perPage=1&pagerMode=0&startPosition=1&endPosition=1`; a series is ten
     * episodes - `perPage=20&pagerMode=1` with `startPosition=1&endPosition=10` for the first ten
     * and `11&20` for the second. Asking for `endPosition=20` on a movie, or on episode 3 of a
     * ten-episode season, is the window that produced `code:406 "find no content"`.
     */
    @Test
    public void aMovieIsAskedForAsASingleRow() {
        String q = DownloadResourceDoor.resourceQueryFor("8897005422016611368", 0, 0, 0);
        assertTrue(q, q.contains("perPage=1&"));
        assertTrue(q, q.contains("startPosition=1&endPosition=1&pagerMode=0"));
        assertTrue(q, q.contains("se=1&epFrom=1&epTo=1"));
        assertTrue(q, q.contains("resolution=0"));
    }

    @Test
    public void aSeriesIsAskedForInWindowsOfTen() {
        String first = DownloadResourceDoor.resourceQueryFor("461003222409434144", 1080, 2, 3);
        assertTrue(first, first.contains("perPage=20&"));
        assertTrue(first, first.contains("startPosition=1&endPosition=10&pagerMode=1"));
        assertTrue(first, first.contains("resolution=1080"));
        assertTrue(first, first.contains("se=2"));

        String second = DownloadResourceDoor.resourceQueryFor("461003222409434144", 360, 2, 14);
        assertTrue(second, second.contains("startPosition=11&endPosition=20&pagerMode=1"));

        String twenty = DownloadResourceDoor.resourceQueryFor("461003222409434144", 480, 2, 20);
        assertTrue(twenty, twenty.contains("startPosition=11&endPosition=20&pagerMode=1"));

        assertEquals(11, DownloadResourceDoor.windowStartFor(2, 20));
        assertEquals(10, DownloadResourceDoor.windowEndFor(2, 1));
    }
}
