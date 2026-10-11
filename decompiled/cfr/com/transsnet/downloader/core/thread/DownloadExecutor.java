/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.thread;

import com.transsnet.downloader.core.thread.DownloadExecutor$a;
import com.transsnet.downloader.core.thread.DownloadExecutor$b;
import com.transsnet.downloader.core.thread.c;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ranges.RangesKt;

public final class DownloadExecutor {
    public static final DownloadExecutor$b a;
    private static final Lazy b;
    private static final int c;
    private static final int d;
    private static final int e;
    private static final BlockingQueue f;
    private static final ThreadFactory g;
    private static ThreadPoolExecutor h;

    static {
        int n8;
        Object object;
        a = object = new DownloadExecutor$b(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        c c9 = new c();
        b = LazyKt.a((LazyThreadSafetyMode)((Object)object), c9);
        c = n8 = Runtime.getRuntime().availableProcessors();
        int n9 = 8;
        d = RangesKt.f(n8, n9);
        e = RangesKt.f(n8, n9);
        object = new LinkedBlockingQueue(64);
        f = object;
        object = new DownloadExecutor$a();
        g = object;
    }

    private DownloadExecutor() {
        int n8 = d;
        int n9 = e;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        BlockingQueue blockingQueue = f;
        ThreadFactory threadFactory = g;
        ThreadPoolExecutor.CallerRunsPolicy callerRunsPolicy = new ThreadPoolExecutor.CallerRunsPolicy();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(n8, n9, 20, timeUnit, blockingQueue, threadFactory, callerRunsPolicy);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        h = threadPoolExecutor;
    }

    public static /* synthetic */ DownloadExecutor a() {
        return DownloadExecutor.b();
    }

    private static final DownloadExecutor b() {
        DownloadExecutor downloadExecutor = new DownloadExecutor();
        return downloadExecutor;
    }

    public static final /* synthetic */ int c() {
        return d;
    }

    public static final /* synthetic */ Lazy d() {
        return b;
    }

    public final void e(Runnable runnable2) {
        ThreadPoolExecutor threadPoolExecutor = h;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(runnable2);
        }
    }
}

