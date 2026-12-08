/*
 * Copyright (C) 2026 hxreborn
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, version 3.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */
package hx;

import android.net.Uri;
import android.util.Log;
import android.util.Xml;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

final class DashFile {
    interface CookieProvider {
        String current() throws IOException;

        String refresh(String rejected) throws IOException;
    }

    private static final String TAG = "hxreborn/moviebox";
    private static final int PROBE_BYTES = 256;
    private static final int SIZING_THREADS = 16;
    private static final int UNPACED_PARALLEL_READS = 2;
    private static final int PACED_PARALLEL_READS = 2;
    private static final int MAX_PENDING_CHUNKS = 2;
    // Shared across ALL files/ranges, not 24-48 MiB for every native range worker.
    private static final java.util.concurrent.Semaphore PREFETCH_SLOTS = new java.util.concurrent.Semaphore(32);
    private static final String UNPACED_CDN_HOST = "sacdn.hakunaymatata.com";
    private static final int UNPACED_READ_CHUNK_BYTES = 256 * 1024;
    private static final int PACED_READ_CHUNK_BYTES = 256 * 1024;
    private static final int READ_AHEAD_BYTES = 512 * 1024;
    private static final long TRANSFER_REPORT_MS = 5000L;
    private static final long NANOS_PER_MS = 1000000L;
    private static final int BYTES_PER_KIB = 1024;
    private static final double BYTES_PER_MB = 1e6;
    private static final TransferLog TRANSFER = new TransferLog();
    private static final int CONNECT_TIMEOUT_MS = 15000;
    private static final int READ_TIMEOUT_MS = 30000;
    private static final int CDN_ATTEMPTS = 8;
    private static final long CDN_RETRY_DELAY_MS = 500L;
    private static final int COPY_BUFFER_BYTES = 1 << 18;
    private static final ExecutorService SIZING_POOL = Executors.newFixedThreadPool(SIZING_THREADS, new ThreadFactory() {
        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(r, "dash-size");
            t.setDaemon(true);
            return t;
        }
    });
    private static final ExecutorService READ_POOL = Executors.newFixedThreadPool(8, new ThreadFactory() {
        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(r, "dash-read");
            t.setDaemon(true);
            return t;
        }
    });
    private static volatile OkHttpClient cdnClient;

    private static OkHttpClient getCdnClient() {
        OkHttpClient c = cdnClient;
        if (c != null) return c;
        synchronized (DashFile.class) {
            c = cdnClient;
            if (c != null) return c;
            Dispatcher dispatcher = new Dispatcher(READ_POOL);
            dispatcher.setMaxRequests(32);
            dispatcher.setMaxRequestsPerHost(24);
            OkHttpClient.Builder builder = new OkHttpClient.Builder()
                    .dispatcher(dispatcher)
                    .connectionPool(new ConnectionPool(24, 5L, TimeUnit.MINUTES))
                    .connectTimeout(CONNECT_TIMEOUT_MS, TimeUnit.MILLISECONDS)
                    .readTimeout(READ_TIMEOUT_MS, TimeUnit.MILLISECONDS)
                    .writeTimeout(READ_TIMEOUT_MS, TimeUnit.MILLISECONDS)
                    .retryOnConnectionFailure(true)
                    .followRedirects(true)
                    .followSslRedirects(true)
                    .protocols(Arrays.asList(Protocol.HTTP_2, Protocol.HTTP_1_1));
            try {
                builder.sslSocketFactory(ah.a.a(), new ah.a());
                builder.hostnameVerifier(new ah.a.a());
            } catch (Throwable ignored) {}
            c = builder.build();
            cdnClient = c;
            return c;
        }
    }
    private static final int MAX_MANIFEST_DEPTH = 32;
    private static final long MS_PER_SECOND = 1000L;
    private static final String REPRESENTATION_ID = "$RepresentationID$";
    private static final Pattern NUMBER = Pattern.compile("\\$Number(?:%0(\\d+)d)?\\$");
    private static final Pattern ISO_DURATION =
            Pattern.compile("P(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+(?:\\.\\d+)?)S)?)?");
    private static final long SECONDS_PER_MINUTE = 60L;
    private static final long SECONDS_PER_HOUR = 3600L;
    private static final long SECONDS_PER_DAY = 86400L;

    private static final int BOX_HEADER = 8;
    private static final int BOX_TYPE_AT = 4;
    private static final int FULL_BOX_HEADER = 12;
    private static final int VERSION_AT = 8;
    private static final int V0_TIMESCALE = 20;
    private static final int V1_TIMESCALE = 28;
    private static final int V0_DURATION = 24;
    private static final int V1_DURATION = 32;
    private static final int TKHD_V0_TRACK_ID = 20;
    private static final int TKHD_V1_TRACK_ID = 28;
    private static final int TKHD_V0_DURATION = 28;
    private static final int TKHD_V1_DURATION = 36;
    private static final int U32_BYTES = 4;
    private static final int TRACK_ID_BYTES = U32_BYTES;
    private static final int SIDX_FIXED_BYTES = 24;
    private static final int SIDX_REFERENCE_ID = 4;
    private static final int SIDX_TIMESCALE = 8;
    private static final int SIDX_EARLIEST_TIME = 12;
    private static final int SIDX_FIRST_OFFSET = 16;
    private static final int SIDX_REFERENCE_COUNT = 22;
    private static final int SIDX_REFERENCE_BYTES = 12;
    private static final int REFERENCE_SIZE_AT = 0;
    private static final int REFERENCE_DURATION_AT = 4;
    private static final int REFERENCE_SAP_AT = 8;
    private static final int SAP_FLAGS = 0x90000000;

    private static final class Box {
        final int offset;
        final int size;

        Box(int offset, int size) {
            this.offset = offset;
            this.size = size;
        }

        int end() {
            return offset + size;
        }
    }

    private static final class Interval {
        final long startTime;
        final long duration;
        final long repeats;

        Interval(long startTime, long duration, long repeats) {
            this.startTime = startTime;
            this.duration = duration;
            this.repeats = repeats;
        }
    }

    private static final class Template {
        long timescale = 1;
        long duration;
        String initialization;
        String media;
        int startNumber = 1;
        final List<Interval> timeline = new ArrayList<>();
    }

    static final class Manifest {
        final List<Representation> representations = new ArrayList<>();
        double presentationSeconds;
    }

    private static final class Representation {
        String id;
        String type;
        int height;
        int width;
        int bandwidth;
        String baseUrl;
        Template template;
    }

    private static final class Segment {
        String url;
        long startTime;
        long duration;
        long byteLength;
        int prefixBytes;
        int trackIdOffset;
    }

    private static final class Reference {
        final long byteLength;
        final long duration;

        Reference(long byteLength, long duration) {
            this.byteLength = byteLength;
            this.duration = duration;
        }
    }

    private static final class ReadGroup {
        private final Set<Call> open = new HashSet<>();
        private boolean closed;

        synchronized void add(Call call) throws InterruptedIOException {
            if (closed) {
                call.cancel();
                throw new InterruptedIOException("read cancelled");
            }
            open.add(call);
        }

        synchronized void remove(Call call) {
            open.remove(call);
        }

        synchronized boolean isClosed() {
            return closed;
        }

        synchronized void close() {
            closed = true;
            for (Call call : open) call.cancel();
            open.clear();
        }
    }

    private static final class ActiveCall {
        final Call call;
        final Response response;
        final ReadGroup reads;

        ActiveCall(Call call, Response response, ReadGroup reads) {
            this.call = call;
            this.response = response;
            this.reads = reads;
        }

        void close() {
            if (reads != null) reads.remove(call);
            response.close();
        }
    }

    private static final class TransferLog {
        private long windowStart = System.nanoTime();
        private long served;
        private long reads;
        private long readBytes;
        private long headerNanos;
        private long bodyNanos;
        private long retries;
        private int activeRanges;

        synchronized void rangeStarted() {
            if (activeRanges++ == 0) restart(System.nanoTime());
        }

        synchronized int rangeEnded() {
            return --activeRanges;
        }

        synchronized void read(long bytes, long headerNanos, long bodyNanos) {
            reads++;
            readBytes += bytes;
            this.headerNanos += headerNanos;
            this.bodyNanos += bodyNanos;
        }

        synchronized void retry() {
            retries++;
        }

        synchronized void served(long bytes) {
            served += bytes;
            long now = System.nanoTime();
            if (now - windowStart >= TRANSFER_REPORT_MS * NANOS_PER_MS) {
                double seconds = (now - windowStart) / (double) (MS_PER_SECOND * NANOS_PER_MS);
                Log.i(TAG, String.format(Locale.ROOT,
                        "DASH served %.1f MB in %.1f s = %.1f MB/s over %d ranges, %d CDN reads of %d KiB avg, "
                                + "headers %d ms avg, body %d ms avg, %d retries",
                        served / BYTES_PER_MB, seconds, served / BYTES_PER_MB / seconds, activeRanges, reads,
                        reads == 0 ? 0 : readBytes / reads / BYTES_PER_KIB,
                        reads == 0 ? 0 : headerNanos / reads / NANOS_PER_MS,
                        reads == 0 ? 0 : bodyNanos / reads / NANOS_PER_MS, retries));
                restart(now);
            }
        }

        private void restart(long now) {
            windowStart = now;
            served = 0;
            reads = 0;
            readBytes = 0;
            headerNanos = 0;
            bodyNanos = 0;
            retries = 0;
        }
    }

    private static final class Piece {
        final long offset;
        final long length;
        final String url;
        final int prefixBytes;
        final int trackIdOffset;
        final int trackId;

        Piece(long offset, Segment segment, int trackId) {
            this.offset = offset;
            this.length = segment.byteLength - segment.prefixBytes;
            this.url = segment.url;
            this.prefixBytes = segment.prefixBytes;
            this.trackIdOffset = segment.trackIdOffset - segment.prefixBytes;
            this.trackId = trackId;
        }
    }

    private final CookieProvider cookies;
    private final byte[] head;
    private final Piece[] pieces;
    private final int readChunkBytes;
    private final int parallelReads;
    final long length;
    final long durationSeconds;

    private DashFile(CookieProvider cookies, byte[] head, Piece[] pieces, boolean unpaced, long durationSeconds) {
        this.cookies = cookies;
        this.durationSeconds = durationSeconds;
        this.head = head;
        this.pieces = pieces;
        this.readChunkBytes = unpaced ? UNPACED_READ_CHUNK_BYTES : PACED_READ_CHUNK_BYTES;
        this.parallelReads = unpaced ? UNPACED_PARALLEL_READS : PACED_PARALLEL_READS;
        Piece last = pieces[pieces.length - 1];
        this.length = last.offset + last.length;
    }

    static DashFile open(final String manifestUrl, int height, final CookieProvider cookies) throws IOException {
        return open(manifestUrl, height, cookies, true);
    }

    /**
     * Read a manifest's track list without probing a single segment.
     *
     * Opening a DASH file costs a play-info round trip, a manifest fetch and then a probe of every
     * segment in the presentation. Deciding whether the requested raster exists must not cost that,
     * or the answer arrives after the expensive part has already been paid. The field log showed
     * 8/10 sized with total=233723ms for one series, with each quality row repeating the work.
     */
    static Manifest probeManifest(final String manifestUrl, final CookieProvider cookies) throws IOException {
        return parse(withRetries(new CdnRequest<byte[]>() {
            @Override
            public byte[] send() throws IOException {
                return fetch(manifestUrl, cookies);
            }
        }), manifestUrl);
    }

    /** True when the manifest carries a video track at the requested raster. No segments probed. */
    static boolean offersRaster(Manifest manifest, int height) {
        if (manifest == null) return false;
        for (Representation candidate : manifest.representations) {
            if (!"video".equals(candidate.type) || candidate.height <= 0) continue;
            if (matchesQuality(candidate.width, candidate.height, height)) return true;
        }
        return false;
    }

    /**
     * @param allowSubstitute false to refuse a rendition other than the one requested, so the
     *     caller can try a source that does carry it before accepting a downgrade.
     */
    static DashFile open(final String manifestUrl, int height, final CookieProvider cookies,
                         boolean allowSubstitute) throws IOException {
        Manifest manifest = parse(withRetries(new CdnRequest<byte[]>() {
            @Override
            public byte[] send() throws IOException {
                return fetch(manifestUrl, cookies);
            }
        }), manifestUrl);
        // Nearest real track, not an exact match. The manifest is frequently one file served for
        // every requested quality, so an exact raster match fails for most requests and nothing
        // downloads at all. See nearestVideo().
        // Always resolve the nearest real track, so "no video at all" and "video, but not this
        // raster" stay distinguishable. The latter is the common case and must not be reported as
        // a broken manifest.
        final Representation video = nearestVideo(manifest.representations, height);
        final Representation audio = select(manifest.representations, "audio", Integer.MAX_VALUE);
        if (video == null || audio == null) {
            // Only reachable when the manifest genuinely has no such track at all. A wrong height
            // is no longer a failure (nearestVideo picks the closest), so this means the file is
            // audio-only or empty, which is a real error worth naming.
            String available = describeRasters(manifest.representations);
            logI("DASH " + height + "p: manifest has " + (video == null ? "no video track" : "no audio track")
                    + " (offers " + available + ")");
            throw new IOException("manifest has " + (video == null ? "no video track" : "no audio track")
                    + "; offered: " + available);
        }
        // A rendition substituted from a different raster is a last resort, not a first choice.
        // The caller still holds the catalog's own direct MP4 for this exact episode, and that
        // file is at the requested quality. Throwing here makes DashServer try it, and the DASH
        // path is only re-entered with substitution allowed if that origin is gone. Serving a
        // 480p rendition when a correct 2160p MP4 was sitting in the link would be a downgrade
        // the user never asked for.
        if (!allowSubstitute && !matchesQuality(video.width, video.height, height)) {
            throw new NotRequestedRenditionException(height, (int) rasterOf(video.width, video.height));
        }


        List<Segment> videoSegments = buildSegments(video, manifest.presentationSeconds);
        List<Segment> audioSegments = buildSegments(audio, manifest.presentationSeconds);
        Future<byte[]> videoInitFuture = SIZING_POOL.submit(new Callable<byte[]>() {
            @Override
            public byte[] call() throws IOException {
                return withRetries(new CdnRequest<byte[]>() {
                    @Override
                    public byte[] send() throws IOException {
                        return fetch(initializationUrl(video), cookies);
                    }
                });
            }
        });
        Future<byte[]> audioInitFuture = SIZING_POOL.submit(new Callable<byte[]>() {
            @Override
            public byte[] call() throws IOException {
                return withRetries(new CdnRequest<byte[]>() {
                    @Override
                    public byte[] send() throws IOException {
                        return fetch(initializationUrl(audio), cookies);
                    }
                });
            }
        });
        size(videoSegments, audioSegments, cookies);

        byte[] videoInit = await(videoInitFuture);
        byte[] audioInit = await(audioInitFuture);
        int videoId = trackId(videoInit);
        int audioId = videoId + 1;
        long templateTimescale = video.template.timescale;
        long durationUnits = 0;
        for (Segment segment : videoSegments) durationUnits += segment.duration;
        long durationMs = durationUnits * MS_PER_SECOND / templateTimescale;

        List<Segment> ordered = new ArrayList<>();
        List<Integer> trackIds = new ArrayList<>();
        int nextAudio = 0;
        double audioScale = (double) templateTimescale / audio.template.timescale;
        for (int i = 0; i < videoSegments.size(); i++) {
            ordered.add(videoSegments.get(i));
            trackIds.add(videoId);
            boolean last = i + 1 == videoSegments.size();
            long until = last ? Long.MAX_VALUE : videoSegments.get(i + 1).startTime;
            while (nextAudio < audioSegments.size()
                    && (last || audioSegments.get(nextAudio).startTime * audioScale < until)) {
                ordered.add(audioSegments.get(nextAudio++));
                trackIds.add(audioId);
            }
        }

        byte[] moov = moov(videoInit, audioInit, audioId, durationMs);
        byte[] audioSidx = trackIndex(ordered, trackIds, audioId, mediaTimescale(audioInit), audio.template.timescale, 0);
        byte[] videoSidx = trackIndex(ordered, trackIds, videoId, mediaTimescale(videoInit), templateTimescale,
                audioSidx.length);
        byte[] head = concat(slice(videoInit, child(videoInit, 0, videoInit.length, "ftyp")), moov, videoSidx, audioSidx);
        Piece[] pieces = new Piece[ordered.size()];
        long offset = head.length;
        for (int i = 0; i < pieces.length; i++) {
            pieces[i] = new Piece(offset, ordered.get(i), trackIds.get(i));
            offset += pieces[i].length;
        }
        return new DashFile(cookies, head, pieces, isUnpacedCdn(manifestUrl), Math.round(durationMs / 1000.0));
    }

    static boolean isUnpacedCdn(String manifestUrl) {
        return manifestUrl != null && manifestUrl.contains(UNPACED_CDN_HOST);
    }

    String readPattern() {
        return parallelReads + " x " + readChunkBytes / BYTES_PER_KIB + " KiB reads";
    }

    void write(OutputStream out, long start, long end) throws IOException {
        // Socket and direct-interceptor responses use the identical bounded reader.
        try (InputStream in = openRangeStream(start, end)) {
            byte[] buffer = new byte[64 * 1024]; int count;
            while ((count = in.read(buffer)) >= 0) { out.write(buffer, 0, count); out.flush(); }
        }
    }

    private static final class Prefetch {
        final Future<byte[]> future;
        private final AtomicBoolean reserved = new AtomicBoolean(true);
        Prefetch(Future<byte[]> future) { this.future = future; }
        void release() { if (reserved.compareAndSet(true, false)) PREFETCH_SLOTS.release(); }
        void cancel() { future.cancel(true); release(); }
    }

    private Prefetch prefetch(final Piece piece, final long from, final long to, final ReadGroup reads) {
        if (!PREFETCH_SLOTS.tryAcquire()) return null;
        try {
            return new Prefetch(READ_POOL.submit(new Callable<byte[]>() {
                @Override public byte[] call() throws IOException {
                    return withRetries(new CdnRequest<byte[]>() {
                        @Override public byte[] send() throws IOException { return readPiece(piece, from, to, reads); }
                    });
                }
            }));
        } catch (RuntimeException error) { PREFETCH_SLOTS.release(); throw error; }
    }

    InputStream openRangeStream(final long start, final long end) {
        final long begun = System.nanoTime();
        TRANSFER.rangeStarted();
        final ReadGroup reads = new ReadGroup();
        final ArrayDeque<Prefetch> pending = new ArrayDeque<Prefetch>();
        final ArrayDeque<Integer> pendingSizes = new ArrayDeque<Integer>();
        return new InputStream() {
            private long at = start;
            private int index = -1;
            private long inFlightBytes;
            private byte[] currentChunk;
            private int currentOffset, currentLimit;
            private long totalServed;
            private volatile boolean closed;
            private Future<byte[]> currentRead;
            private final byte[] singleByte = new byte[1];

            @Override public int read() throws IOException {
                int n = read(singleByte, 0, 1);
                return n < 0 ? -1 : singleByte[0] & 0xff;
            }

            @Override public int read(byte[] b, int off, int len) throws IOException {
                if (closed) throw new IOException("stream closed");
                if (off < 0 || len < 0 || off > b.length - len) throw new IndexOutOfBoundsException();
                if (len == 0) return 0;
                int total = 0;
                while (total < len) {
                    if (closed) throw new IOException("stream closed");
                    if (currentChunk == null || currentOffset >= currentLimit) {
                        if (!advanceChunk()) return total > 0 ? total : -1;
                    }
                    byte[] chunk = currentChunk;
                    if (closed || chunk == null) throw new IOException("stream closed");
                    int count = Math.min(len - total, currentLimit - currentOffset);
                    System.arraycopy(chunk, currentOffset, b, off + total, count);
                    currentOffset += count; total += count;
                }
                return total;
            }

            private boolean advanceChunk() throws IOException {
                currentChunk = null; // do not retain the previous buffer while awaiting the next
                if (at < head.length && at <= end) {
                    int count = (int) (Math.min(end + 1, head.length) - at);
                    currentChunk = head; currentOffset = (int) at; currentLimit = currentOffset + count;
                    at += count; totalServed += count;
                    if (index < 0 && at <= end) index = pieceAt(at);
                    refillQueue();
                    return true;
                }
                if (index < 0 && at <= end) index = pieceAt(at);
                refillQueue();
                Prefetch next;
                synchronized (pending) {
                    if (closed) throw new IOException("stream closed");
                    next = pending.poll();
                    Integer expected = pendingSizes.poll();
                    if (expected != null) inFlightBytes -= expected;
                    if (next != null) {
                        next.release(); // now one foreground buffer, no longer globally prefetched
                        currentRead = next.future;
                    }
                }
                byte[] chunk;
                if (next == null) {
                    if (at > end || index < 0 || index >= pieces.length) return false;
                    // A full global prefetch budget is backpressure, NOT EOF. Foreground reads
                    // proceed directly, so idle/slow streams cannot deadlock other downloads.
                    final Piece piece = pieces[index];
                    final long from = at - piece.offset;
                    final long to = Math.min(Math.min(end - piece.offset, piece.length - 1), from + readChunkBytes - 1);
                    at = piece.offset + to + 1;
                    if (to == piece.length - 1) index++;
                    chunk = withRetries(new CdnRequest<byte[]>() {
                        @Override public byte[] send() throws IOException { return readPiece(piece, from, to, reads); }
                    });
                } else {
                    refillQueue();
                    try { chunk = await(next.future); }
                    finally { synchronized (pending) { currentRead = null; } }
                }
                if (closed) throw new IOException("stream closed");
                currentChunk = chunk; currentOffset = 0; currentLimit = chunk.length;
                totalServed += chunk.length; TRANSFER.served(chunk.length);
                return true;
            }

            private void refillQueue() {
                synchronized (pending) {
                    while (!closed && at <= end && index >= 0 && index < pieces.length
                            && pending.size() < Math.min(MAX_PENDING_CHUNKS, parallelReads)
                            && inFlightBytes < READ_AHEAD_BYTES) {
                        Piece piece = pieces[index];
                        long from = at - piece.offset;
                        long to = Math.min(Math.min(end - piece.offset, piece.length - 1), from + readChunkBytes - 1);
                        Prefetch item = prefetch(piece, from, to, reads);
                        if (item == null) break;
                        pending.add(item); pendingSizes.add((int) (to - from + 1));
                        inFlightBytes += to - from + 1;
                        at = piece.offset + to + 1;
                        if (to == piece.length - 1) index++;
                    }
                }
            }

            @Override public void close() {
                synchronized (pending) {
                    if (closed) return;
                    closed = true; currentChunk = null;
                    if (currentRead != null) currentRead.cancel(true);
                    for (Prefetch item : pending) item.cancel();
                    pending.clear(); pendingSizes.clear();
                }
                reads.close();
                int others = TRANSFER.rangeEnded();
                double seconds = (System.nanoTime() - begun) / (double) (MS_PER_SECOND * NANOS_PER_MS);
                Log.i(TAG, String.format(Locale.ROOT, "DASH range %d-%d: %.1f MB in %.1f s = %.1f MB/s, %d ranges still open",
                        start, end, totalServed / BYTES_PER_MB, seconds, totalServed / BYTES_PER_MB / seconds, others));
            }
        };
    }

    private static <T> T await(Future<T> task) throws IOException {
        try {
            return task.get();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            throw cause instanceof IOException ? (IOException) cause : new IOException(cause);
        } catch (java.util.concurrent.CancellationException e) {
            InterruptedIOException cancelled = new InterruptedIOException("DASH read cancelled");
            cancelled.initCause(e); throw cancelled;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("DASH read interrupted");
        }
    }

    private int pieceAt(long position) {
        int low = 0;
        int high = pieces.length - 1;
        while (low < high) {
            int mid = (low + high) >>> 1;
            if (pieces[mid].offset + pieces[mid].length <= position) low = mid + 1;
            else high = mid;
        }
        return low;
    }

    private interface CdnRequest<T> {
        T send() throws IOException;
    }

    private static <T> T withRetries(CdnRequest<T> request) throws IOException {
        for (int attempt = 1; ; attempt++) {
            try {
                return request.send();
            } catch (IOException failure) {
                boolean cancelled = failure instanceof InterruptedIOException
                        && !(failure instanceof SocketTimeoutException);
                if (attempt == CDN_ATTEMPTS || cancelled) throw failure;
                TRANSFER.retry();
                Log.w(TAG, "CDN read attempt " + attempt + " of " + CDN_ATTEMPTS + " failed", failure);
                try {
                    Thread.sleep(CDN_RETRY_DELAY_MS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IOException(e);
                }
            }
        }
    }

    private byte[] readPiece(Piece piece, long from, long to, ReadGroup reads) throws IOException {
        long start = piece.prefixBytes + from;
        long end = piece.prefixBytes + to;
        byte[] bytes = new byte[(int) (to - from + 1)];
        ActiveCall active = null;
        long requested = System.nanoTime();
        long answered;
        try {
            active = connect(piece.url, "bytes=" + start + "-" + end, cookies, reads);
            Response response = active.response;
            String contentRange = response.header("Content-Range");
            if (response.code() != HttpURLConnection.HTTP_PARTIAL
                    || contentRange == null || !contentRange.startsWith("bytes " + start + "-" + end + "/")) {
                throw new IOException("expected bytes " + start + "-" + end + ", got " + contentRange + " for " + piece.url);
            }
            answered = System.nanoTime();
            ResponseBody body = response.body();
            if (body == null) throw new IOException("empty body for " + piece.url);
            try (InputStream in = body.byteStream()) {
                for (int got = 0; got < bytes.length; ) {
                    int count = in.read(bytes, got, bytes.length - got);
                    if (count < 0) throw new IOException("segment ended early: " + piece.url);
                    got += count;
                }
            }
        } catch (IOException e) {
            if (reads.isClosed()) throw new InterruptedIOException("read cancelled: " + piece.url);
            throw e;
        } finally {
            if (active != null) active.close();
        }
        TRANSFER.read(bytes.length, answered - requested, System.nanoTime() - answered);
        for (int k = 0; k < TRACK_ID_BYTES; k++) {
            long index = piece.trackIdOffset + k - from;
            if (index >= 0 && index < bytes.length) {
                bytes[(int) index] = (byte) (piece.trackId >>> (Byte.SIZE * (TRACK_ID_BYTES - 1 - k)));
            }
        }
        return bytes;
    }

    private static Manifest parse(byte[] xml, String manifestUrl) throws IOException {
        Manifest manifest = new Manifest();
        List<Representation> representations = manifest.representations;
        try {
            XmlPullParser parser = Xml.newPullParser();
            parser.setInput(new ByteArrayInputStream(xml), null);
            String[] baseUrls = new String[MAX_MANIFEST_DEPTH];
            baseUrls[0] = manifestUrl.substring(0, manifestUrl.lastIndexOf('/') + 1);
            String setType = null;
            int setHeight = 0, setWidth = 0, periods = 0;
            Template setTemplate = null;
            Template template = null;
            Representation representation = null;
            for (int event = parser.getEventType(); event != XmlPullParser.END_DOCUMENT; event = parser.next()) {
                int depth = parser.getDepth();
                if (depth >= MAX_MANIFEST_DEPTH) {
                    throw new IOException("manifest nested deeper than " + MAX_MANIFEST_DEPTH);
                }
                if (event == XmlPullParser.START_TAG) {
                    baseUrls[depth] = baseUrls[depth - 1];
                    String name = parser.getName();
                    if ("MPD".equals(name)) {
                        manifest.presentationSeconds =
                                parseDurationSeconds(parser.getAttributeValue(null, "mediaPresentationDuration"));
                    } else if ("Period".equals(name)) {
                        if (++periods > 1) throw new IOException("Multi-period DASH requires a complete presentation, not one period");
                        if (manifest.presentationSeconds <= 0) manifest.presentationSeconds = parseDurationSeconds(parser.getAttributeValue(null, "duration"));
                    } else if ("BaseURL".equals(name)) {
                        URL base = new URL(baseUrls[depth - 1]);
                        baseUrls[depth - 1] = new URL(base, parser.nextText().trim()).toString();
                        baseUrls[depth] = baseUrls[depth - 1];
                    } else if ("AdaptationSet".equals(name)) {
                        setType = readContentType(parser);
                        setHeight = parseIntAttribute(parser, "height", 0);
                        setWidth = parseIntAttribute(parser, "width", 0);
                        setTemplate = null;
                    } else if ("Representation".equals(name)) {
                        representation = new Representation();
                        representation.id = parser.getAttributeValue(null, "id");
                        representation.height = parseIntAttribute(parser, "height", setHeight);
                        representation.width = parseIntAttribute(parser, "width", setWidth);
                        representation.bandwidth = parseIntAttribute(parser, "bandwidth", 0);
                        String ownType = readContentType(parser);
                        representation.type = ownType != null ? ownType : representation.height > 0 ? "video" : setType;
                    } else if ("SegmentTemplate".equals(name)) {
                        template = new Template();
                        template.timescale = parseIntAttribute(parser, "timescale", 1);
                        template.duration = parseLongAttribute(parser, "duration", 0);
                        template.initialization = parser.getAttributeValue(null, "initialization");
                        template.media = parser.getAttributeValue(null, "media");
                        template.startNumber = parseIntAttribute(parser, "startNumber", 1);
                        if (representation == null) setTemplate = template;
                        else representation.template = template;
                    } else if ("S".equals(name) && template != null) {
                        template.timeline.add(new Interval(parseLongAttribute(parser, "t", -1),
                                parseLongAttribute(parser, "d", 0), parseLongAttribute(parser, "r", 0)));
                    }
                } else if (event == XmlPullParser.END_TAG) {
                    if ("Representation".equals(parser.getName()) && representation != null) {
                        if (representation.template == null) representation.template = setTemplate;
                        representation.baseUrl = baseUrls[depth];
                        if (representation.template != null && representation.template.media != null) {
                            representations.add(representation);
                        }
                        representation = null;
                    } else if ("SegmentTemplate".equals(parser.getName())) {
                        template = null;
                    }
                }
            }
        } catch (XmlPullParserException | NumberFormatException | MalformedURLException malformed) {
            throw new IOException("cannot parse manifest " + manifestUrl, malformed);
        }
        return manifest;
    }

    private static double parseDurationSeconds(String iso8601Duration) {
        if (iso8601Duration == null) return 0;
        Matcher matcher = ISO_DURATION.matcher(iso8601Duration);
        if (!matcher.matches()) throw new NumberFormatException("duration " + iso8601Duration);
        double seconds = 0;
        if (matcher.group(1) != null) seconds += Long.parseLong(matcher.group(1)) * SECONDS_PER_DAY;
        if (matcher.group(2) != null) seconds += Long.parseLong(matcher.group(2)) * SECONDS_PER_HOUR;
        if (matcher.group(3) != null) seconds += Long.parseLong(matcher.group(3)) * SECONDS_PER_MINUTE;
        if (matcher.group(4) != null) seconds += Double.parseDouble(matcher.group(4));
        return seconds;
    }

    private static String readContentType(XmlPullParser parser) {
        String type = parser.getAttributeValue(null, "contentType");
        if (type != null) return type;
        String mime = parser.getAttributeValue(null, "mimeType");
        return mime == null ? null : mime.substring(0, Math.max(mime.indexOf('/'), 0));
    }

    private static Representation select(List<Representation> representations, String type, int quality) {
        Representation best = null;
        for (Representation candidate : representations) {
            if (!type.equals(candidate.type)) continue;
            if ("video".equals(type) && !matchesQuality(candidate.width, candidate.height, quality)) continue;
            if (best == null || candidate.bandwidth > best.bandwidth) best = candidate;
        }
        return best;
    }

    static boolean matchesQuality(int width, int height, int requested) {
        if (requested <= 0 || height <= 0) return false;
        // A 1920x800 cropped movie is 1080p, not a 720p rendition. Allow encoder padding,
        // but never satisfy 1080p with a 480p notice clip just because it is the only track.
        double raster = Math.max(height, width > 0 ? width * 9.0 / 16.0 : height);
        return Math.abs(raster - requested) <= Math.max(8.0, requested * 0.01);
    }

    /**
     * The track to use when the exact requested raster is absent.
     *
     * Refusing outright was worse than useless. The field log for 784222266707137040 (Moana)
     * shows every single quality failing against the same manifest:
     *
     *   1080p -> manifest offers 648p     360p -> manifest offers 648p
     *    480p -> manifest offers 648p
     *
     * and for 4956801153355891744 the 1080p and 2160p rows were answered with 480p. When a 360p
     * request and a 1080p request are both answered by a manifest offering 648p, the manifest is
     * not a per-quality rendition list at all — it is one file served regardless of what was
     * asked. So "the requested quality is not offered" describes almost every request, and a
     * strict match means nothing ever downloads. That is the regression: movies stopped working
     * because no quality matched, and series only worked where a 480p manifest happened to line up.
     *
     * Distance is therefore the rule, in both directions: the nearest real track wins, measured on
     * the honest raster (a 1920x800 crop is 1080p, not 800p). A 360p request may be served a 648p
     * file, and a 1080p request may be served a 648p file, because those are the same file and
     * refusing it helps nobody.
     *
     * The one thing that is still absolute: a notice clip is never an episode. That is enforced
     * upstream by {@link DashServer#isPlaceholderUrl} and is not weakened here, because it does
     * not rest on matching a height — it rests on the file's identity.
     */
    static Representation nearestVideo(List<Representation> representations, int quality) {
        return nearestVideo(representations, quality, true);
    }

    /**
     * @param allowSubstitute when false, an absent raster yields null instead of the nearest
     *     track, so a caller can decide whether a different rendition is acceptable.
     */
    static Representation nearestVideo(List<Representation> representations, int quality,
                                       boolean allowSubstitute) {
        Representation best = null;
        double bestDistance = Double.MAX_VALUE;
        for (Representation candidate : representations) {
            if (!"video".equals(candidate.type) || candidate.height <= 0) continue;
            double distance = Math.abs(rasterOf(candidate.width, candidate.height) - quality);
            // Ties go to the higher bitrate. The earlier form of this test required best != null,
            // which made the first track win every tie unconditionally: with best null the whole
            // tie clause was dead, so a manifest that listed 1080p before 720p kept 1080p even when
            // 720p was the better encode. Track selection must not depend on manifest order.
            boolean better = best == null
                    || distance < bestDistance
                    || (distance == bestDistance && candidate.bandwidth > best.bandwidth);
            if (better) {
                best = candidate;
                bestDistance = distance;
            }
        }
        if (best != null && !allowSubstitute && !matchesQuality(best.width, best.height, quality)) {
            return null;
        }
        if (best != null) {
            int offered = (int) rasterOf(best.width, best.height);
            if (offered != quality) {
                logI("DASH asked " + quality + "p, no exact rendition; using nearest real track "
                        + best.id + " at " + offered + "p");
            }
        } else {
            logI("DASH asked " + quality + "p but the manifest has no video track ("
                    + describeRasters(representations) + ")");
        }
        return best;
    }

    /**
     * The rasters a manifest actually carries, e.g. "480p,720p".
     *
     * Used only to explain a choice, never to make one.
     */
    static String describeRasters(List<Representation> representations) {
        StringBuilder sb = new StringBuilder();
        for (Representation candidate : representations) {
            if (!"video".equals(candidate.type) || candidate.height <= 0) continue;
            int raster = (int) rasterOf(candidate.width, candidate.height);
            String tag = raster + "p";
            if (sb.indexOf(tag) >= 0) continue;
            if (sb.length() > 0) sb.append(',');
            sb.append(tag);
        }
        return sb.length() == 0 ? "no video tracks" : sb.toString();
    }

    /**
     * The manifest holds no rendition at the requested raster, and the caller may still have a
     * better answer than the nearest one offered here. Distinct from a generic IOException so
     * {@link DashServer} can prefer the catalog's direct MP4 and only fall back to substitution
     * when that origin is unavailable.
     */
    static final class NotRequestedRenditionException extends IOException {
        final int requested;
        final int offered;

        NotRequestedRenditionException(int requested, int offered) {
            super("asked " + requested + "p, manifest has no such rendition (nearest " + offered + "p)");
            this.requested = requested;
            this.offered = offered;
        }
    }

    private static double rasterOf(int width, int height) {
        return Math.max(height, width > 0 ? width * 9.0 / 16.0 : height);
    }

    private static void logI(String msg) {
        try { Log.i("MovieBoxPatch", msg); } catch (Throwable ignored) {}
    }

    private static String initializationUrl(Representation representation) throws IOException {
        String initialization = representation.template.initialization;
        if (initialization == null) {
            throw new IOException("representation " + representation.id + " has no initialization");
        }
        return new URL(new URL(representation.baseUrl), initialization.replace(REPRESENTATION_ID, representation.id)
                .replace("$Bandwidth$", String.valueOf(representation.bandwidth))).toString();
    }

    private static List<Segment> buildSegments(Representation representation, double presentationSeconds)
            throws IOException {
        Template template = representation.template;
        if (template.timescale <= 0) throw new IOException("representation " + representation.id + " has no timescale");
        List<Interval> timeline = template.timeline;
        if (timeline.isEmpty() && template.duration > 0 && presentationSeconds > 0) {
            long total = Math.round(presentationSeconds * template.timescale);
            long fullSegments = (total - 1) / template.duration;
            timeline = new ArrayList<>();
            if (fullSegments > 0) timeline.add(new Interval(0, template.duration, fullSegments - 1));
            timeline.add(new Interval(fullSegments * template.duration, total - fullSegments * template.duration, 0));
        }
        if (timeline.isEmpty()) throw new IOException("manifest lacks a segment timeline or segment duration");
        List<Segment> segments = new ArrayList<>();
        long time = 0;
        int number = template.startNumber;
        for (int i = 0; i < timeline.size(); i++) {
            Interval interval = timeline.get(i);
            if (interval.duration <= 0 || interval.repeats < -1) {
                throw new IOException("representation " + representation.id + " has an invalid segment timeline");
            }
            if (interval.startTime >= 0) time = interval.startTime;
            long repeats = interval.repeats;
            if (repeats == -1) {
                long until = i + 1 < timeline.size() ? timeline.get(i + 1).startTime : Math.round(presentationSeconds * template.timescale);
                if (until <= time) throw new IOException("unbounded DASH timeline repetition");
                repeats = (until - time - 1) / interval.duration;
            }
            if (repeats > 50_000 || segments.size() + repeats + 1 > 50_000) throw new IOException("DASH timeline too large");
            for (long repeat = 0; repeat <= repeats; repeat++) {
                Segment segment = new Segment();
                String media = resolveMediaUrl(template.media, representation.id, number++)
                        .replace("$Time$", String.valueOf(time)).replace("$Bandwidth$", String.valueOf(representation.bandwidth));
                segment.url = new URL(new URL(representation.baseUrl), media).toString();
                segment.startTime = time;
                segment.duration = interval.duration;
                time += interval.duration;
                segments.add(segment);
            }
        }
        return segments;
    }

    private static String resolveMediaUrl(String media, String representationId, int number) {
        Matcher matcher = NUMBER.matcher(media.replace(REPRESENTATION_ID, representationId));
        StringBuffer url = new StringBuffer();
        while (matcher.find()) {
            String width = matcher.group(1);
            String value = width == null ? Integer.toString(number)
                    : String.format(Locale.US, "%0" + width + "d", number);
            matcher.appendReplacement(url, Matcher.quoteReplacement(value));
        }
        matcher.appendTail(url);
        return url.toString();
    }

    private static void size(List<Segment> video, List<Segment> audio, final CookieProvider cookies) throws IOException {
        List<Segment> all = new ArrayList<Segment>(video); all.addAll(audio);
        ArrayDeque<Future<Void>> probes = new ArrayDeque<Future<Void>>();
        int next = 0;
        try {
            while (next < all.size() || !probes.isEmpty()) {
                while (next < all.size() && probes.size() < SIZING_THREADS * 2) {
                    final Segment segment = all.get(next++);
                    probes.add(SIZING_POOL.submit(new Callable<Void>() {
                        @Override public Void call() throws IOException {
                            return withRetries(new CdnRequest<Void>() {
                                @Override public Void send() throws IOException { probe(segment, cookies); return null; }
                            });
                        }
                    }));
                }
                Future<Void> completed = probes.poll();
                if (completed != null) await(completed);
            }
        } finally {
            for (Future<Void> probe : probes) if (!probe.isDone()) probe.cancel(true);
        }
    }

    private static void probe(Segment segment, CookieProvider cookies) throws IOException {
        ActiveCall active = connect(segment.url, "bytes=0-" + (PROBE_BYTES - 1), cookies, null);
        try {
            Response response = active.response;
            ResponseBody body = response.body();
            if (body == null) throw new IOException("empty body for " + segment.url);
            try (InputStream in = body.byteStream()) {
                String contentRange = response.header("Content-Range");
                int slash = contentRange == null ? -1 : contentRange.indexOf('/');
                segment.byteLength = slash >= 0
                        ? Long.parseLong(contentRange.substring(slash + 1).trim())
                        : body.contentLength();
                if (segment.byteLength <= 0) throw new IOException("no size for " + segment.url);
                byte[] prefix = new byte[PROBE_BYTES];
                int got = 0;
                while (got < prefix.length) {
                    int count = in.read(prefix, got, prefix.length - got);
                    if (count < 0) break;
                    got += count;
                }
                int offset = 0;
                if (got >= BOX_HEADER && "styp".equals(readBoxType(prefix, 0))) offset += boxSize(prefix, 0);
                if (got >= offset + BOX_HEADER && "sidx".equals(readBoxType(prefix, offset))) offset += boxSize(prefix, offset);
                segment.prefixBytes = offset;
                segment.trackIdOffset = trackIdOffset(prefix, offset, got);
            }
        } catch (NumberFormatException malformed) {
            throw new IOException("unreadable Content-Range for " + segment.url, malformed);
        } finally {
            active.close();
        }
    }

    private static int trackIdOffset(byte[] prefix, int moof, int end) throws IOException {
        if (moof + BOX_HEADER > end || !"moof".equals(readBoxType(prefix, moof))) {
            throw new IOException("segment does not start with moof");
        }
        int moofEnd = (int) Math.min((long) moof + boxSize(prefix, moof), end);
        int traf = moof + BOX_HEADER;
        while (traf + BOX_HEADER <= moofEnd) {
            int trafSize = boxSize(prefix, traf);
            if ("traf".equals(readBoxType(prefix, traf))) {
                int trafEnd = (int) Math.min((long) traf + trafSize, end);
                int tfhd = traf + BOX_HEADER;
                while (tfhd + FULL_BOX_HEADER + TRACK_ID_BYTES <= trafEnd) {
                    if ("tfhd".equals(readBoxType(prefix, tfhd))) return tfhd + FULL_BOX_HEADER;
                    tfhd += boxSize(prefix, tfhd);
                }
            }
            traf += trafSize;
        }
        throw new IOException("segment lacks a tfhd within " + end + " bytes");
    }

    private static byte[] fetch(String url, CookieProvider cookies) throws IOException {
        ActiveCall active = connect(url, null, cookies, null);
        try {
            ResponseBody body = active.response.body();
            if (body == null) throw new IOException("empty body for " + url);
            return body.bytes();
        } finally {
            active.close();
        }
    }

    private static ActiveCall connect(String url, String range, CookieProvider cookies, ReadGroup reads)
            throws IOException {
        String cookie = cookies.current();
        ActiveCall active = request(url, range, cookie, reads);
        if (active.response.code() == HttpURLConnection.HTTP_FORBIDDEN) {
            active.close();
            active = request(url, range, cookies.refresh(cookie), reads);
        }
        int code = active.response.code();
        if (code != HttpURLConnection.HTTP_OK && code != HttpURLConnection.HTTP_PARTIAL) {
            active.close();
            throw new IOException("HTTP " + code + " for " + url);
        }
        return active;
    }

    private static ActiveCall request(String url, String range, String cookie, ReadGroup reads)
            throws IOException {
        Request.Builder rb = new Request.Builder()
                .url(url)
                .header("Cookie", cookie != null ? cookie : "");
        if (range != null) rb.header("Range", range);
        Call call = getCdnClient().newCall(rb.build());
        if (reads != null) reads.add(call);
        try {
            return new ActiveCall(call, call.execute(), reads);
        } catch (Throwable e) {
            if (reads != null) reads.remove(call);
            if (e instanceof IOException) throw (IOException) e;
            throw new IOException(e);
        }
    }

    private static byte[] moov(byte[] videoInit, byte[] audioInit, int audioId, long durationMs) throws IOException {
        Box videoMoov = child(videoInit, 0, videoInit.length, "moov");
        Box audioMoov = child(audioInit, 0, audioInit.length, "moov");
        byte[] mvhd = slice(videoInit, child(videoInit, videoMoov.offset + BOX_HEADER, videoMoov.end(), "mvhd"));
        int version = mvhd[VERSION_AT];
        long movieTimescale = u32(mvhd, version == 1 ? V1_TIMESCALE : V0_TIMESCALE);
        putDuration(mvhd, version == 1 ? V1_DURATION : V0_DURATION, version,
                durationMs * movieTimescale / MS_PER_SECOND);
        putU32(mvhd, mvhd.length - U32_BYTES, audioId + 1);

        byte[] videoTrak = withDurations(slice(videoInit, trak(videoInit)), movieTimescale, durationMs);
        byte[] audioTrak = withDurations(slice(audioInit, trak(audioInit)), movieTimescale, durationMs);
        Box tkhd = child(audioTrak, BOX_HEADER, audioTrak.length, "tkhd");
        int trackIdAt = audioTrak[tkhd.offset + VERSION_AT] == 1 ? TKHD_V1_TRACK_ID : TKHD_V0_TRACK_ID;
        putU32(audioTrak, tkhd.offset + trackIdAt, audioId);

        byte[] videoTrex = trex(videoInit, videoMoov);
        byte[] audioTrex = trex(audioInit, audioMoov);
        putU32(audioTrex, FULL_BOX_HEADER, audioId);
        return box("moov", concat(mvhd, videoTrak, audioTrak, box("mvex", concat(videoTrex, audioTrex))));
    }

    private static Box trak(byte[] init) throws IOException {
        Box moov = child(init, 0, init.length, "moov");
        return child(init, moov.offset + BOX_HEADER, moov.end(), "trak");
    }

    private static byte[] trex(byte[] init, Box moov) throws IOException {
        Box mvex = child(init, moov.offset + BOX_HEADER, moov.end(), "mvex");
        return slice(init, child(init, mvex.offset + BOX_HEADER, mvex.end(), "trex"));
    }

    private static long mediaTimescale(byte[] init) throws IOException {
        Box trak = trak(init);
        Box mdia = child(init, trak.offset + BOX_HEADER, trak.end(), "mdia");
        Box mdhd = child(init, mdia.offset + BOX_HEADER, mdia.end(), "mdhd");
        return u32(init, mdhd.offset + (init[mdhd.offset + VERSION_AT] == 1 ? V1_TIMESCALE : V0_TIMESCALE));
    }

    private static int trackId(byte[] init) throws IOException {
        Box trak = trak(init);
        Box tkhd = child(init, trak.offset + BOX_HEADER, trak.end(), "tkhd");
        int trackIdAt = init[tkhd.offset + VERSION_AT] == 1 ? TKHD_V1_TRACK_ID : TKHD_V0_TRACK_ID;
        return (int) u32(init, tkhd.offset + trackIdAt);
    }

    private static byte[] withDurations(byte[] trak, long movieTimescale, long durationMs) throws IOException {
        Box tkhd = child(trak, BOX_HEADER, trak.length, "tkhd");
        int version = trak[tkhd.offset + VERSION_AT];
        putDuration(trak, tkhd.offset + (version == 1 ? TKHD_V1_DURATION : TKHD_V0_DURATION), version,
                durationMs * movieTimescale / MS_PER_SECOND);
        Box mdia = child(trak, BOX_HEADER, trak.length, "mdia");
        Box mdhd = child(trak, mdia.offset + BOX_HEADER, mdia.end(), "mdhd");
        version = trak[mdhd.offset + VERSION_AT];
        long mediaTimescale = u32(trak, mdhd.offset + (version == 1 ? V1_TIMESCALE : V0_TIMESCALE));
        putDuration(trak, mdhd.offset + (version == 1 ? V1_DURATION : V0_DURATION), version,
                durationMs * mediaTimescale / MS_PER_SECOND);
        return trak;
    }

    private static byte[] trackIndex(List<Segment> ordered, List<Integer> trackIds, int trackId, long mediaTimescale,
                                     long templateTimescale, long bytesAfterIndex) {
        List<Segment> segments = new ArrayList<>();
        List<Long> starts = new ArrayList<>();
        long position = 0;
        for (int i = 0; i < ordered.size(); i++) {
            Segment segment = ordered.get(i);
            if (trackIds.get(i) == trackId) {
                segments.add(segment);
                starts.add(position);
            }
            position += segment.byteLength - segment.prefixBytes;
        }
        List<Reference> references = new ArrayList<>();
        long elapsed = segments.get(0).startTime;
        long earliestTime = elapsed * mediaTimescale / templateTimescale;
        long indexedEnd = earliestTime;
        for (int i = 0; i < segments.size(); i++) {
            long next = i + 1 < starts.size() ? starts.get(i + 1) : position;
            elapsed += segments.get(i).duration;
            long end = elapsed * mediaTimescale / templateTimescale;
            references.add(new Reference(next - starts.get(i), end - indexedEnd));
            indexedEnd = end;
        }
        return sidx(trackId, mediaTimescale, earliestTime, bytesAfterIndex + starts.get(0), references);
    }

    private static byte[] sidx(int referenceId, long timescale, long earliestTime, long firstOffset,
                               List<Reference> references) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] fixed = new byte[SIDX_FIXED_BYTES];
        putU32(fixed, SIDX_REFERENCE_ID, referenceId);
        putU32(fixed, SIDX_TIMESCALE, timescale);
        putU32(fixed, SIDX_EARLIEST_TIME, earliestTime);
        putU32(fixed, SIDX_FIRST_OFFSET, firstOffset);
        putU16(fixed, SIDX_REFERENCE_COUNT, references.size());
        out.write(fixed, 0, fixed.length);
        byte[] entry = new byte[SIDX_REFERENCE_BYTES];
        for (Reference reference : references) {
            putU32(entry, REFERENCE_SIZE_AT, reference.byteLength);
            putU32(entry, REFERENCE_DURATION_AT, reference.duration);
            putU32(entry, REFERENCE_SAP_AT, SAP_FLAGS);
            out.write(entry, 0, entry.length);
        }
        return box("sidx", out.toByteArray());
    }

    private static Box child(byte[] data, int from, int end, String type) throws IOException {
        int at = from;
        while (at + BOX_HEADER <= end) {
            int size = boxSize(data, at);
            if ((long) at + size > end) throw new IOException("box " + readBoxType(data, at) + " overruns its parent");
            if (type.equals(readBoxType(data, at))) return new Box(at, size);
            at += size;
        }
        throw new IOException("missing " + type + " box");
    }

    private static int boxSize(byte[] data, int at) throws IOException {
        long size = u32(data, at);
        if (size < BOX_HEADER || size > Integer.MAX_VALUE) throw new IOException("unsupported box size " + size);
        return (int) size;
    }

    private static String readBoxType(byte[] data, int at) {
        return new String(data, at + BOX_TYPE_AT, BOX_TYPE_AT, StandardCharsets.ISO_8859_1);
    }

    private static long u32(byte[] data, int at) {
        return ((data[at] & 0xFFL) << 24) | ((data[at + 1] & 0xFFL) << 16)
                | ((data[at + 2] & 0xFFL) << 8) | (data[at + 3] & 0xFFL);
    }

    private static void putU32(byte[] data, int at, long value) {
        data[at] = (byte) (value >>> 24);
        data[at + 1] = (byte) (value >>> 16);
        data[at + 2] = (byte) (value >>> 8);
        data[at + 3] = (byte) value;
    }

    private static void putU16(byte[] data, int at, int value) {
        data[at] = (byte) (value >>> 8);
        data[at + 1] = (byte) value;
    }

    private static void putDuration(byte[] data, int at, int version, long value) {
        if (version == 1) {
            putU32(data, at, value >>> Integer.SIZE);
            putU32(data, at + U32_BYTES, value);
        } else {
            putU32(data, at, value);
        }
    }

    private static byte[] slice(byte[] data, Box box) {
        byte[] out = new byte[box.size];
        System.arraycopy(data, box.offset, out, 0, box.size);
        return out;
    }

    private static byte[] box(String type, byte[] payload) {
        byte[] out = new byte[BOX_HEADER + payload.length];
        putU32(out, 0, out.length);
        System.arraycopy(type.getBytes(StandardCharsets.ISO_8859_1), 0, out, BOX_TYPE_AT, BOX_TYPE_AT);
        System.arraycopy(payload, 0, out, BOX_HEADER, payload.length);
        return out;
    }

    private static byte[] concat(byte[]... parts) {
        int total = 0;
        for (byte[] part : parts) total += part.length;
        byte[] out = new byte[total];
        int at = 0;
        for (byte[] part : parts) {
            System.arraycopy(part, 0, out, at, part.length);
            at += part.length;
        }
        return out;
    }

    private static int parseIntAttribute(XmlPullParser parser, String name, int fallback) {
        String value = parser.getAttributeValue(null, name);
        return value == null ? fallback : Integer.parseInt(value);
    }

    private static long parseLongAttribute(XmlPullParser parser, String name, long fallback) {
        String value = parser.getAttributeValue(null, name);
        return value == null ? fallback : Long.parseLong(value);
    }
}
