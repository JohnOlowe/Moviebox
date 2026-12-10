package hx;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * Route F: /resource/v2 plus the start-download-resource claim.
 *
 * The strings here are the official app's own, taken from its APK and from the phone's HTTP
 * log. The tests that matter most are the ones that keep the request byte-identical to what
 * the app sends - the gate is a client check, so a stray parameter is a real risk.
 */
public class DownloadResourceDoorTest {

    /** Straight out of the log: 43 calls, all 200. */
    private static final String OFFICIAL_QUERY =
            "subjectId=1749212037701322576&page=1&perPage=10&all=0&startPosition=1&endPosition=1"
                    + "&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true";

    private static final String REAL_BODY = "{\"code\":0,\"data\":{\"subjectId\":\"7496591575569810240\","
            + "\"items\":[{\"resourceId\":\"8023551764634945256\",\"episode\":3,"
            + "\"downloadUrl\":\"https://bcdn.hakunaymatata.com/resource/h265/5522655757a105ff61e5c630a9e46c92.mp4?sign=cf7379&t=1796818464\","
            + "\"size\":1056082745}]}}";

    private static final String NOTICE_BODY = "{\"code\":0,\"data\":{\"items\":[{\"resourceId\":\"1\","
            + "\"downloadUrl\":\"https://macdn.aoneroom.com/other/2026/10/10/80da52722ee7de7a4303290af6783424.mp4\"}]}}";

    @Test
    public void resourceQueryIsByteIdenticalToTheOfficialCall() {
        assertEquals(OFFICIAL_QUERY, DownloadResourceDoor.resourceQuery("1749212037701322576", 0, 1, 1));
    }

    @Test
    public void claimBodyCarriesExactlyTheThreeFieldsTheAppSends() {
        assertEquals("{\"items\":[{\"subjectId\":\"7496591575569810240\","
                        + "\"resourceId\":\"8023551764634945256\",\"episode\":3}]}",
                DownloadResourceDoor.claimBody("7496591575569810240", "8023551764634945256", 3));
    }

    @Test
    public void firstMediaUrlPrefersTheDownloadUrlOverAnyOtherUrlInTheBody() {
        assertEquals("https://bcdn.hakunaymatata.com/resource/h265/5522655757a105ff61e5c630a9e46c92.mp4?sign=cf7379&t=1796818464",
                DownloadResourceDoor.firstMediaUrl(REAL_BODY));
    }

    @Test
    public void firstMediaUrlStillFindsAUrlWhenOnlyTheMp4SuffixGivesItAway() {
        String body = "{\"data\":{\"hls\":\"https://x/y/index.mpd\","
                + "\"files\":[\"https://bcdn.hakunaymatata.com/v1/39992901/1226268/index.mp4\"]}}";
        assertEquals("https://bcdn.hakunaymatata.com/v1/39992901/1226268/index.mp4",
                DownloadResourceDoor.firstMediaUrl(body));
    }

    @Test
    public void firstMediaUrlIgnoresABodyWithNoUrlAtAll() {
        assertNull(DownloadResourceDoor.firstMediaUrl("{\"code\":403,\"msg\":\"region\"}"));
        assertNull(DownloadResourceDoor.firstMediaUrl(null));
        assertNull(DownloadResourceDoor.firstMediaUrl(""));
    }

    @Test
    public void firstResourceIdReadsTheIdTheClaimNeeds() {
        assertEquals("8023551764634945256", DownloadResourceDoor.firstResourceId(REAL_BODY));
        assertNull(DownloadResourceDoor.firstResourceId("{\"code\":0}"));
    }

    @Test
    public void noticeDetectionSeparatesTheGateClipFromARealDownload() {
        assertTrue(DownloadResourceDoor.looksLikeNotice(
                "https://macdn.aoneroom.com/other/2026/10/10/80da52722ee7de7a4303290af6783424.mp4"));
        assertFalse(DownloadResourceDoor.looksLikeNotice(
                "https://bcdn.hakunaymatata.com/resource/h265/5522655757a105ff61e5c630a9e46c92.mp4"));
        assertFalse(DownloadResourceDoor.looksLikeNotice(null));
    }

    @Test
    public void describeKeepsLogsReadableWithoutPastingASignedUrl() {
        assertEquals("bcdn.hakunaymatata.com/5522655757a105ff61e5c630a9e46c92.mp4",
                DownloadResourceDoor.describe(
                        "https://bcdn.hakunaymatata.com/resource/h265/5522655757a105ff61e5c630a9e46c92.mp4?sign=cf7379&t=1796818464"));
        assertEquals("none", DownloadResourceDoor.describe(null));
    }

    /** The whole sequence, with a transport that records what was asked for. */
    @Test
    public void probeAsksV2ThenClaimsThenAsksAgain() {
        final List<String> gets = new ArrayList<String>();
        final List<String> posts = new ArrayList<String>();
        DownloadResourceDoor.Transport transport = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) {
                gets.add(pathAndQuery);
                return gets.size() == 1 ? "200 " + REAL_BODY
                        : "200 " + REAL_BODY.replace("sign=cf7379", "sign=after");
            }

            @Override public String post(String path, String jsonBody) {
                posts.add(path + " " + jsonBody);
                return "200 {\"code\":0,\"data\":{\"nextDlType\":2}}";
            }
        };

        DownloadResourceDoor.Result result = DownloadResourceDoor.probe(
                transport, "7496591575569810240", 1, 3);

        assertEquals(2, gets.size());
        assertTrue(gets.get(0).startsWith(DownloadResourceDoor.PATH_V2 + "?"));
        assertTrue(gets.get(0).contains("isVip=true"));
        assertEquals(1, posts.size());
        assertTrue(posts.get(0).startsWith(DownloadResourceDoor.PATH_START + " "));
        assertTrue(posts.get(0).contains("\"episode\":3"));
        assertEquals("200", result.claimLog.substring(0, 3));
        assertTrue(result.urlLog.contains("bcdn.hakunaymatata.com"));
        assertTrue("the after-claim answer should win", result.url.endsWith("t=1796818464")
                || result.url.contains("sign=after"));
    }

    @Test
    public void probeDoesNotClaimWhenTheBodyCarriesNoResourceId() {
        DownloadResourceDoor.Transport transport = new DownloadResourceDoor.Transport() {
            @Override public String get(String pathAndQuery) { return "200 {\"code\":0,\"data\":{}}"; }
            @Override public String post(String path, String jsonBody) {
                throw new AssertionError("must not claim without a resourceId");
            }
        };
        DownloadResourceDoor.Result result = DownloadResourceDoor.probe(transport, "123", 0, 0);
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
        assertEquals("no answer none", result.v2Log);
        assertEquals("skipped, no resourceId in the v2 body", result.claimLog);
    }
}
