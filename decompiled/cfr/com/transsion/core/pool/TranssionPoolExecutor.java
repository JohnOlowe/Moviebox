/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.pool;

import com.transsion.core.log.LogUtils;
import com.transsion.core.pool.TranssionPoolExecutor$ComparableFutureTask;
import com.transsion.core.pool.TranssionPoolExecutor$DefaultThreadFactory;
import com.transsion.core.pool.TranssionPoolExecutor$UncaughtThrowableStrategy;
import com.transsion.core.pool.TranssionPoolExecutor$a;
import java.io.File;
import java.io.FilenameFilter;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public final class TranssionPoolExecutor
extends ThreadPoolExecutor {
    private final boolean a;

    public TranssionPoolExecutor(int n8, String string2, TranssionPoolExecutor$UncaughtThrowableStrategy transsionPoolExecutor$UncaughtThrowableStrategy, boolean bl, boolean bl2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        SynchronousQueue<Runnable> synchronousQueue = new SynchronousQueue<Runnable>();
        TranssionPoolExecutor$DefaultThreadFactory transsionPoolExecutor$DefaultThreadFactory = new TranssionPoolExecutor$DefaultThreadFactory(string2, transsionPoolExecutor$UncaughtThrowableStrategy, bl);
        int n9 = -1 >>> 1;
        long l8 = 60;
        super(0, n9, l8, timeUnit, synchronousQueue, transsionPoolExecutor$DefaultThreadFactory);
        this.a = bl2;
        StringBuilder stringBuilder = new StringBuilder();
        string2 = "size is :";
        stringBuilder.append(string2);
        int n10 = this.getPoolSize();
        try {
            stringBuilder.append(n10);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static int a() {
        int n8;
        int n9 = 1;
        int n10 = 0;
        Object[] objectArray = "/sys/devices/system/cpu/";
        File[] fileArray = new File((String)objectArray);
        objectArray = "cpu[0-9]+";
        objectArray = Pattern.compile((String)objectArray);
        Object object = new TranssionPoolExecutor$a((Pattern)objectArray);
        try {
            fileArray = fileArray.listFiles((FilenameFilter)object);
        }
        catch (Throwable throwable) {
            int n11 = 2;
            objectArray = new Object[n11];
            objectArray[0] = object = "Failed to calculate accurate cpu count";
            objectArray[n9] = throwable;
            LogUtils.d("ZeroPoolExecutor", objectArray);
            n8 = 0;
            fileArray = null;
        }
        if (fileArray != null) {
            n10 = fileArray.length;
        }
        n8 = Runtime.getRuntime().availableProcessors();
        n9 = Math.max(Math.max(n9, n8), n10);
        return Math.min(4, n9);
    }

    /*
     * WARNING - void declaration
     */
    private Future b(Future future) {
        block4: {
            boolean bl = this.a;
            if (bl) {
                void var1_4;
                try {
                    future.get();
                    break block4;
                }
                catch (ExecutionException executionException) {
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
                RuntimeException runtimeException = new RuntimeException((Throwable)var1_4);
                throw runtimeException;
            }
        }
        return future;
    }

    public static TranssionPoolExecutor c() {
        int n8 = TranssionPoolExecutor.a();
        TranssionPoolExecutor$UncaughtThrowableStrategy transsionPoolExecutor$UncaughtThrowableStrategy = TranssionPoolExecutor$UncaughtThrowableStrategy.DEFAULT;
        return TranssionPoolExecutor.d(n8, "source", transsionPoolExecutor$UncaughtThrowableStrategy);
    }

    public static TranssionPoolExecutor d(int n8, String string2, TranssionPoolExecutor$UncaughtThrowableStrategy transsionPoolExecutor$UncaughtThrowableStrategy) {
        TranssionPoolExecutor transsionPoolExecutor = new TranssionPoolExecutor(n8, string2, transsionPoolExecutor$UncaughtThrowableStrategy, false, false);
        return transsionPoolExecutor;
    }

    public void execute(Runnable runnable2) {
        boolean bl = this.a;
        if (bl) {
            runnable2.run();
        } else {
            super.execute(runnable2);
        }
    }

    protected RunnableFuture newTaskFor(Runnable runnable2, Object object) {
        TranssionPoolExecutor$ComparableFutureTask transsionPoolExecutor$ComparableFutureTask = new TranssionPoolExecutor$ComparableFutureTask(this, runnable2, object);
        return transsionPoolExecutor$ComparableFutureTask;
    }

    protected RunnableFuture newTaskFor(Callable callable) {
        TranssionPoolExecutor$ComparableFutureTask transsionPoolExecutor$ComparableFutureTask = new TranssionPoolExecutor$ComparableFutureTask(this, callable);
        return transsionPoolExecutor$ComparableFutureTask;
    }

    public Future submit(Runnable object) {
        object = super.submit((Runnable)object);
        return this.b((Future)object);
    }

    public Future submit(Runnable object, Object object2) {
        object = super.submit((Runnable)object, object2);
        return this.b((Future)object);
    }

    public Future submit(Callable object) {
        object = super.submit(object);
        return this.b((Future)object);
    }
}

