package com.transsnet.downloader.core.thread;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: source */
public final class DownloadExecutor {

    /* renamed from: a  reason: collision with root package name */
    public static final b f2176a = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final Lazy f2177b = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new c());

    /* renamed from: c  reason: collision with root package name */
    private static final int f2178c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final int f2179d;

    /* renamed from: e  reason: collision with root package name */
    private static final int f2180e;

    /* renamed from: f  reason: collision with root package name */
    private static final BlockingQueue f2181f = new LinkedBlockingQueue(64);

    /* renamed from: g  reason: collision with root package name */
    private static final ThreadFactory f2182g = new a();

    /* renamed from: h  reason: collision with root package name */
    private static ThreadPoolExecutor f2183h;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/transsnet/downloader/core/thread/DownloadExecutor$BackgroundThread;", "Ljava/lang/Thread;", "runnable", "Ljava/lang/Runnable;", "name", "", "<init>", "(Ljava/lang/Runnable;Ljava/lang/String;)V", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    private static final class BackgroundThread extends Thread {
        public BackgroundThread(Runnable runnable, String str) {
            super(runnable, str);
            setPriority(5);
        }
    }

    /* compiled from: source */
    public static final class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f70716a = new AtomicInteger(1);

        a() {
        }

        public Thread newThread(Runnable runnable) {
            Intrinsics.h(runnable, "runnable");
            int andIncrement = this.f70716a.getAndIncrement();
            return new BackgroundThread(runnable, "or_download_" + andIncrement);
        }
    }

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return DownloadExecutor.f2179d;
        }

        public final DownloadExecutor b() {
            return (DownloadExecutor) DownloadExecutor.f2177b.getValue();
        }

        private b() {
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f2178c = availableProcessors;
        f2179d = RangesKt.f(availableProcessors, 8);
        f2180e = RangesKt.f(availableProcessors, 8);
    }

    private DownloadExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f2179d, f2180e, 20, TimeUnit.SECONDS, f2181f, f2182g, new ThreadPoolExecutor.CallerRunsPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f2183h = threadPoolExecutor;
    }

    /* access modifiers changed from: private */
    public static final DownloadExecutor b() {
        return new DownloadExecutor();
    }

    public final void e(Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor = f2183h;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(runnable);
        }
    }
}
