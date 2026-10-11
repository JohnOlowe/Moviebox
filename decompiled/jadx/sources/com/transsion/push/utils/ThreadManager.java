package com.transsion.push.utils;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: source */
public class ThreadManager {

    /* compiled from: source */
    private static class SerialExecutor implements Executor {

        /* renamed from: a  reason: collision with root package name */
        final Queue f59776a;

        /* renamed from: b  reason: collision with root package name */
        Runnable f59777b;

        private SerialExecutor() {
            this.f59776a = new LinkedList();
        }

        /* access modifiers changed from: protected */
        public synchronized void a() {
            Runnable runnable = (Runnable) this.f59776a.poll();
            this.f59777b = runnable;
            if (runnable != null) {
                ThreadManager.c().execute(this.f59777b);
            }
        }

        public synchronized void execute(final Runnable runnable) {
            this.f59776a.offer(new Runnable() {
                public void run() {
                    try {
                        runnable.run();
                    } finally {
                        SerialExecutor.this.a();
                    }
                }
            });
            if (this.f59777b == null) {
                a();
            }
        }
    }

    /* compiled from: source */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private static HandlerThread f59778a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public static Handler f59779b = new Handler(f59778a.getLooper());

        static {
            HandlerThread handlerThread = new HandlerThread("event-thread");
            f59778a = handlerThread;
            handlerThread.start();
        }
    }

    /* compiled from: source */
    private static class c {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static ExecutorService f59780a = new ThreadPoolExecutor(2, 20, 1, TimeUnit.SECONDS, new SynchronousQueue(), new f(), new ThreadPoolExecutor.DiscardPolicy());
    }

    /* compiled from: source */
    private static class d {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static ScheduledExecutorService f59781a = Executors.newSingleThreadScheduledExecutor();
    }

    /* compiled from: source */
    private static class e {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static ExecutorService f59782a = Executors.newSingleThreadExecutor();
    }

    /* compiled from: source */
    private static class f implements ThreadFactory {

        /* renamed from: d  reason: collision with root package name */
        private static final AtomicInteger f59783d = new AtomicInteger(1);

        /* renamed from: a  reason: collision with root package name */
        private final ThreadGroup f59784a;

        /* renamed from: b  reason: collision with root package name */
        private final AtomicInteger f59785b = new AtomicInteger(1);

        /* renamed from: c  reason: collision with root package name */
        private final String f59786c;

        f() {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.f59784a = threadGroup;
            this.f59786c = "tpush-pool-" + f59783d.getAndIncrement();
        }

        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.f59784a;
            Thread thread = new Thread(threadGroup, runnable, this.f59786c + this.f59785b.getAndIncrement(), 0);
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
    private static class g {

        /* renamed from: a  reason: collision with root package name */
        private static HandlerThread f59787a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public static Handler f59788b = new Handler(f59787a.getLooper());

        static {
            HandlerThread handlerThread = new HandlerThread("globle_timer");
            f59787a = handlerThread;
            handlerThread.start();
        }
    }

    private static Handler b() {
        return b.f59779b;
    }

    /* access modifiers changed from: private */
    public static ExecutorService c() {
        return c.f59780a;
    }

    private static ScheduledExecutorService d() {
        return d.f59781a;
    }

    private static ExecutorService e() {
        return e.f59782a;
    }

    public static final void execute(Runnable runnable) {
        c().execute(runnable);
    }

    public static void executeInBackground(Runnable runnable) {
        execute(runnable);
    }

    public static void executeInDbWriteThread(Runnable runnable) {
        executeInSingle(runnable);
    }

    public static void executeInSingle(Runnable runnable) {
        e().execute(runnable);
    }

    private static Handler f() {
        return g.f59788b;
    }

    public static Executor newSerialExecutor() {
        return new SerialExecutor();
    }

    public static void postAtTime(Runnable runnable, long j11) {
        f().postAtTime(runnable, j11);
    }

    public static void postDelayed(Runnable runnable, long j11) {
        f().postDelayed(runnable, j11);
    }

    public static void postDelayedAndRemoveBefore(Runnable runnable, long j11) {
        f().removeCallbacks(runnable);
        f().postDelayed(runnable, j11);
    }

    public static void runInEventThread(Runnable runnable) {
        b().post(runnable);
    }

    public static final ScheduledFuture<?> schedule(Runnable runnable, long j11) {
        return d().schedule(runnable, j11, TimeUnit.MILLISECONDS);
    }

    public static final ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j11, long j12) {
        return d().scheduleAtFixedRate(runnable, j11, j12, TimeUnit.MILLISECONDS);
    }

    public static ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j11, long j12) {
        return d().scheduleWithFixedDelay(runnable, j11, j12, TimeUnit.MILLISECONDS);
    }

    public static final <T> Future<T> submit(Runnable runnable, T t11) {
        return c().submit(runnable, t11);
    }

    public static <T> Future<T> submitInSingle(Runnable runnable, T t11) {
        return e().submit(runnable, t11);
    }

    public static final <T> ScheduledFuture<T> schedule(Callable<T> callable, long j11) {
        return d().schedule(callable, j11, TimeUnit.MILLISECONDS);
    }

    public static final Future<?> submit(Runnable runnable) {
        return c().submit(runnable);
    }

    public static Future<?> submitInSingle(Runnable runnable) {
        return e().submit(runnable);
    }

    public static final <T> Future<T> submit(Callable<T> callable) {
        return c().submit(callable);
    }

    public static <T> Future<T> submitInSingle(Callable<T> callable) {
        return e().submit(callable);
    }
}
