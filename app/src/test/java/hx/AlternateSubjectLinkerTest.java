package hx;

import org.junit.Test;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * Route B: when the catalogue refuses our subject, find the door that still serves the file.
 *
 * These are the shapes the real endpoints return, trimmed to the fields the linker reads.
 * The point of each test is that a notice clip must never be mistaken for a file, and that a
 * trailer-only twin must never win just because it has the same title.
 */
public class AlternateSubjectLinkerTest {

    /** Notice clips, straight out of the field logs. */
    private static final String NOTICE_MP4 =
            "https://macdn.aoneroom.com/other/2026/10/10/80da52722ee7de7a4303290af6783424.mp4";
    private static final String REAL_MP4 =
            "https://bcdn.hakunaymatata.com/v1/39992901/1226268/index.mp4?sign=abc&expires=1";

    private static final class Stub implements AlternateSubjectLinker.Fetcher {
        final Map<String, String> details = new LinkedHashMap<String, String>();
        final Map<String, String> resources = new LinkedHashMap<String, String>();
        String searchBody = "{}";
        int searchCalls, detailCalls, resourceCalls;
        final List<String> probed = new ArrayList<String>();

        @Override public String search(String keyword, int subjectType) {
            searchCalls++;
            return searchBody;
        }

        @Override public String detail(String subjectId) {
            detailCalls++;
            return details.get(subjectId);
        }

        @Override public String resource(String subjectId, int se, int ep, int resolution) {
            resourceCalls++;
            probed.add(subjectId);
            return resources.get(subjectId);
        }
    }

    private static String resource(String subjectId, int se, int ep, long size, String link) {
        return "{\"code\":0,\"message\":\"ok\",\"data\":{\"subjectId\":\"" + subjectId + "\",\"list\":[{"
                + "\"se\":" + se + ",\"ep\":" + ep + ",\"resolution\":1080,\"size\":" + size
                + ",\"resourceLink\":\"" + link + "\"}]}}";
    }

    private static String detail(String subjectId, String title, int type, String detectorDownloadUrl, long firstSize) {
        String detectors = "";
        if (detectorDownloadUrl != null) {
            detectors = ",\"resourceDetectors\":[{\"se\":1,\"ep\":1,\"resolution\":1080"
                    + ",\"firstSize\":" + firstSize + ",\"totalSize\":" + firstSize
                    + ",\"downloadUrl\":\"" + detectorDownloadUrl + "\"}]";
        }
        return "{\"code\":0,\"message\":\"ok\",\"data\":{\"subjectId\":\"" + subjectId + "\",\"title\":\"" + title
                + "\",\"subjectType\":" + type + detectors + "}}";
    }

    private static String searchTwoTwins(String title) {
        return searchTwoTwins(title, 1);
    }

    private static String searchTwoTwins(String title, int subjectType) {
        return "{\"code\":0,\"data\":{\"results\":[{\"subjects\":["
                + "{\"subjectId\":\"111\",\"title\":\"" + title + "\",\"subjectType\":" + subjectType + "},"
                + "{\"subjectId\":\"222\",\"title\":\"" + title + "\",\"subjectType\":" + subjectType + "}"
                + "]}]}}";
    }

    @Test public void ownDetailDownloadUrlWinsAndSkipsSearch() {
        Stub stub = new Stub();
        stub.details.put("900", detail("900", "The Firm", 1, REAL_MP4, 1_580_496_280L));
        AlternateSubjectLinker.clearCache();

        AlternateSubjectLinker.Link link = AlternateSubjectLinker.resolve(stub, "900", 1, 1, 1080);

        assertEquals("detail", link.how);
        assertEquals("900", link.subjectId);
        assertEquals(1_580_496_280L, link.size);
        assertEquals(0, stub.searchCalls);       // no second subject needed
        assertEquals(0, stub.resourceCalls);
        assertTrue(link.usable());
    }

    @Test public void noticeTwinIsSkippedAndRealTwinIsUsed() {
        Stub stub = new Stub();
        stub.details.put("900", detail("900", "Campus Drivers", 2, null, 0L));
        stub.searchBody = searchTwoTwins("Campus Drivers", 2);
        // 111 is the trailer-only twin: same title, only a notice clip.
        stub.resources.put("111", resource("111", 1, 1, 824_720L, NOTICE_MP4));
        // 222 owns the real episode.
        stub.resources.put("222", resource("222", 1, 1, 1_204_000_000L, REAL_MP4));
        AlternateSubjectLinker.clearCache();

        AlternateSubjectLinker.Link link = AlternateSubjectLinker.resolve(stub, "900", 1, 1, 1080);

        assertEquals("twin", link.how);
        assertEquals("222", link.subjectId);
        assertEquals(1_204_000_000L, link.size);
        assertEquals(REAL_MP4, link.origin);
        assertEquals(java.util.Arrays.asList("111", "222"), stub.probed);
    }

    @Test public void noticeOnlyCatalogueResolvesNothing() {
        Stub stub = new Stub();
        stub.details.put("900", detail("900", "Purple Hearts", 1, NOTICE_MP4, 824_720L));
        stub.searchBody = searchTwoTwins("Purple Hearts");
        stub.resources.put("111", resource("111", 0, 0, 824_720L, NOTICE_MP4));
        stub.resources.put("222", resource("222", 0, 0, 824_720L, NOTICE_MP4));
        AlternateSubjectLinker.clearCache();

        assertNull(AlternateSubjectLinker.resolve(stub, "900", 0, 0, 1080));
    }

    @Test public void resolutionFailureIsCachedSoTheThreadIsNotPaidTwice() {
        Stub stub = new Stub();
        stub.details.put("900", detail("900", "Unknown Title", 1, null, 0L));
        stub.searchBody = searchTwoTwins("Unknown Title");
        stub.resources.put("111", resource("111", 1, 1, 824_720L, NOTICE_MP4));
        stub.resources.put("222", resource("222", 1, 1, 824_720L, NOTICE_MP4));
        AlternateSubjectLinker.clearCache();

        assertNull(AlternateSubjectLinker.resolve(stub, "900", 1, 1, 1080));
        int afterFirst = stub.detailCalls + stub.searchCalls + stub.resourceCalls;
        assertNull(AlternateSubjectLinker.resolve(stub, "900", 1, 1, 1080));
        int afterSecond = stub.detailCalls + stub.searchCalls + stub.resourceCalls;

        assertEquals("a cached miss must not re-probe the catalogue", afterFirst, afterSecond);
    }

    @Test public void twinMustShareTheExactTitleAndType() {
        Stub stub = new Stub();
        stub.details.put("900", detail("900", "Big Little Lies", 2, null, 0L));
        // One same-title movie (wrong type), one near-title series, one exact series.
        stub.searchBody = "{\"code\":0,\"data\":{\"results\":[{\"subjects\":["
                + "{\"subjectId\":\"111\",\"title\":\"Big Little Lies\",\"subjectType\":1},"
                + "{\"subjectId\":\"222\",\"title\":\"Big Little Lies Season 2\",\"subjectType\":2},"
                + "{\"subjectId\":\"333\",\"title\":\"Big Little Lies\",\"subjectType\":2}"
                + "]}]}}";
        stub.resources.put("333", resource("333", 2, 3, 900_000_000L, REAL_MP4));
        AlternateSubjectLinker.clearCache();

        AlternateSubjectLinker.Link link = AlternateSubjectLinker.resolve(stub, "900", 2, 3, 1080);

        assertEquals("333", link.subjectId);
        assertEquals(java.util.Collections.singletonList("333"), stub.probed);
    }

    @Test public void perQualityDetectorsGiveEachRowItsOwnSize() {
        Stub stub = new Stub();
        // One subject, three real per-file detectors. Before this fix every quality row was
        // stamped with whichever detector was read first - the "same size on every row" bug.
        stub.details.put("900", "{\"code\":0,\"data\":{\"subjectId\":\"900\",\"title\":\"The Firm\",\"subjectType\":1,"
                + "\"resourceDetectors\":["
                + "{\"se\":0,\"ep\":0,\"resolution\":480,\"firstSize\":200000000,\"downloadUrl\":\"" + REAL_MP4 + "\"},"
                + "{\"se\":0,\"ep\":0,\"resolution\":720,\"firstSize\":300000000,\"downloadUrl\":\"" + REAL_MP4 + "\"},"
                + "{\"se\":0,\"ep\":0,\"resolution\":1080,\"firstSize\":400000000,\"downloadUrl\":\"" + REAL_MP4 + "\"}"
                + "]}}");
        AlternateSubjectLinker.clearCache();

        assertEquals(200_000_000L, AlternateSubjectLinker.resolve(stub, "900", 0, 0, 480).size);
        AlternateSubjectLinker.clearCache();
        assertEquals(300_000_000L, AlternateSubjectLinker.resolve(stub, "900", 0, 0, 720).size);
        AlternateSubjectLinker.clearCache();
        assertEquals(400_000_000L, AlternateSubjectLinker.resolve(stub, "900", 0, 0, 1080).size);
    }

    @Test public void anEpisodeRowMayBeSizedByAnUnqualifiedDetector() {
        Stub stub = new Stub();
        // Episode rows are alone at their (se, ep), so a detector without a resolution field
        // still describes that one file. Refusing it here is what made every series report 0.
        stub.details.put("900", "{\"code\":0,\"data\":{\"subjectId\":\"900\",\"title\":\"Campus Drivers\","
                + "\"subjectType\":2,\"resourceDetectors\":[{\"se\":1,\"ep\":4,"
                + "\"firstSize\":205000000,\"downloadUrl\":\"" + REAL_MP4 + "\"}]}}");
        AlternateSubjectLinker.clearCache();

        AlternateSubjectLinker.Link link = AlternateSubjectLinker.resolve(stub, "900", 1, 4, 720, true);

        assertEquals(205_000_000L, link.size);
        assertEquals("detail", link.how);
    }

    @Test public void unqualifiedDetectorsDoNotSizeEveryEpisodeAlike() {
        Stub stub = new Stub();
        // Three detectors, none of which says which episode it belongs to. Matching them on se/ep
        // alone made every episode in the sheet report the same 205 MB (field log, 2026-12-09).
        stub.details.put("900", "{\"code\":0,\"data\":{\"subjectId\":\"900\",\"title\":\"Campus Drivers\","
                + "\"subjectType\":2,\"resourceDetectors\":["
                + "{\"firstSize\":205000000,\"downloadUrl\":\"" + REAL_MP4 + "\"},"
                + "{\"firstSize\":205000000,\"downloadUrl\":\"" + REAL_MP4 + "\"},"
                + "{\"firstSize\":205000000,\"downloadUrl\":\"" + REAL_MP4 + "\"}]}}");
        stub.searchBody = searchTwoTwins("Campus Drivers", 2);
        stub.resources.put("111", resource("111", 1, 2, 824_720L, NOTICE_MP4));
        stub.resources.put("222", resource("222", 1, 2, 824_720L, NOTICE_MP4));
        AlternateSubjectLinker.clearCache();

        assertNull(AlternateSubjectLinker.resolve(stub, "900", 1, 2, 720, true));
    }

    @Test public void detectorsThatNameTheirEpisodeSizeEachEpisodeSeparately() {
        Stub stub = new Stub();
        stub.details.put("900", "{\"code\":0,\"data\":{\"subjectId\":\"900\",\"title\":\"Campus Drivers\","
                + "\"subjectType\":2,\"resourceDetectors\":["
                + "{\"se\":1,\"ep\":1,\"firstSize\":200000000,\"downloadUrl\":\"" + REAL_MP4 + "\"},"
                + "{\"se\":1,\"ep\":2,\"firstSize\":310000000,\"downloadUrl\":\"" + REAL_MP4 + "\"}]}}");
        AlternateSubjectLinker.clearCache();

        assertEquals(310_000_000L, AlternateSubjectLinker.resolve(stub, "900", 1, 2, 720, true).size);
        AlternateSubjectLinker.clearCache();
        assertEquals(200_000_000L, AlternateSubjectLinker.resolve(stub, "900", 1, 1, 720, true).size);
    }

    @Test public void aSingleUnqualifiedDetectorDescribesTheOneFileThereIs() {
        Stub stub = new Stub();
        stub.details.put("900", "{\"code\":0,\"data\":{\"subjectId\":\"900\",\"title\":\"Some Movie\","
                + "\"subjectType\":1,\"resourceDetectors\":[{\"firstSize\":1580000000,"
                + "\"downloadUrl\":\"" + REAL_MP4 + "\"}]}}");
        AlternateSubjectLinker.clearCache();

        assertEquals(1_580_000_000L, AlternateSubjectLinker.resolve(stub, "900", 0, 0, 1080, true).size);
    }

    @Test public void aDetectorWithNoResolutionNeverSizesAPerQualityRow() {
        Stub stub = new Stub();
        // No per-file quality and no usable twin: the honest answer is "no size", not the first
        // number we happened to see repeated across every chip.
        stub.details.put("900", "{\"code\":0,\"data\":{\"subjectId\":\"900\",\"title\":\"Unknown Quality\","
                + "\"subjectType\":1,\"resourceDetectors\":[{\"se\":0,\"ep\":0,"
                + "\"totalSize\":254000000,\"downloadUrl\":\"" + REAL_MP4 + "\"}]}}");
        stub.searchBody = searchTwoTwins("Unknown Quality");
        stub.resources.put("111", resource("111", 0, 0, 824_720L, NOTICE_MP4));
        stub.resources.put("222", resource("222", 0, 0, 824_720L, NOTICE_MP4));
        AlternateSubjectLinker.clearCache();

        // allowUnqualified=false: this coordinate carries several quality chips.
        assertNull(AlternateSubjectLinker.resolve(stub, "900", 0, 0, 1080, false));
    }

    @Test public void normalizeTreatsTrailerPrefixAndPunctuationAsTheSameTitle() {
        assertEquals("big little lies", AlternateSubjectLinker.normalize("Trailer - Big Little Lies"));
        assertEquals("big little lies", AlternateSubjectLinker.normalize("Big Little Lies (2017)"));
        assertEquals("big little lies", AlternateSubjectLinker.normalize("  BIG little   lies  "));
        assertEquals("", AlternateSubjectLinker.normalize("Trailer"));
    }

    @Test public void usableRejectsNoticeHostsEvenWhenTheSizeLooksReal() {
        AlternateSubjectLinker.Link notice =
                new AlternateSubjectLinker.Link("900", NOTICE_MP4, 824_720L, 0, 0, 1080, "twin");
        assertTrue(!notice.usable());
        AlternateSubjectLinker.Link real =
                new AlternateSubjectLinker.Link("900", REAL_MP4, 1_580_496_280L, 0, 0, 1080, "twin");
        assertTrue(real.usable());
    }
}
