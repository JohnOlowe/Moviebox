package com.transsion.transfer.androidasync;

import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import bv.h;
import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.g;
import com.transsion.transfer.androidasync.future.w;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectionKey;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: source */
public class AsyncServer {

    /* renamed from: g  reason: collision with root package name */
    static AsyncServer f67272g = new AsyncServer();

    /* renamed from: h  reason: collision with root package name */
    private static ExecutorService f67273h = A("AsyncServer-worker-");
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final Comparator f67274i = new Comparator<InetAddress>() {
        public int compare(InetAddress inetAddress, InetAddress inetAddress2) {
            boolean z10 = inetAddress instanceof Inet4Address;
            if (z10 && (inetAddress2 instanceof Inet4Address)) {
                return 0;
            }
            if (!(inetAddress instanceof Inet6Address) || !(inetAddress2 instanceof Inet6Address)) {
                return (!z10 || !(inetAddress2 instanceof Inet6Address)) ? 1 : -1;
            }
            return 0;
        }
    };

    /* renamed from: j  reason: collision with root package name */
    private static ExecutorService f67275j = A("AsyncServer-resolver-");
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final ThreadLocal f67276k = new ThreadLocal();
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public x f67277a;

    /* renamed from: b  reason: collision with root package name */
    String f67278b;

    /* renamed from: c  reason: collision with root package name */
    boolean f67279c;

    /* renamed from: d  reason: collision with root package name */
    int f67280d;

    /* renamed from: e  reason: collision with root package name */
    PriorityQueue f67281e;

    /* renamed from: f  reason: collision with root package name */
    Thread f67282f;

    /* compiled from: source */
    private static class AsyncSelectorException extends IOException {
        public AsyncSelectorException(Exception exc) {
            super(exc);
        }
    }

    /* compiled from: source */
    private static class RunnableWrapper implements Runnable {
        Handler handler;
        boolean hasRun;
        Runnable runnable;
        ThreadQueue threadQueue;

        private RunnableWrapper() {
        }

        public void run() {
            synchronized (this) {
                try {
                    if (!this.hasRun) {
                        this.hasRun = true;
                        try {
                            this.runnable.run();
                        } finally {
                            this.threadQueue.remove(this);
                            this.handler.removeCallbacks(this);
                            this.threadQueue = null;
                            this.handler = null;
                            this.runnable = null;
                        }
                    }
                } catch (Throwable th2) {
                    while (true) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* compiled from: source */
    private static class Scheduled implements com.transsion.transfer.androidasync.future.a, Runnable {
        boolean cancelled;
        public Runnable runnable;
        public AsyncServer server;
        public long time;

        public Scheduled(AsyncServer asyncServer, Runnable runnable2, long j11) {
            this.server = asyncServer;
            this.runnable = runnable2;
            this.time = j11;
        }

        public boolean cancel() {
            boolean remove;
            synchronized (this.server) {
                remove = this.server.f67281e.remove(this);
                this.cancelled = remove;
            }
            return remove;
        }

        public boolean isCancelled() {
            return this.cancelled;
        }

        public boolean isDone() {
            boolean z10;
            synchronized (this.server) {
                try {
                    if (this.cancelled || this.server.f67281e.contains(this)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return z10;
        }

        public void run() {
            this.runnable.run();
        }
    }

    /* compiled from: source */
    static class Scheduler implements Comparator<Scheduled> {
        public static Scheduler INSTANCE = new Scheduler();

        private Scheduler() {
        }

        public int compare(Scheduled scheduled, Scheduled scheduled2) {
            long j11 = scheduled.time;
            long j12 = scheduled2.time;
            if (j11 == j12) {
                return 0;
            }
            return j11 > j12 ? 1 : -1;
        }
    }

    /* compiled from: source */
    class a implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ bv.b f67287a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ w f67288b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ InetSocketAddress f67289c;

        a(bv.b bVar, w wVar, InetSocketAddress inetSocketAddress) {
            this.f67287a = bVar;
            this.f67288b = wVar;
            this.f67289c = inetSocketAddress;
        }

        /* renamed from: b */
        public void a(Exception exc, InetAddress inetAddress) {
            if (exc != null) {
                this.f67287a.a(exc, (j) null);
                this.f67288b.G(exc);
                return;
            }
            this.f67288b.E((b) AsyncServer.this.l(new InetSocketAddress(inetAddress, this.f67289c.getPort()), this.f67287a));
        }
    }

    /* compiled from: source */
    private class b extends w {

        /* renamed from: f  reason: collision with root package name */
        SocketChannel f67291f;

        /* renamed from: g  reason: collision with root package name */
        bv.b f67292g;

        /* access modifiers changed from: protected */
        public void cancelCleanup() {
            super.cancelCleanup();
            try {
                SocketChannel socketChannel = this.f67291f;
                if (socketChannel != null) {
                    socketChannel.close();
                }
            } catch (IOException unused) {
            }
        }

        private b() {
        }
    }

    /* compiled from: source */
    private static class c implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final ThreadGroup f67294a;

        /* renamed from: b  reason: collision with root package name */
        private final AtomicInteger f67295b = new AtomicInteger(1);

        /* renamed from: c  reason: collision with root package name */
        private final String f67296c;

        c(String str) {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.f67294a = threadGroup;
            this.f67296c = str;
        }

        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.f67294a;
            Thread thread = new Thread(threadGroup, runnable, this.f67296c + this.f67295b.getAndIncrement(), 0);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    /* compiled from: source */
    private static class d {

        /* renamed from: a  reason: collision with root package name */
        Object f67297a;

        private d() {
        }
    }

    public AsyncServer() {
        this((String) null);
    }

    private static ExecutorService A(String str) {
        return new ThreadPoolExecutor(0, 4, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new c(str));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:19|20|29) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        I(r4, r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r0.d().close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0036 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void F() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.transsion.transfer.androidasync.x r0 = r4.f67277a     // Catch:{ all -> 0x0024 }
            if (r0 != 0) goto L_0x002f
            com.transsion.transfer.androidasync.x r0 = new com.transsion.transfer.androidasync.x     // Catch:{ IOException -> 0x0026 }
            java.nio.channels.spi.SelectorProvider r1 = java.nio.channels.spi.SelectorProvider.provider()     // Catch:{ IOException -> 0x0026 }
            java.nio.channels.spi.AbstractSelector r1 = r1.openSelector()     // Catch:{ IOException -> 0x0026 }
            r0.<init>(r1)     // Catch:{ IOException -> 0x0026 }
            r4.f67277a = r0     // Catch:{ IOException -> 0x0026 }
            java.util.PriorityQueue r1 = r4.f67281e     // Catch:{ IOException -> 0x0026 }
            com.transsion.transfer.androidasync.AsyncServer$8 r2 = new com.transsion.transfer.androidasync.AsyncServer$8     // Catch:{ all -> 0x0024 }
            java.lang.String r3 = r4.f67278b     // Catch:{ all -> 0x0024 }
            r2.<init>(r3, r0, r1)     // Catch:{ all -> 0x0024 }
            r4.f67282f = r2     // Catch:{ all -> 0x0024 }
            r2.start()     // Catch:{ all -> 0x0024 }
            monitor-exit(r4)     // Catch:{ all -> 0x0024 }
            return
        L_0x0024:
            r0 = move-exception
            goto L_0x003e
        L_0x0026:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch:{ all -> 0x0024 }
            java.lang.String r2 = "unable to create selector?"
            r1.<init>(r2, r0)     // Catch:{ all -> 0x0024 }
            throw r1     // Catch:{ all -> 0x0024 }
        L_0x002f:
            java.util.PriorityQueue r1 = r4.f67281e     // Catch:{ all -> 0x0024 }
            monitor-exit(r4)     // Catch:{ all -> 0x0024 }
            I(r4, r0, r1)     // Catch:{ AsyncSelectorException -> 0x0036 }
            goto L_0x003d
        L_0x0036:
            java.nio.channels.Selector r0 = r0.d()     // Catch:{ Exception -> 0x003d }
            r0.close()     // Catch:{ Exception -> 0x003d }
        L_0x003d:
            return
        L_0x003e:
            monitor-exit(r4)     // Catch:{ all -> 0x0024 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.AsyncServer.F():void");
    }

    /* access modifiers changed from: private */
    public static void G(AsyncServer asyncServer, x xVar, PriorityQueue priorityQueue) {
        while (true) {
            try {
                I(asyncServer, xVar, priorityQueue);
            } catch (AsyncSelectorException e11) {
                boolean z10 = e11.getCause() instanceof ClosedSelectorException;
                com.transsion.transfer.androidasync.util.d.a(xVar);
            }
            synchronized (asyncServer) {
                try {
                    if (xVar.isOpen()) {
                        if (xVar.h().size() <= 0) {
                            if (priorityQueue.size() <= 0) {
                                break;
                            }
                        }
                    } else {
                        break;
                    }
                } finally {
                }
            }
        }
        J(xVar);
        if (asyncServer.f67277a == xVar) {
            asyncServer.f67281e = new PriorityQueue(1, Scheduler.INSTANCE);
            asyncServer.f67277a = null;
            asyncServer.f67282f = null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: java.nio.channels.SelectionKey} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.nio.channels.SelectionKey} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: java.io.Closeable[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v11, resolved type: java.nio.channels.SocketChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: java.nio.channels.SelectionKey} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.nio.channels.SelectionKey} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.nio.channels.SelectionKey} */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0029, code lost:
        if (r11 == false) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002d, code lost:
        if (r2 != Long.MAX_VALUE) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r10.k();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0036, code lost:
        r10.l(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0039, code lost:
        r11 = r10.n();
        r2 = r11.iterator();
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void I(com.transsion.transfer.androidasync.AsyncServer r9, com.transsion.transfer.androidasync.x r10, java.util.PriorityQueue r11) {
        /*
            r0 = 1
            r1 = 0
            long r2 = z(r9, r11)
            monitor-enter(r9)     // Catch:{ Exception -> 0x0033 }
            int r11 = r10.m()     // Catch:{ all -> 0x0022 }
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r11 != 0) goto L_0x0027
            java.util.Set r11 = r10.h()     // Catch:{ all -> 0x0022 }
            int r11 = r11.size()     // Catch:{ all -> 0x0022 }
            if (r11 != 0) goto L_0x0025
            int r11 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r11 != 0) goto L_0x0025
            monitor-exit(r9)     // Catch:{ all -> 0x0022 }
            return
        L_0x0022:
            r10 = move-exception
            goto L_0x013b
        L_0x0025:
            r11 = r0
            goto L_0x0028
        L_0x0027:
            r11 = r1
        L_0x0028:
            monitor-exit(r9)     // Catch:{ all -> 0x0022 }
            if (r11 == 0) goto L_0x0039
            int r11 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r11 != 0) goto L_0x0036
            r10.k()     // Catch:{ Exception -> 0x0033 }
            goto L_0x0039
        L_0x0033:
            r9 = move-exception
            goto L_0x013d
        L_0x0036:
            r10.l(r2)     // Catch:{ Exception -> 0x0033 }
        L_0x0039:
            java.util.Set r11 = r10.n()
            java.util.Iterator r2 = r11.iterator()
        L_0x0041:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0137
            java.lang.Object r3 = r2.next()
            java.nio.channels.SelectionKey r3 = (java.nio.channels.SelectionKey) r3
            boolean r4 = r3.isAcceptable()     // Catch:{ CancelledKeyException -> 0x0041 }
            r5 = 0
            if (r4 == 0) goto L_0x00b4
            java.nio.channels.SelectableChannel r4 = r3.channel()     // Catch:{ CancelledKeyException -> 0x0041 }
            java.nio.channels.ServerSocketChannel r4 = (java.nio.channels.ServerSocketChannel) r4     // Catch:{ CancelledKeyException -> 0x0041 }
            java.nio.channels.SocketChannel r4 = r4.accept()     // Catch:{ IOException -> 0x00a6 }
            if (r4 != 0) goto L_0x0061
            goto L_0x0041
        L_0x0061:
            r4.configureBlocking(r1)     // Catch:{ IOException -> 0x00a3 }
            java.net.Socket r6 = r4.socket()     // Catch:{ IOException -> 0x00a3 }
            r6.setKeepAlive(r0)     // Catch:{ IOException -> 0x00a3 }
            java.net.Socket r6 = r4.socket()     // Catch:{ IOException -> 0x00a3 }
            r6.setTcpNoDelay(r0)     // Catch:{ IOException -> 0x00a3 }
            java.net.Socket r6 = r4.socket()     // Catch:{ IOException -> 0x00a3 }
            r6.setSoLinger(r0, r1)     // Catch:{ IOException -> 0x00a3 }
            java.nio.channels.Selector r6 = r10.d()     // Catch:{ IOException -> 0x00a3 }
            java.nio.channels.SelectionKey r5 = r4.register(r6, r0)     // Catch:{ IOException -> 0x00a3 }
            java.lang.Object r3 = r3.attachment()     // Catch:{ IOException -> 0x00a3 }
            bv.f r3 = (bv.f) r3     // Catch:{ IOException -> 0x00a3 }
            com.transsion.transfer.androidasync.AsyncNetworkSocket r6 = new com.transsion.transfer.androidasync.AsyncNetworkSocket     // Catch:{ IOException -> 0x00a3 }
            r6.<init>()     // Catch:{ IOException -> 0x00a3 }
            java.net.Socket r7 = r4.socket()     // Catch:{ IOException -> 0x00a3 }
            java.net.SocketAddress r7 = r7.getRemoteSocketAddress()     // Catch:{ IOException -> 0x00a3 }
            java.net.InetSocketAddress r7 = (java.net.InetSocketAddress) r7     // Catch:{ IOException -> 0x00a3 }
            r6.f(r4, r7)     // Catch:{ IOException -> 0x00a3 }
            r6.y(r9, r5)     // Catch:{ IOException -> 0x00a3 }
            r5.attach(r6)     // Catch:{ IOException -> 0x00a3 }
            r3.w(r6)     // Catch:{ IOException -> 0x00a3 }
            goto L_0x0041
        L_0x00a3:
            r3 = r5
            r5 = r4
            goto L_0x00a7
        L_0x00a6:
            r3 = r5
        L_0x00a7:
            java.io.Closeable[] r4 = new java.io.Closeable[r0]     // Catch:{ CancelledKeyException -> 0x0041 }
            r4[r1] = r5     // Catch:{ CancelledKeyException -> 0x0041 }
            com.transsion.transfer.androidasync.util.d.a(r4)     // Catch:{ CancelledKeyException -> 0x0041 }
            if (r3 == 0) goto L_0x0041
            r3.cancel()     // Catch:{ CancelledKeyException -> 0x0041 }
            goto L_0x0041
        L_0x00b4:
            boolean r4 = r3.isReadable()     // Catch:{ CancelledKeyException -> 0x0041 }
            if (r4 == 0) goto L_0x00c9
            java.lang.Object r3 = r3.attachment()     // Catch:{ CancelledKeyException -> 0x0041 }
            com.transsion.transfer.androidasync.AsyncNetworkSocket r3 = (com.transsion.transfer.androidasync.AsyncNetworkSocket) r3     // Catch:{ CancelledKeyException -> 0x0041 }
            int r3 = r3.q()     // Catch:{ CancelledKeyException -> 0x0041 }
            r9.B(r3)     // Catch:{ CancelledKeyException -> 0x0041 }
            goto L_0x0041
        L_0x00c9:
            boolean r4 = r3.isWritable()     // Catch:{ CancelledKeyException -> 0x0041 }
            if (r4 == 0) goto L_0x00da
            java.lang.Object r3 = r3.attachment()     // Catch:{ CancelledKeyException -> 0x0041 }
            com.transsion.transfer.androidasync.AsyncNetworkSocket r3 = (com.transsion.transfer.androidasync.AsyncNetworkSocket) r3     // Catch:{ CancelledKeyException -> 0x0041 }
            r3.m()     // Catch:{ CancelledKeyException -> 0x0041 }
            goto L_0x0041
        L_0x00da:
            boolean r4 = r3.isConnectable()     // Catch:{ CancelledKeyException -> 0x0041 }
            if (r4 == 0) goto L_0x012f
            java.lang.Object r4 = r3.attachment()     // Catch:{ CancelledKeyException -> 0x0041 }
            com.transsion.transfer.androidasync.AsyncServer$b r4 = (com.transsion.transfer.androidasync.AsyncServer.b) r4     // Catch:{ CancelledKeyException -> 0x0041 }
            java.nio.channels.SelectableChannel r6 = r3.channel()     // Catch:{ CancelledKeyException -> 0x0041 }
            java.nio.channels.SocketChannel r6 = (java.nio.channels.SocketChannel) r6     // Catch:{ CancelledKeyException -> 0x0041 }
            r3.interestOps(r0)     // Catch:{ CancelledKeyException -> 0x0041 }
            r6.finishConnect()     // Catch:{ IOException -> 0x0117 }
            com.transsion.transfer.androidasync.AsyncNetworkSocket r7 = new com.transsion.transfer.androidasync.AsyncNetworkSocket     // Catch:{ IOException -> 0x0117 }
            r7.<init>()     // Catch:{ IOException -> 0x0117 }
            r7.y(r9, r3)     // Catch:{ IOException -> 0x0117 }
            java.net.Socket r8 = r6.socket()     // Catch:{ IOException -> 0x0117 }
            java.net.SocketAddress r8 = r8.getRemoteSocketAddress()     // Catch:{ IOException -> 0x0117 }
            java.net.InetSocketAddress r8 = (java.net.InetSocketAddress) r8     // Catch:{ IOException -> 0x0117 }
            r7.f(r6, r8)     // Catch:{ IOException -> 0x0117 }
            r3.attach(r7)     // Catch:{ IOException -> 0x0117 }
            boolean r3 = r4.J(r7)     // Catch:{ CancelledKeyException -> 0x0041 }
            if (r3 == 0) goto L_0x0041
            bv.b r3 = r4.f67292g     // Catch:{ CancelledKeyException -> 0x0041 }
            r3.a(r5, r7)     // Catch:{ CancelledKeyException -> 0x0041 }
            goto L_0x0041
        L_0x0117:
            r7 = move-exception
            r3.cancel()     // Catch:{ CancelledKeyException -> 0x0041 }
            java.io.Closeable[] r3 = new java.io.Closeable[r0]     // Catch:{ CancelledKeyException -> 0x0041 }
            r3[r1] = r6     // Catch:{ CancelledKeyException -> 0x0041 }
            com.transsion.transfer.androidasync.util.d.a(r3)     // Catch:{ CancelledKeyException -> 0x0041 }
            boolean r3 = r4.G(r7)     // Catch:{ CancelledKeyException -> 0x0041 }
            if (r3 == 0) goto L_0x0041
            bv.b r3 = r4.f67292g     // Catch:{ CancelledKeyException -> 0x0041 }
            r3.a(r7, r5)     // Catch:{ CancelledKeyException -> 0x0041 }
            goto L_0x0041
        L_0x012f:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch:{ CancelledKeyException -> 0x0041 }
            java.lang.String r4 = "Unknown key state."
            r3.<init>(r4)     // Catch:{ CancelledKeyException -> 0x0041 }
            throw r3     // Catch:{ CancelledKeyException -> 0x0041 }
        L_0x0137:
            r11.clear()
            return
        L_0x013b:
            monitor-exit(r9)     // Catch:{ all -> 0x0022 }
            throw r10     // Catch:{ Exception -> 0x0033 }
        L_0x013d:
            com.transsion.transfer.androidasync.AsyncServer$AsyncSelectorException r10 = new com.transsion.transfer.androidasync.AsyncServer$AsyncSelectorException
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.AsyncServer.I(com.transsion.transfer.androidasync.AsyncServer, com.transsion.transfer.androidasync.x, java.util.PriorityQueue):void");
    }

    /* access modifiers changed from: private */
    public static void J(x xVar) {
        K(xVar);
        com.transsion.transfer.androidasync.util.d.a(xVar);
    }

    private static void K(x xVar) {
        try {
            for (SelectionKey selectionKey : xVar.h()) {
                com.transsion.transfer.androidasync.util.d.a(selectionKey.channel());
                try {
                    selectionKey.cancel();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
    }

    private static void N(x xVar) {
        f67273h.execute(new e(xVar));
    }

    public static AsyncServer r() {
        return f67272g;
    }

    /* access modifiers changed from: private */
    public void s(AsyncNetworkSocket asyncNetworkSocket) {
        SelectionKey i11 = asyncNetworkSocket.j().i(this.f67277a.d());
        i11.attach(asyncNetworkSocket);
        asyncNetworkSocket.y(this, i11);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ InetAddress u(InetAddress[] inetAddressArr) {
        return inetAddressArr[0];
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void v(Runnable runnable, Semaphore semaphore) {
        runnable.run();
        semaphore.release();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void w(x xVar) {
        try {
            xVar.p();
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void x(x xVar) {
        try {
            xVar.p();
        } catch (Exception unused) {
        }
    }

    private static long z(AsyncServer asyncServer, PriorityQueue priorityQueue) {
        Scheduled scheduled;
        long j11 = Long.MAX_VALUE;
        while (true) {
            synchronized (asyncServer) {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    scheduled = null;
                    if (priorityQueue.size() > 0) {
                        Scheduled scheduled2 = (Scheduled) priorityQueue.remove();
                        long j12 = scheduled2.time;
                        if (j12 <= elapsedRealtime) {
                            scheduled = scheduled2;
                        } else {
                            priorityQueue.add(scheduled2);
                            j11 = j12 - elapsedRealtime;
                        }
                    }
                } catch (Throwable th2) {
                    while (true) {
                        throw th2;
                    }
                }
            }
            if (scheduled == null) {
                asyncServer.f67280d = 0;
                return j11;
            }
            scheduled.run();
        }
    }

    public com.transsion.transfer.androidasync.future.a D(Runnable runnable) {
        return E(runnable, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0057, code lost:
        return r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.transsion.transfer.androidasync.future.a E(java.lang.Runnable r5, long r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.f67279c     // Catch:{ all -> 0x0009 }
            if (r0 == 0) goto L_0x000b
            com.transsion.transfer.androidasync.future.a r5 = com.transsion.transfer.androidasync.future.n.CANCELLED     // Catch:{ all -> 0x0009 }
            monitor-exit(r4)     // Catch:{ all -> 0x0009 }
            return r5
        L_0x0009:
            r5 = move-exception
            goto L_0x0058
        L_0x000b:
            r0 = 0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x0017
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0009 }
            long r0 = r0 + r6
            goto L_0x003a
        L_0x0017:
            if (r2 != 0) goto L_0x0021
            int r6 = r4.f67280d     // Catch:{ all -> 0x0009 }
            int r7 = r6 + 1
            r4.f67280d = r7     // Catch:{ all -> 0x0009 }
            long r0 = (long) r6     // Catch:{ all -> 0x0009 }
            goto L_0x003a
        L_0x0021:
            java.util.PriorityQueue r6 = r4.f67281e     // Catch:{ all -> 0x0009 }
            int r6 = r6.size()     // Catch:{ all -> 0x0009 }
            if (r6 <= 0) goto L_0x003a
            java.util.PriorityQueue r6 = r4.f67281e     // Catch:{ all -> 0x0009 }
            java.lang.Object r6 = r6.peek()     // Catch:{ all -> 0x0009 }
            com.transsion.transfer.androidasync.AsyncServer$Scheduled r6 = (com.transsion.transfer.androidasync.AsyncServer.Scheduled) r6     // Catch:{ all -> 0x0009 }
            long r6 = r6.time     // Catch:{ all -> 0x0009 }
            r2 = 1
            long r6 = r6 - r2
            long r0 = java.lang.Math.min(r0, r6)     // Catch:{ all -> 0x0009 }
        L_0x003a:
            java.util.PriorityQueue r6 = r4.f67281e     // Catch:{ all -> 0x0009 }
            com.transsion.transfer.androidasync.AsyncServer$Scheduled r7 = new com.transsion.transfer.androidasync.AsyncServer$Scheduled     // Catch:{ all -> 0x0009 }
            r7.<init>(r4, r5, r0)     // Catch:{ all -> 0x0009 }
            r6.add(r7)     // Catch:{ all -> 0x0009 }
            com.transsion.transfer.androidasync.x r5 = r4.f67277a     // Catch:{ all -> 0x0009 }
            if (r5 != 0) goto L_0x004b
            r4.F()     // Catch:{ all -> 0x0009 }
        L_0x004b:
            boolean r5 = r4.t()     // Catch:{ all -> 0x0009 }
            if (r5 != 0) goto L_0x0056
            com.transsion.transfer.androidasync.x r5 = r4.f67277a     // Catch:{ all -> 0x0009 }
            N(r5)     // Catch:{ all -> 0x0009 }
        L_0x0056:
            monitor-exit(r4)     // Catch:{ all -> 0x0009 }
            return r7
        L_0x0058:
            monitor-exit(r4)     // Catch:{ all -> 0x0009 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.AsyncServer.E(java.lang.Runnable, long):com.transsion.transfer.androidasync.future.a");
    }

    public void H(Runnable runnable) {
        if (Thread.currentThread() == this.f67282f) {
            D(runnable);
            z(this, this.f67281e);
            return;
        }
        synchronized (this) {
            try {
                if (!this.f67279c) {
                    Semaphore semaphore = new Semaphore(0);
                    D(new d(runnable, semaphore));
                    try {
                        semaphore.acquire();
                    } catch (InterruptedException e11) {
                        Log.e("NIO", "run", e11);
                    }
                }
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
    }

    public void L() {
        M(false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0041, code lost:
        if (r0 != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0043, code lost:
        if (r9 == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r2.acquire();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void M(boolean r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r8.t()     // Catch:{ all -> 0x000b }
            com.transsion.transfer.androidasync.x r1 = r8.f67277a     // Catch:{ all -> 0x000b }
            if (r1 != 0) goto L_0x000d
            monitor-exit(r8)     // Catch:{ all -> 0x000b }
            return
        L_0x000b:
            r9 = move-exception
            goto L_0x0049
        L_0x000d:
            java.util.concurrent.Semaphore r2 = new java.util.concurrent.Semaphore     // Catch:{ all -> 0x000b }
            r3 = 0
            r2.<init>(r3)     // Catch:{ all -> 0x000b }
            java.util.PriorityQueue r3 = r8.f67281e     // Catch:{ all -> 0x000b }
            com.transsion.transfer.androidasync.AsyncServer$Scheduled r4 = new com.transsion.transfer.androidasync.AsyncServer$Scheduled     // Catch:{ all -> 0x000b }
            com.transsion.transfer.androidasync.AsyncServer$1 r5 = new com.transsion.transfer.androidasync.AsyncServer$1     // Catch:{ all -> 0x000b }
            r5.<init>(r1, r2)     // Catch:{ all -> 0x000b }
            r6 = 0
            r4.<init>(r8, r5, r6)     // Catch:{ all -> 0x000b }
            r3.add(r4)     // Catch:{ all -> 0x000b }
            java.util.concurrent.ExecutorService r3 = f67273h     // Catch:{ all -> 0x000b }
            com.transsion.transfer.androidasync.f r4 = new com.transsion.transfer.androidasync.f     // Catch:{ all -> 0x000b }
            r4.<init>(r1)     // Catch:{ all -> 0x000b }
            r3.execute(r4)     // Catch:{ all -> 0x000b }
            K(r1)     // Catch:{ all -> 0x000b }
            java.util.PriorityQueue r1 = new java.util.PriorityQueue     // Catch:{ all -> 0x000b }
            com.transsion.transfer.androidasync.AsyncServer$Scheduler r3 = com.transsion.transfer.androidasync.AsyncServer.Scheduler.INSTANCE     // Catch:{ all -> 0x000b }
            r4 = 1
            r1.<init>(r4, r3)     // Catch:{ all -> 0x000b }
            r8.f67281e = r1     // Catch:{ all -> 0x000b }
            r1 = 0
            r8.f67277a = r1     // Catch:{ all -> 0x000b }
            r8.f67282f = r1     // Catch:{ all -> 0x000b }
            monitor-exit(r8)     // Catch:{ all -> 0x000b }
            if (r0 != 0) goto L_0x0048
            if (r9 == 0) goto L_0x0048
            r2.acquire()     // Catch:{ Exception -> 0x0048 }
        L_0x0048:
            return
        L_0x0049:
            monitor-exit(r8)     // Catch:{ all -> 0x000b }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.AsyncServer.M(boolean):void");
    }

    public b k(InetSocketAddress inetSocketAddress, bv.b bVar, h hVar) {
        b bVar2 = new b();
        D(new Runnable(bVar2, bVar, hVar, inetSocketAddress) {
            final /* synthetic */ InetSocketAddress val$address;
            final /* synthetic */ bv.b val$callback;
            final /* synthetic */ b val$cancel;
            final /* synthetic */ h val$createCallback;

            {
                this.val$cancel = r2;
                this.val$callback = r3;
                this.val$address = r5;
            }

            public void run() {
                SocketChannel socketChannel;
                if (!this.val$cancel.isCancelled()) {
                    b bVar = this.val$cancel;
                    bVar.f67292g = this.val$callback;
                    SelectionKey selectionKey = null;
                    try {
                        socketChannel = SocketChannel.open();
                        bVar.f67291f = socketChannel;
                        try {
                            socketChannel.configureBlocking(false);
                            selectionKey = socketChannel.register(AsyncServer.this.f67277a.d(), 8);
                            selectionKey.attach(this.val$cancel);
                            socketChannel.connect(this.val$address);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        socketChannel = null;
                        if (selectionKey != null) {
                            selectionKey.cancel();
                        }
                        com.transsion.transfer.androidasync.util.d.a(socketChannel);
                        this.val$cancel.G(new RuntimeException(th));
                    }
                }
            }
        });
        return bVar2;
    }

    public com.transsion.transfer.androidasync.future.a l(InetSocketAddress inetSocketAddress, bv.b bVar) {
        return k(inetSocketAddress, bVar, (h) null);
    }

    public com.transsion.transfer.androidasync.future.a m(String str, int i11, bv.b bVar) {
        return n(InetSocketAddress.createUnresolved(str, i11), bVar);
    }

    public com.transsion.transfer.androidasync.future.a n(InetSocketAddress inetSocketAddress, bv.b bVar) {
        if (!inetSocketAddress.isUnresolved()) {
            return l(inetSocketAddress, bVar);
        }
        w wVar = new w();
        f q11 = q(inetSocketAddress.getHostName());
        wVar.setParent(q11);
        q11.f(new a(bVar, wVar, inetSocketAddress));
        return wVar;
    }

    public Thread o() {
        return this.f67282f;
    }

    public f p(final String str) {
        final w wVar = new w();
        f67275j.execute(new Runnable() {
            public void run() {
                try {
                    final InetAddress[] allByName = InetAddress.getAllByName(str);
                    Arrays.sort(allByName, AsyncServer.f67274i);
                    if (allByName == null || allByName.length == 0) {
                        throw new HostnameResolutionException("no addresses for host");
                    }
                    AsyncServer.this.D(new Runnable() {
                        public void run() {
                            wVar.H((Exception) null, allByName);
                        }
                    });
                } catch (Exception e11) {
                    AsyncServer.this.D(new Runnable() {
                        public void run() {
                            wVar.H(e11, (Object) null);
                        }
                    });
                }
            }
        });
        return wVar;
    }

    public f q(String str) {
        return p(str).h(new g());
    }

    public boolean t() {
        if (this.f67282f == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public i y(InetAddress inetAddress, int i11, bv.f fVar) {
        d dVar = new d();
        final InetAddress inetAddress2 = inetAddress;
        final int i12 = i11;
        final bv.f fVar2 = fVar;
        final d dVar2 = dVar;
        H(new Runnable() {

            /* renamed from: com.transsion.transfer.androidasync.AsyncServer$2$a */
            /* compiled from: source */
            class a implements i {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ ServerSocketChannel f67283a;

                /* renamed from: b  reason: collision with root package name */
                final /* synthetic */ y f67284b;

                /* renamed from: c  reason: collision with root package name */
                final /* synthetic */ SelectionKey f67285c;

                a(ServerSocketChannel serverSocketChannel, y yVar, SelectionKey selectionKey) {
                    this.f67283a = serverSocketChannel;
                    this.f67284b = yVar;
                    this.f67285c = selectionKey;
                }

                public void stop() {
                    com.transsion.transfer.androidasync.util.d.a(this.f67284b);
                    try {
                        this.f67285c.cancel();
                    } catch (Exception unused) {
                    }
                }
            }

            public void run() {
                y yVar;
                ServerSocketChannel serverSocketChannel;
                IOException e11;
                InetSocketAddress inetSocketAddress;
                try {
                    serverSocketChannel = ServerSocketChannel.open();
                    try {
                        yVar = new y(serverSocketChannel);
                        try {
                            if (inetAddress2 == null) {
                                inetSocketAddress = new InetSocketAddress(i12);
                            } else {
                                inetSocketAddress = new InetSocketAddress(inetAddress2, i12);
                            }
                            serverSocketChannel.socket().bind(inetSocketAddress);
                            SelectionKey i11 = yVar.i(AsyncServer.this.f67277a.d());
                            i11.attach(fVar2);
                            bv.f fVar = fVar2;
                            d dVar = dVar2;
                            a aVar = new a(serverSocketChannel, yVar, i11);
                            dVar.f67297a = aVar;
                            fVar.q(aVar);
                        } catch (IOException e12) {
                            e11 = e12;
                            Log.e("NIO", "wtf", e11);
                            com.transsion.transfer.androidasync.util.d.a(yVar, serverSocketChannel);
                            fVar2.g(e11);
                        }
                    } catch (IOException e13) {
                        IOException iOException = e13;
                        yVar = null;
                        e11 = iOException;
                        Log.e("NIO", "wtf", e11);
                        com.transsion.transfer.androidasync.util.d.a(yVar, serverSocketChannel);
                        fVar2.g(e11);
                    }
                } catch (IOException e14) {
                    yVar = null;
                    e11 = e14;
                    serverSocketChannel = null;
                    Log.e("NIO", "wtf", e11);
                    com.transsion.transfer.androidasync.util.d.a(yVar, serverSocketChannel);
                    fVar2.g(e11);
                }
            }
        });
        return (i) dVar.f67297a;
    }

    public AsyncServer(String str) {
        this.f67280d = 0;
        this.f67281e = new PriorityQueue(1, Scheduler.INSTANCE);
        this.f67278b = str == null ? "AsyncServer" : str;
    }

    /* access modifiers changed from: protected */
    public void B(int i11) {
    }

    /* access modifiers changed from: protected */
    public void C(int i11) {
    }
}
