/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import android.os.SystemClock;
import android.util.Log;
import bv.b;
import bv.h;
import com.transsion.transfer.androidasync.AsyncNetworkSocket;
import com.transsion.transfer.androidasync.AsyncServer$1;
import com.transsion.transfer.androidasync.AsyncServer$2;
import com.transsion.transfer.androidasync.AsyncServer$3;
import com.transsion.transfer.androidasync.AsyncServer$6;
import com.transsion.transfer.androidasync.AsyncServer$8;
import com.transsion.transfer.androidasync.AsyncServer$AsyncSelectorException;
import com.transsion.transfer.androidasync.AsyncServer$Scheduled;
import com.transsion.transfer.androidasync.AsyncServer$Scheduler;
import com.transsion.transfer.androidasync.AsyncServer$a;
import com.transsion.transfer.androidasync.AsyncServer$b;
import com.transsion.transfer.androidasync.AsyncServer$c;
import com.transsion.transfer.androidasync.AsyncServer$d;
import com.transsion.transfer.androidasync.e;
import com.transsion.transfer.androidasync.future.a;
import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.n;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.g;
import com.transsion.transfer.androidasync.i;
import com.transsion.transfer.androidasync.o;
import com.transsion.transfer.androidasync.util.d;
import com.transsion.transfer.androidasync.x;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.SelectorProvider;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class AsyncServer {
    static AsyncServer g;
    private static ExecutorService h;
    private static final Comparator i;
    private static ExecutorService j;
    private static final ThreadLocal k;
    private x a;
    String b;
    boolean c;
    int d = 0;
    PriorityQueue e;
    Thread f;

    static {
        ThreadLocal threadLocal = new ThreadLocal();
        g = threadLocal;
        h = AsyncServer.A("AsyncServer-worker-");
        threadLocal = new ThreadLocal();
        i = threadLocal;
        j = AsyncServer.A("AsyncServer-resolver-");
        k = threadLocal = new ThreadLocal();
    }

    public AsyncServer() {
        this(null);
    }

    public AsyncServer(String string2) {
        PriorityQueue priorityQueue;
        int n8 = 1;
        AsyncServer$Scheduler asyncServer$Scheduler = AsyncServer$Scheduler.INSTANCE;
        this.e = priorityQueue = new PriorityQueue(n8, asyncServer$Scheduler);
        if (string2 == null) {
            string2 = "AsyncServer";
        }
        this.b = string2;
    }

    private static ExecutorService A(String object) {
        AsyncServer$c asyncServer$c = new AsyncServer$c((String)object);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LinkedBlockingQueue<Runnable> linkedBlockingQueue = new LinkedBlockingQueue<Runnable>();
        object = new ThreadPoolExecutor(0, 4, (long)10, timeUnit, linkedBlockingQueue, asyncServer$c);
        return object;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void F() {
        PriorityQueue priorityQueue;
        Closeable closeable;
        synchronized (this) {
            closeable = this.a;
            if (closeable == null) {
                try {
                    Object object = SelectorProvider.provider();
                    object = ((SelectorProvider)object).openSelector();
                    closeable = new x((Selector)object);
                    this.a = closeable;
                    object = this.e;
                    String string2 = this.b;
                    AsyncServer$8 asyncServer$8 = new AsyncServer$8(this, string2, (x)closeable, (PriorityQueue)object);
                    this.f = asyncServer$8;
                    asyncServer$8.start();
                }
                catch (IOException iOException) {
                    String string3 = "unable to create selector?";
                    RuntimeException runtimeException = new RuntimeException(string3, iOException);
                    throw runtimeException;
                }
                return;
            }
            priorityQueue = this.e;
        }
        try {
            AsyncServer.I(this, (x)closeable, priorityQueue);
            return;
        }
        catch (AsyncServer$AsyncSelectorException asyncServer$AsyncSelectorException) {
            try {
                closeable = ((x)closeable).d();
                ((Selector)closeable).close();
                return;
            }
            catch (Exception exception) {
                return;
            }
        }
        {
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void G(AsyncServer asyncServer, x priorityQueue, PriorityQueue object) {
        Throwable throwable2;
        int n8 = 1;
        while (true) {
            Object object2;
            int n9;
            try {
                AsyncServer.I(asyncServer, (x)((Object)priorityQueue), (PriorityQueue)object);
            }
            catch (AsyncServer$AsyncSelectorException asyncServer$AsyncSelectorException) {
                n9 = asyncServer$AsyncSelectorException.getCause() instanceof ClosedSelectorException;
                object2 = new Closeable[n8];
                object2[0] = priorityQueue;
                com.transsion.transfer.androidasync.util.d.a((Closeable[])object2);
            }
            synchronized (asyncServer) {
                try {
                    n9 = ((x)((Object)priorityQueue)).isOpen();
                    if (n9 == 0 || (n9 = (object2 = ((x)((Object)priorityQueue)).h()).size()) <= 0 && (n9 = ((PriorityQueue)object).size()) <= 0) break;
                }
                catch (Throwable throwable2) {
                    break block8;
                }
            }
        }
        {
            block8: {
                AsyncServer.J((x)((Object)priorityQueue));
                object = asyncServer.a;
                if (object == priorityQueue) {
                    object = AsyncServer$Scheduler.INSTANCE;
                    asyncServer.e = priorityQueue = new PriorityQueue(n8, object);
                    priorityQueue = null;
                    asyncServer.a = null;
                    asyncServer.f = null;
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * Exception decompiling
     */
    private static void I(AsyncServer var0, x var1_2, PriorityQueue var2_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 5[TRYBLOCK] [5 : 75->77)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static void J(x x8) {
        AsyncServer.K(x8);
        Closeable[] closeableArray = new Closeable[]{x8};
        com.transsion.transfer.androidasync.util.d.a(closeableArray);
    }

    private static void K(x iterator) {
        iterator = ((x)((Object)iterator)).h();
        iterator = iterator.iterator();
        while (true) {
            block12: {
                try {
                    boolean bl = iterator.hasNext();
                    if (!bl) break block12;
                }
                catch (Exception exception) {}
                Object object = iterator.next();
                object = (SelectionKey)object;
                SelectableChannel selectableChannel = ((SelectionKey)object).channel();
                int n8 = 1;
                Closeable[] closeableArray = new Closeable[n8];
                closeableArray[0] = selectableChannel;
                com.transsion.transfer.androidasync.util.d.a(closeableArray);
                try {
                    ((SelectionKey)object).cancel();
                    continue;
                }
                catch (Exception exception) {
                    continue;
                }
            }
            return;
        }
    }

    private static void N(x x8) {
        ExecutorService executorService = h;
        e e9 = new e(x8);
        executorService.execute(e9);
    }

    public static /* synthetic */ void a(Runnable runnable2, Semaphore semaphore) {
        AsyncServer.v(runnable2, semaphore);
    }

    public static /* synthetic */ void b(x x8) {
        AsyncServer.x(x8);
    }

    public static /* synthetic */ InetAddress c(InetAddress[] inetAddressArray) {
        return AsyncServer.u(inetAddressArray);
    }

    public static /* synthetic */ void d(x x8) {
        AsyncServer.w(x8);
    }

    static /* bridge */ /* synthetic */ x e(AsyncServer asyncServer) {
        return asyncServer.a;
    }

    static /* bridge */ /* synthetic */ void f(AsyncServer asyncServer, AsyncNetworkSocket asyncNetworkSocket) {
        asyncServer.s(asyncNetworkSocket);
    }

    static /* bridge */ /* synthetic */ Comparator g() {
        return i;
    }

    static /* bridge */ /* synthetic */ ThreadLocal h() {
        return k;
    }

    static /* bridge */ /* synthetic */ void i(AsyncServer asyncServer, x x8, PriorityQueue priorityQueue) {
        AsyncServer.G(asyncServer, x8, priorityQueue);
    }

    static /* bridge */ /* synthetic */ void j(x x8) {
        AsyncServer.J(x8);
    }

    public static AsyncServer r() {
        return g;
    }

    private void s(AsyncNetworkSocket asyncNetworkSocket) {
        Object object = asyncNetworkSocket.j();
        Selector selector = this.a.d();
        object = ((o)object).i(selector);
        ((SelectionKey)object).attach(asyncNetworkSocket);
        asyncNetworkSocket.y(this, (SelectionKey)object);
    }

    private static /* synthetic */ InetAddress u(InetAddress[] inetAddressArray) {
        return inetAddressArray[0];
    }

    private static /* synthetic */ void v(Runnable runnable2, Semaphore semaphore) {
        runnable2.run();
        semaphore.release();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static /* synthetic */ void w(x x8) {
        try {
            x8.p();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static /* synthetic */ void x(x x8) {
        try {
            x8.p();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private static long z(AsyncServer asyncServer, PriorityQueue priorityQueue) {
        long l8 = Long.MAX_VALUE;
        while (true) {
            AsyncServer$Scheduled asyncServer$Scheduled;
            block9: {
                // MONITORENTER : asyncServer
                long l9 = SystemClock.elapsedRealtime();
                int n8 = priorityQueue.size();
                asyncServer$Scheduled = null;
                if (n8 <= 0) break block9;
                Object object = priorityQueue.remove();
                object = (AsyncServer$Scheduled)object;
                long l10 = ((AsyncServer$Scheduled)object).time;
                long l11 = l10 - l9;
                long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l12 <= 0) {
                    asyncServer$Scheduled = object;
                } else {
                    priorityQueue.add(object);
                    l8 = l10 -= l9;
                    // MONITOREXIT : asyncServer
                }
            }
            if (asyncServer$Scheduled == null) {
                asyncServer.d = 0;
                return l8;
            }
            asyncServer$Scheduled.run();
        }
    }

    protected void B(int n8) {
    }

    protected void C(int n8) {
    }

    public a D(Runnable runnable2) {
        return this.E(runnable2, 0L);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public a E(Runnable object, long l8) {
        synchronized (this) {
            Throwable throwable2;
            block11: {
                boolean bl;
                Object object2;
                try {
                    boolean bl2 = this.c;
                    if (bl2) {
                        return n.CANCELLED;
                    }
                }
                catch (Throwable throwable2) {
                    break block11;
                }
                long l9 = 0L;
                long l10 = l8 - l9;
                long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                if (l11 > 0) {
                    l9 = SystemClock.elapsedRealtime() + l8;
                } else if (l11 == false) {
                    int n8;
                    int n9 = this.d;
                    this.d = n8 = n9 + 1;
                    l9 = n9;
                } else {
                    object2 = this.e;
                    int n10 = ((PriorityQueue)object2).size();
                    if (n10 > 0) {
                        object2 = this.e;
                        object2 = ((PriorityQueue)object2).peek();
                        object2 = (AsyncServer$Scheduled)object2;
                        l8 = ((AsyncServer$Scheduled)object2).time;
                        long l12 = 1L;
                        l9 = Math.min(l9, l8 -= l12);
                    }
                }
                object2 = this.e;
                AsyncServer$Scheduled asyncServer$Scheduled = new AsyncServer$Scheduled(this, (Runnable)object, l9);
                ((PriorityQueue)object2).add(asyncServer$Scheduled);
                object = this.a;
                if (object == null) {
                    this.F();
                }
                if (bl = this.t()) return asyncServer$Scheduled;
                object = this.a;
                AsyncServer.N((x)object);
                return asyncServer$Scheduled;
            }
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void H(Runnable object) {
        Object object2;
        Object object3 = Thread.currentThread();
        if (object3 == (object2 = this.f)) {
            this.D((Runnable)object);
            object = this.e;
            AsyncServer.z(this, (PriorityQueue)object);
            return;
        }
        // MONITORENTER : this
        boolean bl = this.c;
        if (bl) {
            // MONITOREXIT : this
            return;
        }
        object2 = null;
        object3 = new Semaphore(0);
        object2 = new com.transsion.transfer.androidasync.d((Runnable)object, (Semaphore)object3);
        this.D((Runnable)object2);
        // MONITOREXIT : this
        try {
            ((Semaphore)object3).acquire();
            return;
        }
        catch (InterruptedException interruptedException) {
            object3 = "NIO";
            object2 = "run";
            Log.e((String)object3, (String)object2, interruptedException);
        }
    }

    public void L() {
        this.M(false);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void M(boolean bl) {
        Semaphore semaphore;
        synchronized (this) {
            boolean bl2 = this.t();
            PriorityQueue priorityQueue = this.a;
            if (priorityQueue == null) {
                return;
            }
            Object object = null;
            semaphore = new Semaphore(0);
            object = this.e;
            AsyncServer$1 asyncServer$1 = new AsyncServer$1(this, (x)((Object)priorityQueue), semaphore);
            long l8 = 0L;
            Runnable runnable2 = new AsyncServer$Scheduled(this, asyncServer$1, l8);
            ((PriorityQueue)object).add(runnable2);
            object = h;
            runnable2 = new com.transsion.transfer.androidasync.f((x)((Object)priorityQueue));
            object.execute(runnable2);
            AsyncServer.K((x)((Object)priorityQueue));
            object = AsyncServer$Scheduler.INSTANCE;
            int n8 = 1;
            this.e = priorityQueue = new PriorityQueue(n8, object);
            priorityQueue = null;
            this.a = null;
            this.f = null;
            // MONITOREXIT @DISABLED, blocks:[0, 3] lbl26 : MonitorExitStatement: MONITOREXIT : this
            if (bl2) return;
            if (!bl) return;
        }
        try {
            semaphore.acquire();
            return;
        }
        catch (Exception exception) {
            return;
        }
        {
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public AsyncServer$b k(InetSocketAddress inetSocketAddress, b b9, h h9) {
        AsyncServer$b asyncServer$b = new AsyncServer$b(this, null);
        AsyncServer$3 asyncServer$3 = new AsyncServer$3(this, asyncServer$b, b9, h9, inetSocketAddress);
        this.D(asyncServer$3);
        return asyncServer$b;
    }

    public a l(InetSocketAddress inetSocketAddress, b b9) {
        return this.k(inetSocketAddress, b9, null);
    }

    public a m(String object, int n8, b b9) {
        object = InetSocketAddress.createUnresolved((String)object, n8);
        return this.n((InetSocketAddress)object, b9);
    }

    public a n(InetSocketAddress inetSocketAddress, b b9) {
        boolean bl = inetSocketAddress.isUnresolved();
        if (!bl) {
            return this.l(inetSocketAddress, b9);
        }
        w w8 = new w();
        Object object = inetSocketAddress.getHostName();
        object = this.q((String)object);
        w8.setParent((a)object);
        AsyncServer$a asyncServer$a = new AsyncServer$a(this, b9, w8, inetSocketAddress);
        object.f(asyncServer$a);
        return w8;
    }

    public Thread o() {
        return this.f;
    }

    public f p(String string2) {
        w w8 = new w();
        ExecutorService executorService = j;
        AsyncServer$6 asyncServer$6 = new AsyncServer$6(this, string2, w8);
        executorService.execute(asyncServer$6);
        return w8;
    }

    public f q(String object) {
        object = this.p((String)object);
        g g9 = new g();
        return object.h(g9);
    }

    public boolean t() {
        boolean bl;
        Thread thread = this.f;
        Thread thread2 = Thread.currentThread();
        if (thread == thread2) {
            bl = true;
        } else {
            bl = false;
            thread = null;
        }
        return bl;
    }

    public i y(InetAddress inetAddress, int n8, bv.f f9) {
        AsyncServer$d asyncServer$d = new AsyncServer$d(null);
        AsyncServer$2 asyncServer$2 = new AsyncServer$2(this, inetAddress, n8, f9, asyncServer$d);
        this.H(asyncServer$2);
        return (i)asyncServer$d.a;
    }
}

