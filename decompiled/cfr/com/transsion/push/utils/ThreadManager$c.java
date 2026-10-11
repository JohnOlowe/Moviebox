/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.transsion.push.utils.ThreadManager$f;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

abstract class ThreadManager$c {
    private static ExecutorService a;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue<Runnable> synchronousQueue = new SynchronousQueue<Runnable>();
        ThreadManager$f threadManager$f = new ThreadManager$f();
        ThreadPoolExecutor.DiscardPolicy discardPolicy = new ThreadPoolExecutor.DiscardPolicy();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 20, 1L, timeUnit, synchronousQueue, threadManager$f, discardPolicy);
        a = threadPoolExecutor;
    }

    static /* synthetic */ ExecutorService a() {
        return a;
    }
}

