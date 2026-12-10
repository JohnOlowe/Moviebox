package hx;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** Reading the app's own leftovers: what is a link, what quality, whose subject. */
public class LearnedLinksTest {

    private static final String CACHE_BLOB =
            "HTTP/1.1 200 OK\r\ncontent-type: application/json\r\n\r\n"
            + "{\"code\":0,\"data\":{\"list\":[{\"episode\":0,\"resolution\":1080,"
            + "\"size\":1000156881,\"resourceLink\":\"https://bcdn.hakunaymatata.com/resource"
            + "/h265/5f786035128b8d99dd81fd616e649013.mp4?sign=d5f99303caf85ab93ece6f7f8f1eea6e"
            + "&t=1796828758\"}],\"subjectId\":\"8897005422016611368\"}}";

    @Test
    public void aCachedAnswerYieldsItsLinkItsHeightAndItsSubject() {
        LearnedLinks.clear();
        assertEquals(1, LearnedLinks.collect(CACHE_BLOB));
        LearnedLinks.Found found = LearnedLinks.best("8897005422016611368", 1080);
        assertNotNull(found);
        assertEquals(1080, found.quality);
        assertTrue(found.url, found.url.contains("5f786035128b8d99dd81fd616e649013.mp4"));
        assertNull("another subject must never inherit the link", LearnedLinks.best("1234567890123456", 1080));
        LearnedLinks.clear();
    }

    @Test
    public void escapedSlashesInADatabaseRowAreUnderstood() {
        String row = "{\"subject_id\":\"8897005422016611368\",\"path\":\"San_Andreas_2015_1080P.mp4\","
                + "\"url\":\"https:\\/\\/bcdn.hakunaymatata.com\\/resource\\/h265\\/"
                + "21e5938ceb3b50127114f0f5610d169e.mp4?sign=e20f374e4d093664a0e0ab1d3871c7a1&t=1796891197\"}";
        String text = row.replace("\\/", "/");
        List<String> urls = LearnedLinks.extractUrls(text);
        assertEquals(urls.toString(), 1, urls.size());
        assertEquals(1080, LearnedLinks.qualityOf(text));
        assertEquals("8897005422016611368", LearnedLinks.subjectIdIn(text));
    }

    @Test
    public void severalQualitiesNamedInOneBlobTagNothing() {
        assertEquals(0, LearnedLinks.qualityOf("A-1080P.mp4 and B-720P.mp4"));
        assertEquals(720, LearnedLinks.qualityOf("season 1 episode 3-720P.mp4"));
        assertEquals(0, LearnedLinks.qualityOf("no quality named here"));
    }

    @Test
    public void aLinkWithoutASignatureOrAPosterIsNotAFilm() {
        assertEquals(0, LearnedLinks.extractUrls("https://bcdn/x/resource/a.mp4").size());
        assertEquals(0, LearnedLinks.extractUrls("https://bcdn/x/resource/a.jpg?sign=1&t=2").size());
        assertEquals(1, LearnedLinks.extractUrls("https://bcdn/x/resource/a.mp4?sign=1&t=2").size());
    }

    /** The official app's own Land Shark row is not under /resource/ - a different CDN path. */
    @Test
    public void aSignedMp4OutsideTheResourceFolderIsStillAFilm() {
        List<String> urls = LearnedLinks.extractUrls(
                "url = https://bcdn.hakunaymatata.com/Search-Youtube/de25ffdda825965cb9f6332ba1d50497.mp4"
                        + "?sign=cbf60d32fb093660af218cbe24bee122&t=1796899621");
        assertEquals(urls.toString(), 1, urls.size());
    }

    @Test
    public void twoSubjectsInOneBlobIsNotAQualifiedLink() {
        assertEquals("", LearnedLinks.subjectIdIn("{\"subjectId\":\"1111111111111111\"}"
                + "{\"subjectId\":\"2222222222222222\"}"));
        assertEquals("2222222222222222",
                LearnedLinks.subjectIdIn("{\"subjectId\":\"2222222222222222\"}"));
    }
}
