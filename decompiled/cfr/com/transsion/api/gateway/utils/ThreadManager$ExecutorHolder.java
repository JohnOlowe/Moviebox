/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import com.transsion.api.gateway.utils.ThreadManager$GatewayThreadFactory;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ThreadManager$ExecutorHolder {
    private static ExecutorService mExecutor;

    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        SynchronousQueue<Runnable> synchronousQueue = new SynchronousQueue<Runnable>();
        ThreadManager$GatewayThreadFactory threadManager$GatewayThreadFactory = new ThreadManager$GatewayThreadFactory();
        ThreadPoolExecutor.DiscardOldestPolicy discardOldestPolicy = new ThreadPoolExecutor.DiscardOldestPolicy();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 8, 20, timeUnit, synchronousQueue, threadManager$GatewayThreadFactory, discardOldestPolicy);
        mExecutor = threadPoolExecutor;
    }

    private ThreadManager$ExecutorHolder() {
    }

    public static /* synthetic */ ExecutorService access$000() {
        return mExecutor;
    }
}

