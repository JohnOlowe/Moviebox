package com.transsion.core.pool;

import android.os.Process;
import android.os.StrictMode;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.core.log.LogUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: source */
public final class TranssionPoolExecutor extends ThreadPoolExecutor {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f53219a;

    /* compiled from: source */
    protected class ComparableFutureTask<V> extends FutureTask<V> implements Comparable<ComparableFutureTask<V>> {
        private Object object;

        public ComparableFutureTask(Callable<V> callable) {
            super(callable);
            this.object = callable;
        }

        public int compareTo(ComparableFutureTask<V> comparableFutureTask) {
            if (this == comparableFutureTask) {
                return 0;
            }
            if (comparableFutureTask == null) {
                return -1;
            }
            Object obj = this.object;
            if (!(obj == null || comparableFutureTask.object == null || !obj.getClass().equals(comparableFutureTask.object.getClass()))) {
                Object obj2 = this.object;
                if (obj2 instanceof Comparable) {
                    return ((Comparable) obj2).compareTo(comparableFutureTask.object);
                }
            }
            return 0;
        }

        public ComparableFutureTask(Runnable runnable, V v11) {
            super(runnable, v11);
            this.object = runnable;
        }
    }

    /* compiled from: source */
    private static final class DefaultThreadFactory implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final String f53220a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final UncaughtThrowableStrategy f53221b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public final boolean f53222c;

        /* renamed from: d  reason: collision with root package name */
        private int f53223d;

        DefaultThreadFactory(String str, UncaughtThrowableStrategy uncaughtThrowableStrategy, boolean z10) {
            this.f53220a = str;
            this.f53221b = uncaughtThrowableStrategy;
            this.f53222c = z10;
        }

        public synchronized Thread newThread(Runnable runnable) {
            AnonymousClass1 r02;
            r02 = new Thread(runnable, "zero-" + this.f53220a + "-thread-" + this.f53223d) {
                public void run() {
                    Process.setThreadPriority(10);
                    if (DefaultThreadFactory.this.f53222c) {
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                    }
                    try {
                        super.run();
                    } catch (Throwable th2) {
                        DefaultThreadFactory.this.f53221b.handle(th2);
                    }
                }
            };
            this.f53223d = this.f53223d + 1;
            return r02;
        }
    }

    /* compiled from: source */
    static class a implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Pattern f53224a;

        a(Pattern pattern) {
            this.f53224a = pattern;
        }

        public boolean accept(File file, String str) {
            return this.f53224a.matcher(str).matches();
        }
    }

    public TranssionPoolExecutor(int i11, String str, UncaughtThrowableStrategy uncaughtThrowableStrategy, boolean z10, boolean z11) {
        super(0, Integer.MAX_VALUE, 60, TimeUnit.MILLISECONDS, new SynchronousQueue(), new DefaultThreadFactory(str, uncaughtThrowableStrategy, z10));
        this.f53219a = z11;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("size is :");
            sb2.append(getPoolSize());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static int a() {
        File[] fileArr;
        int i11 = 0;
        try {
            fileArr = new File("/sys/devices/system/cpu/").listFiles(new a(Pattern.compile("cpu[0-9]+")));
        } catch (Throwable th2) {
            LogUtils.d("ZeroPoolExecutor", "Failed to calculate accurate cpu count", th2);
            fileArr = null;
        }
        if (fileArr != null) {
            i11 = fileArr.length;
        }
        return Math.min(4, Math.max(Math.max(1, Runtime.getRuntime().availableProcessors()), i11));
    }

    private Future b(Future future) {
        if (this.f53219a) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException e11) {
                throw new RuntimeException(e11);
            }
        }
        return future;
    }

    public static TranssionPoolExecutor c() {
        return d(a(), EventConstants.KEY_SOURCE, UncaughtThrowableStrategy.DEFAULT);
    }

    public static TranssionPoolExecutor d(int i11, String str, UncaughtThrowableStrategy uncaughtThrowableStrategy) {
        return new TranssionPoolExecutor(i11, str, uncaughtThrowableStrategy, false, false);
    }

    public void execute(Runnable runnable) {
        if (this.f53219a) {
            runnable.run();
        } else {
            super.execute(runnable);
        }
    }

    /* access modifiers changed from: protected */
    public RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new ComparableFutureTask(runnable, obj);
    }

    public Future submit(Runnable runnable) {
        return b(super.submit(runnable));
    }

    /* access modifiers changed from: protected */
    public RunnableFuture newTaskFor(Callable callable) {
        return new ComparableFutureTask(callable);
    }

    public Future submit(Runnable runnable, Object obj) {
        return b(super.submit(runnable, obj));
    }

    public Future submit(Callable callable) {
        return b(super.submit(callable));
    }

    /* compiled from: source */
    public enum UncaughtThrowableStrategy {
        IGNORE,
        LOG {
            /* access modifiers changed from: protected */
            public void handle(Throwable th2) {
                LogUtils.d("ZeroPoolExecutor", "Request threw uncaught throwable", th2);
            }
        },
        THROW {
            /* access modifiers changed from: protected */
            public void handle(Throwable th2) {
                super.handle(th2);
                if (th2 != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th2);
                }
            }
        };
        
        public static final UncaughtThrowableStrategy DEFAULT = null;

        static {
            AnonymousClass1 r12;
            DEFAULT = r12;
        }

        /* access modifiers changed from: protected */
        public void handle(Throwable th2) {
        }
    }
}
