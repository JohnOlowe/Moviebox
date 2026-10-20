package hx;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;
import static org.junit.Assert.*;

/** Large synthetic ranges, without large test files; run with -Xmx64m to detect unsafe prefetch. */
public class DashReadMemoryTest {
    private static final int HEADER = 128;
    private static final long MEDIA_BYTES = 64L * 1024 * 1024;
    private final AtomicInteger largestRequest = new AtomicInteger();
    private final List<InputStream> streams = new ArrayList<InputStream>();
    private OkHttpClient previous, client;
    private volatile CountDownLatch entered, release;
    private DashFile file;
    private Semaphore slots;

    private static Field field(Class<?> type, String name) throws Exception {
        Field f = type.getDeclaredField(name); f.setAccessible(true); return f;
    }
    @Before public void setup() throws Exception {
        slots = (Semaphore) field(DashFile.class, "PREFETCH_SLOTS").get(null);
        assertEquals(32, slots.availablePermits());
        previous = (OkHttpClient) field(DashFile.class, "cdnClient").get(null);
        client = new OkHttpClient.Builder().addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                CountDownLatch blocker = release;
                if (blocker != null) {
                    entered.countDown();
                    try { blocker.await(); } catch (InterruptedException e) { throw new InterruptedIOException("fixture cancelled"); }
                }
                String[] range = chain.request().header("Range").substring(6).split("-");
                long start = Long.parseLong(range[0]), end = Long.parseLong(range[1]);
                int count = (int) (end - start + 1);
                largestRequest.accumulateAndGet(count, Math::max);
                assertTrue(count <= 256 * 1024);
                byte[] body = new byte[count]; Arrays.fill(body, (byte) 0x5a);
                return new Response.Builder().request(chain.request()).protocol(Protocol.HTTP_1_1).code(206).message("fixture")
                        .header("Content-Range", "bytes " + start + "-" + end + "/" + MEDIA_BYTES)
                        .body(ResponseBody.create(MediaType.parse("video/mp4"), body)).build();
            }
        }).build();
        field(DashFile.class, "cdnClient").set(null, client);
        Class<?> segmentClass = Class.forName("hx.DashFile$Segment"), pieceClass = Class.forName("hx.DashFile$Piece");
        Constructor<?> segmentCtor = segmentClass.getDeclaredConstructor(); segmentCtor.setAccessible(true);
        Object segment = segmentCtor.newInstance();
        field(segmentClass, "url").set(segment, "https://memory.example.test/media.m4s");
        field(segmentClass, "byteLength").setLong(segment, MEDIA_BYTES);
        field(segmentClass, "prefixBytes").setInt(segment, 0);
        field(segmentClass, "trackIdOffset").setInt(segment, -100);
        Constructor<?> pieceCtor = pieceClass.getDeclaredConstructor(long.class, segmentClass, int.class); pieceCtor.setAccessible(true);
        Object pieces = Array.newInstance(pieceClass, 1); Array.set(pieces, 0, pieceCtor.newInstance((long) HEADER, segment, 1));
        Constructor<DashFile> constructor = DashFile.class.getDeclaredConstructor(DashFile.CookieProvider.class, byte[].class,
                pieces.getClass(), boolean.class, long.class); constructor.setAccessible(true);
        file = constructor.newInstance(new DashFile.CookieProvider() {
            @Override public String current() { return ""; }
            @Override public String refresh(String rejected) { return ""; }
        }, new byte[HEADER], pieces, true, 3600L);
    }
    @After public void cleanup() throws Exception {
        if (release != null) release.countDown();
        for (InputStream stream : streams) stream.close();
        assertEquals(32, slots.availablePermits());
        field(DashFile.class, "cdnClient").set(null, previous);
        client.connectionPool().evictAll(); client.dispatcher().executorService().shutdownNow();
    }
    private InputStream open(long start, long end) { InputStream stream = file.openRangeStream(start, end); streams.add(stream); return stream; }

    @Test public void sixtyFourSlowRangesFitInASixtyFourMiBHeap() throws Exception {
        for (int i = 0; i < 64; i++) {
            InputStream stream = open(0, file.length - 1);
            assertEquals(HEADER + 1, stream.read(new byte[HEADER + 1]));
            assertTrue(slots.availablePermits() >= 0);
        }
        assertEquals(64, streams.size());
        for (InputStream stream : streams) assertEquals(0x5a, stream.read());
        assertTrue(largestRequest.get() <= 256 * 1024);
    }

    @Test public void saturatedGlobalPrefetchBudgetDoesNotTurnARealBodyIntoEof() throws Exception {
        slots.acquire(32);
        try {
            InputStream stream = open(HEADER, HEADER + 1024 * 1024 - 1);
            byte[] buffer = new byte[8192]; int count; long received = 0;
            while ((count = stream.read(buffer)) >= 0) {
                for (int i = 0; i < count; i++) assertEquals((byte) 0x5a, buffer[i]);
                received += count;
            }
            assertEquals(1024 * 1024, received);
            assertEquals(0, slots.availablePermits());
        } finally { slots.release(32); }
    }

    @Test public void closeCancelsTheAwaitedReadAndReleasesReservationsExactlyOnce() throws Exception {
        entered = new CountDownLatch(1); release = new CountDownLatch(1);
        final InputStream stream = open(HEADER, file.length - 1);
        ExecutorService reader = Executors.newSingleThreadExecutor();
        try {
            Future<Boolean> result = reader.submit(new Callable<Boolean>() {
                @Override public Boolean call() {
                    try { stream.read(); return false; } catch (IOException expected) { return true; }
                }
            });
            assertTrue(entered.await(2, TimeUnit.SECONDS));
            stream.close(); stream.close();
            assertTrue(result.get(2, TimeUnit.SECONDS));
            assertEquals(32, slots.availablePermits());
        } finally { release.countDown(); reader.shutdownNow(); }
    }

    @Test public void socketWriterAndDirectReaderHaveIdenticalChunkBoundariesAndBytes() throws Exception {
        int length = 700 * 1024 + 19;
        ByteArrayOutputStream socket = new ByteArrayOutputStream();
        file.write(socket, HEADER + 5, HEADER + 5 + length - 1);
        assertEquals(length, socket.size());
        InputStream direct = open(HEADER + 5, HEADER + 5 + length - 1);
        byte[] buffer = new byte[4096]; int count; long received = 0;
        while ((count = direct.read(buffer)) >= 0) {
            for (int i = 0; i < count; i++) assertEquals((byte) 0x5a, buffer[i]);
            received += count;
        }
        assertEquals(length, received);
        assertTrue(largestRequest.get() <= 256 * 1024);
    }
}
