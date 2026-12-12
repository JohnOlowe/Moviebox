package hx;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * What a range request has to look like on the wire, and what has to happen when an origin answers
 * something other than exactly the window that was asked for.
 *
 * The origin here is a real socket that answers in deliberately wrong ways - the whole file for a
 * middle range, a Content-Range one byte off, a chunked body that stops early - because those are
 * the answers that quietly write the wrong bytes into the middle of a download. The assertions are
 * on the response the download worker would see, and on the request the origin actually received.
 */
public class DashRangeIntegrityTest {

    private static final int SIZE = 1000;
    /** The retry budget one range gets on one URL (DashServer.RANGE_ATTEMPTS). */
    private static final int ATTEMPTS = 3;

    private Origin origin;

    @Before public void start() throws Exception {
        DownloadPins.clear();
        origin = new Origin(SIZE);
    }

    @After public void stop() throws Exception {
        DownloadPins.clear();
        if (origin != null) origin.close();
    }

    // ---------------------------------------------------------------- the wire

    /**
     * A worker that asks "bytes=400-" must not be handed the tail of the file; it must be handed
     * exactly 400..(total-1), because that is the offset it will write at.
     */
    @Test public void anOpenEndedRangeBecomesOneExactWindow() throws Exception {
        pin("exact");
        Result result = fetch("bytes=400-", false);
        Response response = result.served;
        try {
            assertEquals(206, response.code());
            assertEquals("bytes 400-999/1000", response.header("Content-Range"));
            assertEquals("the origin must be asked for the window, not for bytes=400-",
                    "bytes=400-999", origin.lastRange);
            assertEquals("the whole window must arrive", 600, result.bytes.length);
            for (int i = 0; i < result.bytes.length; i++) {
                assertEquals("byte " + (400 + i) + " is not the origin's",
                        (byte) ((400 + i) % 251), result.bytes[i]);
            }
        } finally {
            response.close();
        }
    }

    /** A 200 with all 1000 bytes is what a wrong-offset write looks like. It must not get through. */
    @Test public void aWholeFileAnswerIsNeverSplicedIntoAMiddleRange() throws Exception {
        pin("whole");
        Result result = fetch("bytes=400-599", false);
        Response response = result.served;
        try {
            assertEquals(503, response.code());
            assertNull("a refused range must not carry another file's Content-Range",
                    response.header("Content-Range"));
            assertEquals("1", response.header("Retry-After"));
            assertEquals(0L, response.body().contentLength());
        } finally {
            response.close();
        }
        assertEquals("one URL gets one retry budget, then the range is refused",
                ATTEMPTS, origin.requests.get());
    }

    @Test public void aContentRangeOneByteOffIsRejected() throws Exception {
        pin("wrongrange");
        Result result = fetch("bytes=400-599", false);
        Response response = result.served;
        try {
            assertEquals(503, response.code());
            assertNull(response.header("Content-Range"));
        } finally {
            response.close();
        }
    }

    /**
     * An origin that streams a range chunked declares no length. If it stops early, the worker must
     * see a failed body - not a short successful one, which it would write into the file.
     */
    @Test public void aShortChunkedRangeFailsInsteadOfWritingShort() throws Exception {
        pin("chunked");
        Result result = fetch("bytes=400-599", false);
        Response response = result.served;
        try {
            assertEquals(206, response.code());
            assertEquals("the answer is given the length the worker asked for",
                    200L, response.body().contentLength());
            assertNotNull("a 50-byte body for a 200-byte range must not read cleanly",
                    result.readFailed);
        } finally {
            response.close();
        }
    }

    /** A head request needs a length and no body; it must not be answered with a range. */
    @Test public void aHeadRequestGetsTheLength() throws Exception {
        pin("exact");
        Result result = fetch(null, true);
        Response response = result.served;
        try {
            assertEquals(200, response.code());
            assertEquals(1000L, response.body().contentLength());
        } finally {
            response.close();
        }
        assertEquals("a head request must not go to the origin as a range", 0, origin.requests.get());
    }

    // ------------------------------------------------------------- the doors

    /**
     * With nothing pinned yet, a door that answers wrongly must be skipped and the next door used -
     * and the file that actually served the byte is the one that gets pinned.
     */
    @Test public void theDoorThatAnswersIsTheOneThatGetsPinned() throws Exception {
        final String key = "SID:2:7:1080";
        final String pinKey = DownloadPins.key("SID", 2, 7, 1080);
        final List<DashServer.Source> doors = new ArrayList<DashServer.Source>();
        doors.add(new DashServer.Source(origin.url("whole"), SIZE, "door one (answers the whole file)"));
        doors.add(new DashServer.Source(origin.url("exact"), SIZE, "door two (answers the range)"));

        Result result = throughServer(new Call() {
            @Override public Response answer(Interceptor.Chain chain, Request request) throws Exception {
                return DashServer.serveSources(chain, request, doors, 1080,
                        request.header("Range"), false, key, pinKey, 0L);
            }
        }, "bytes=400-599", false);
        try {
            assertEquals(206, result.served.code());
            assertEquals("bytes 400-599/1000", result.served.header("Content-Range"));
        } finally {
            result.served.close();
        }
        assertNotNull(DownloadPins.get(pinKey));
        assertTrue("the door that served must be the pinned one",
                DownloadPins.get(pinKey).url.endsWith("/exact"));
    }

    /**
     * The rule that keeps a half-written file from being completed with a different film: once a
     * length is being written, a door naming another length is not used.
     */
    @Test public void aDoorOfADifferentLengthCannotTakeOverADownloadInProgress() throws Exception {
        final String key = "SID:3:1:720";
        final String pinKey = DownloadPins.key("SID", 3, 1, 720);
        final List<DashServer.Source> doors = new ArrayList<DashServer.Source>();
        doors.add(new DashServer.Source(origin.url("exact"), 500L, "a 500B file for a 1000B download"));

        Result result = throughServer(new Call() {
            @Override public Response answer(Interceptor.Chain chain, Request request) throws Exception {
                return DashServer.serveSources(chain, request, doors, 720,
                        request.header("Range"), false, key, pinKey, 1000L);
            }
        }, "bytes=400-599", false);
        assertNull("a 500B file must not fill in the middle of a 1000B download", result.served);
        assertNull(DownloadPins.get(pinKey));
        assertEquals("the wrong-length door must not even be asked", 0, origin.requests.get());
    }

    // --------------------------------------------------------------- the pin

    @Test public void aSuccessEndsTheRunOfMisses() {
        String key = DownloadPins.key("s", 1, 1, 720);
        DownloadPins.pin(key, "https://cdn/x.mp4", 1000L, 720);
        for (int i = 1; i < DownloadPins.MISS_LIMIT; i++) {
            assertFalse(DownloadPins.miss(key));
        }
        DownloadPins.hit(key);
        assertEquals(0, DownloadPins.misses(key));
        for (int i = 1; i < DownloadPins.MISS_LIMIT; i++) {
            assertFalse("a source that answered once keeps its pin", DownloadPins.miss(key));
            assertNotNull(DownloadPins.get(key));
        }
    }

    @Test public void aSourceNobodyUsedForHoursIsForgotten() {
        String key = DownloadPins.key("s", 9, 9, 480);
        DownloadPins.Pin pin = DownloadPins.pin(key, "https://cdn/old.mp4", 1000L, 480);
        assertNotNull(pin);
        pin.lastUsed = System.currentTimeMillis() - DownloadPins.PIN_TTL_MS - 1000L;
        assertNull("an expired signature must not hold a coordinate hostage", DownloadPins.get(key));
        DownloadPins.pin(key, "https://cdn/new.mp4", 1000L, 480);
        assertEquals("https://cdn/new.mp4", DownloadPins.get(key).url);
    }

    /**
     * The first range of a download arrives as several concurrent requests. Exactly one of them
     * may choose the source; the rest wait for that choice instead of resolving their own.
     */
    @Test public void oneWorkerChoosesAndTheOthersWaitForIt() throws Exception {
        final String key = DownloadPins.key("RACE", 1, 1, 1080);
        final int workers = 8;
        final AtomicInteger onTheSameFile = new AtomicInteger();
        final CountDownLatch start = new CountDownLatch(1);
        final CountDownLatch done = new CountDownLatch(workers);
        final List<Thread> threads = new ArrayList<Thread>();
        for (int i = 0; i < workers; i++) {
            Thread thread = new Thread(new Runnable() {
                @Override public void run() {
                    try {
                        start.await();
                        if (DownloadPins.claim(key)) {
                            DownloadPins.pin(key, "https://cdn/raced.mp4", 1000L, 1080);
                            DownloadPins.unclaim(key);
                        }
                        long deadline = System.currentTimeMillis() + 4000L;
                        DownloadPins.Pin seen = null;
                        while (seen == null && System.currentTimeMillis() < deadline) {
                            seen = DownloadPins.awaitPin(key, 100L);
                        }
                        if (seen != null && "https://cdn/raced.mp4".equals(seen.url)) {
                            onTheSameFile.incrementAndGet();
                        }
                    } catch (InterruptedException ignored) {
                        Thread.currentThread().interrupt();
                    } finally {
                        done.countDown();
                    }
                }
            });
            threads.add(thread);
            thread.start();
        }
        start.countDown();
        assertTrue("workers did not finish", done.await(10, TimeUnit.SECONDS));
        for (Thread thread : threads) thread.join(1000);
        assertEquals("every worker must end up on the one chosen source", workers, onTheSameFile.get());
        assertEquals("https://cdn/raced.mp4", DownloadPins.get(key).url);
        assertFalse("the claim must be given back", DownloadPins.claimed(key));
    }

    // ---------------------------------------------------------------- helpers

    private void pin(String path) {
        DownloadPins.pin(DownloadPins.key("SID", 1, 1, 1080), origin.url(path), SIZE, 1080);
    }

    private Result fetch(String range, boolean isHead) throws Exception {
        final boolean head = isHead;
        final String wanted = range;
        final Method serveRouteF = DashServer.class.getDeclaredMethod("serveRouteF",
                Interceptor.Chain.class, Request.class, String.class,
                int.class, int.class, int.class, String.class, boolean.class);
        serveRouteF.setAccessible(true);
        return throughServer(new Call() {
            @Override public Response answer(Interceptor.Chain chain, Request request) throws Exception {
                return (Response) serveRouteF.invoke(null, chain, request,
                        "SID", 1, 1, 1080, wanted, head);
            }
        }, range, isHead);
    }

    private interface Call {
        Response answer(Interceptor.Chain chain, Request request) throws Exception;
    }

    /** What the server returned, and what the worker would have read from it. */
    private static final class Result {
        Response served;
        byte[] bytes = new byte[0];
        Throwable readFailed;
    }

    private Result throughServer(final Call call, String range, final boolean isHead) throws Exception {
        final Result result = new Result();
        OkHttpClient client = new OkHttpClient.Builder().addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                Response answer;
                try {
                    answer = call.answer(chain, chain.request());
                } catch (Exception failed) {
                    throw new IOException(failed);
                }
                result.served = answer;
                if (answer != null) return answer;
                return new Response.Builder()
                        .request(chain.request())
                        .protocol(Protocol.HTTP_1_1)
                        .code(599)
                        .message("no response from the server")
                        .body(ResponseBody.create(MediaType.parse("text/plain"), new byte[0]))
                        .build();
            }
        }).build();
        Request.Builder builder = new Request.Builder().url(origin.url("client"));
        if (isHead) builder.head();
        if (range != null) builder.header("Range", range);
        Response seenByClient = client.newCall(builder.build()).execute();
        try {
            result.bytes = seenByClient.body() == null ? new byte[0] : seenByClient.body().bytes();
        } catch (Throwable failed) {
            result.readFailed = failed;
        } finally {
            seenByClient.close();
        }
        return result;
    }

    /**
     * A real HTTP/1.1 origin that can be told to answer a range four ways, three of them wrong.
     */
    static final class Origin implements Closeable {
        private final ServerSocket server;
        private final byte[] body;
        final AtomicInteger requests = new AtomicInteger();
        volatile String lastRange;

        Origin(int size) throws IOException {
            body = new byte[size];
            for (int i = 0; i < size; i++) body[i] = (byte) (i % 251);
            server = new ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"));
            Thread acceptor = new Thread(new Runnable() {
                @Override public void run() {
                    while (!server.isClosed()) {
                        try {
                            final Socket socket = server.accept();
                            Thread worker = new Thread(new Runnable() {
                                @Override public void run() { serve(socket); }
                            });
                            worker.setDaemon(true);
                            worker.start();
                        } catch (IOException closed) {
                            return;
                        }
                    }
                }
            });
            acceptor.setDaemon(true);
            acceptor.start();
        }

        String url(String path) {
            return "http://127.0.0.1:" + server.getLocalPort() + "/" + path;
        }

        private void serve(Socket socket) {
            try {
                InputStream in = socket.getInputStream();
                OutputStream out = socket.getOutputStream();
                String head = readHead(in);
                requests.incrementAndGet();
                String path = head.split(" ").length > 1 ? head.split(" ")[1] : "/";
                String range = header(head, "Range");
                if (range != null) lastRange = range;
                long start = 0, end = body.length - 1;
                if (range != null && range.startsWith("bytes=")) {
                    String spec = range.substring(6);
                    int dash = spec.indexOf('-');
                    start = Long.parseLong(spec.substring(0, dash));
                    String tail = spec.substring(dash + 1);
                    end = tail.isEmpty() ? body.length - 1
                            : Math.min(Long.parseLong(tail), body.length - 1);
                }
                int length = (int) (end - start + 1);
                if (path.endsWith("/whole")) {
                    write(out, "HTTP/1.1 200 OK\r\nContent-Length: " + body.length
                            + "\r\nConnection: close\r\n\r\n");
                    out.write(body);
                } else if (path.endsWith("/wrongrange")) {
                    write(out, "HTTP/1.1 206 Partial Content\r\nContent-Range: bytes "
                            + (start + 1) + "-" + (end + 1) + "/" + body.length
                            + "\r\nContent-Length: " + length + "\r\nConnection: close\r\n\r\n");
                    out.write(body, (int) start, length);
                } else if (path.endsWith("/chunked")) {
                    write(out, "HTTP/1.1 206 Partial Content\r\nContent-Range: bytes "
                            + start + "-" + end + "/" + body.length
                            + "\r\nTransfer-Encoding: chunked\r\nConnection: close\r\n\r\n");
                    int shortLength = Math.min(50, length);
                    write(out, Integer.toHexString(shortLength) + "\r\n");
                    out.write(body, (int) start, shortLength);
                    write(out, "\r\n0\r\n\r\n");
                } else {
                    write(out, "HTTP/1.1 206 Partial Content\r\nContent-Range: bytes "
                            + start + "-" + end + "/" + body.length
                            + "\r\nContent-Length: " + length + "\r\nConnection: close\r\n\r\n");
                    out.write(body, (int) start, length);
                }
                out.flush();
            } catch (Throwable ignored) {
                // a test origin may be closed mid-answer
            } finally {
                try { socket.close(); } catch (IOException ignored) {}
            }
        }

        private static void write(OutputStream out, String text) throws IOException {
            out.write(text.getBytes("ISO-8859-1"));
        }

        private static String readHead(InputStream in) throws IOException {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            int seen = 0;
            while (seen < 8192) {
                int b = in.read();
                if (b < 0) break;
                buffer.write(b);
                seen++;
                byte[] so = buffer.toByteArray();
                int n = so.length;
                if (n >= 4 && so[n - 4] == '\r' && so[n - 3] == '\n'
                        && so[n - 2] == '\r' && so[n - 1] == '\n') break;
            }
            return new String(buffer.toByteArray(), "ISO-8859-1");
        }

        private static String header(String head, String name) {
            for (String line : head.split("\r\n")) {
                int colon = line.indexOf(':');
                if (colon > 0 && line.substring(0, colon).trim().equalsIgnoreCase(name)) {
                    return line.substring(colon + 1).trim();
                }
            }
            return null;
        }

        @Override public void close() throws IOException {
            server.close();
        }
    }
}
