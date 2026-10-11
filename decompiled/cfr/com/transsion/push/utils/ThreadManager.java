/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.os.Handler;
import com.transsion.push.utils.ThreadManager$SerialExecutor;
import com.transsion.push.utils.ThreadManager$b;
import com.transsion.push.utils.ThreadManager$c;
import com.transsion.push.utils.ThreadManager$d;
import com.transsion.push.utils.ThreadManager$e;
import com.transsion.push.utils.ThreadManager$g;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ThreadManager {
    static /* synthetic */ ExecutorService a() {
        return ThreadManager.c();
    }

    private static Handler b() {
        return ThreadManager$b.a();
    }

    private static ExecutorService c() {
        return ThreadManager$c.a();
    }

    private static ScheduledExecutorService d() {
        return ThreadManager$d.a();
    }

    private static ExecutorService e() {
        return ThreadManager$e.a();
    }

    public static final void execute(Runnable runnable2) {
        ThreadManager.c().execute(runnable2);
    }

    public static void executeInBackground(Runnable runnable2) {
        ThreadManager.execute(runnable2);
    }

    public static void executeInDbWriteThread(Runnable runnable2) {
        ThreadManager.executeInSingle(runnable2);
    }

    public static void executeInSingle(Runnable runnable2) {
        ThreadManager.e().execute(runnable2);
    }

    private static Handler f() {
        return ThreadManager$g.a();
    }

    public static Executor newSerialExecutor() {
        ThreadManager$SerialExecutor threadManager$SerialExecutor = new ThreadManager$SerialExecutor(null);
        return threadManager$SerialExecutor;
    }

    public static void postAtTime(Runnable runnable2, long l8) {
        ThreadManager.f().postAtTime(runnable2, l8);
    }

    public static void postDelayed(Runnable runnable2, long l8) {
        ThreadManager.f().postDelayed(runnable2, l8);
    }

    public static void postDelayedAndRemoveBefore(Runnable runnable2, long l8) {
        ThreadManager.f().removeCallbacks(runnable2);
        ThreadManager.f().postDelayed(runnable2, l8);
    }

    public static void runInEventThread(Runnable runnable2) {
        ThreadManager.b().post(runnable2);
    }

    public static final ScheduledFuture schedule(Runnable runnable2, long l8) {
        ScheduledExecutorService scheduledExecutorService = ThreadManager.d();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return scheduledExecutorService.schedule(runnable2, l8, timeUnit);
    }

    public static final ScheduledFuture schedule(Callable callable, long l8) {
        ScheduledExecutorService scheduledExecutorService = ThreadManager.d();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return scheduledExecutorService.schedule(callable, l8, timeUnit);
    }

    public static final ScheduledFuture scheduleAtFixedRate(Runnable runnable2, long l8, long l9) {
        ScheduledExecutorService scheduledExecutorService = ThreadManager.d();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return scheduledExecutorService.scheduleAtFixedRate(runnable2, l8, l9, timeUnit);
    }

    public static ScheduledFuture scheduleWithFixedDelay(Runnable runnable2, long l8, long l9) {
        ScheduledExecutorService scheduledExecutorService = ThreadManager.d();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return scheduledExecutorService.scheduleWithFixedDelay(runnable2, l8, l9, timeUnit);
    }

    public static final Future submit(Runnable runnable2) {
        return ThreadManager.c().submit(runnable2);
    }

    public static final Future submit(Runnable runnable2, Object object) {
        return ThreadManager.c().submit(runnable2, object);
    }

    public static final Future submit(Callable callable) {
        return ThreadManager.c().submit(callable);
    }

    public static Future submitInSingle(Runnable runnable2) {
        return ThreadManager.e().submit(runnable2);
    }

    public static Future submitInSingle(Runnable runnable2, Object object) {
        return ThreadManager.e().submit(runnable2, object);
    }

    public static Future submitInSingle(Callable callable) {
        return ThreadManager.e().submit(callable);
    }
}

