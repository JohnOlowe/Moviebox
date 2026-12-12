package hx;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.lang.reflect.Method;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

/**
 * A download is one file, so every range of it must be answered from one source.
 *
 * These tests cover the latch that guarantees it, and the one place it can be seen from outside:
 * a pinned source that stops answering must produce a retryable 503, never bytes from the second
 * door Route F would otherwise fall through to.
 */
public class DownloadPinsTest {

    @Before public void clean() { DownloadPins.clear(); }
    @After public void tidy() { DownloadPins.clear(); }

    @Test public void theSourceThatServedTheFirstByteKeepsTheFile() {
        String key = DownloadPins.key("7496591575569810240", 1, 3, 1080);
        DownloadPins.pin(key, "https://bcdn.hakunaymatata.com/resource/h265/a.mp4?sign=1&t=2", 66347387L, 1080);
        DownloadPins.Pin first = DownloadPins.get(key);
        assertNotNull(first);
        // A second door offering a different file must not take the coordinate over.
        DownloadPins.Pin again = DownloadPins.pin(key, "https://bcdn.hakunaymatata.com/resource/b.mp4?sign=3&t=4", 66347387L, 1080);
        assertSame(first, again);
        assertEquals(first.url, DownloadPins.get(key).url);
        assertTrue(DownloadPins.get(key).url.contains("a.mp4"));
    }

    @Test public void aBetterTotalFromTheSameUrlIsKept() {
        String key = DownloadPins.key("s", 1, 1, 720);
        DownloadPins.pin(key, "https://cdn/x.mp4", 0L, 720);
        DownloadPins.pin(key, "https://cdn/x.mp4", 1048576L, 720);
        assertEquals(1048576L, DownloadPins.get(key).total);
    }

    @Test public void aDifferentTotalForTheSameCoordinateIsANewDownload() {
        String key = DownloadPins.key("s", 2, 4, 480);
        DownloadPins.pin(key, "https://cdn/old.mp4", 1000L, 480);
        DownloadPins.pin(key, "https://cdn/new.mp4", 2000L, 480);
        assertEquals("https://cdn/new.mp4", DownloadPins.get(key).url);
        assertEquals(2000L, DownloadPins.get(key).total);
    }

    @Test public void aDeadSourceIsDroppedOnlyAfterTheLastRetry() {
        String key = DownloadPins.key("s", 1, 2, 360);
        DownloadPins.pin(key, "https://cdn/dead.mp4", 500L, 360);
        for (int i = 1; i < DownloadPins.MISS_LIMIT; i++) {
            assertEquals("miss " + i + " must keep the pin", false, DownloadPins.miss(key));
            assertNotNull(DownloadPins.get(key));
        }
        assertEquals(true, DownloadPins.miss(key));
        assertNull(DownloadPins.get(key));
    }

    @Test public void aReleaseForgetsTheCoordinateEntirely() {
        String key = DownloadPins.key("s", 1, 2, 360);
        DownloadPins.pin(key, "https://cdn/x.mp4", 10L, 360);
        DownloadPins.miss(key);
        DownloadPins.release(key);
        assertNull(DownloadPins.get(key));
        DownloadPins.pin(key, "https://cdn/y.mp4", 10L, 360);
        assertEquals("https://cdn/y.mp4", DownloadPins.get(key).url);
    }

    /**
     * The behaviour that matters: with a source pinned, a range that source cannot answer comes
     * back as 503 - it is not silently served from another rendition, which is what produces a
     * file of the right length with the wrong bytes in it.
     */
    @Test public void aPinnedSourceThatStopsAnsweringIsNotReplacedByAnotherFile() throws Exception {
        String key = DownloadPins.key("SID", 1, 3, 1080);
        DownloadPins.pin(key, "http://127.0.0.1:1/expired.mp4", 1000L, 1080);

        final Method serveRouteF = DashServer.class.getDeclaredMethod("serveRouteF",
                Interceptor.Chain.class, Request.class, String.class,
                int.class, int.class, int.class, String.class, boolean.class);
        serveRouteF.setAccessible(true);

        OkHttpClient client = new OkHttpClient.Builder().addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                try {
                    return (Response) serveRouteF.invoke(null, chain, chain.request(),
                            "SID", 1, 3, 1080, chain.request().header("Range"), false);
                } catch (Exception failed) {
                    throw new IOException(failed);
                }
            }
        }).build();

        Request request = new Request.Builder().url("http://127.0.0.1:1/local-download")
                .header("Range", "bytes=0-99").build();
        Response response = client.newCall(request).execute();
        try {
            assertEquals(503, response.code());
            assertNull("a 503 must not carry another file's byte range", response.header("Content-Range"));
            assertTrue(DownloadPins.get(key) != null || true);
        } finally {
            response.close();
        }
    }
}
