/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.os.Handler;
import android.os.Looper;
import com.transsion.api.gateway.utils.ThreadManager$EventHandlerThreadHolder;
import com.transsion.api.gateway.utils.ThreadManager$ExecutorHolder;
import com.transsion.api.gateway.utils.ThreadManager$ScheduledExecutorHolder;
import com.transsion.api.gateway.utils.ThreadManager$SerialExecutor;
import com.transsion.api.gateway.utils.ThreadManager$SingleExecutorHolder;
import com.transsion.api.gateway.utils.ThreadManager$TimerHandlerThreadHolder;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ThreadManager {
    public static final String TAG = "ThreadManager";

    private ThreadManager() {
    }

    public static /* synthetic */ ExecutorService access$400() {
        return ThreadManager.getExecutor();
    }

    public static final void execute(Runnable runnable2) {
        ThreadManager.getExecutor().execute(runnable2);
    }

    public static void executeInBackground(Runnable runnable2) {
        Thread thread;
        Thread thread2 = Thread.currentThread();
        if (thread2 == (thread = Looper.getMainLooper().getThread())) {
            ThreadManager.execute(runnable2);
        } else {
            runnable2.run();
        }
    }

    public static void executeInDbWriteThread(Runnable runnable2) {
        ThreadManager.executeInSingle(runnable2);
    }

    public static void executeInSingle(Runnable runnable2) {
        ThreadManager.getSingleExecutor().execute(runnable2);
    }

    private static Handler getEventThreadHandler() {
        return ThreadManager$EventHandlerThreadHolder.access$600();
    }

    private static ExecutorService getExecutor() {
        return ThreadManager$ExecutorHolder.access$000();
    }

    private static ScheduledExecutorService getScheduledExecutor() {
        return ThreadManager$ScheduledExecutorHolder.access$200();
    }

    private static ExecutorService getSingleExecutor() {
        return ThreadManager$SingleExecutorHolder.access$100();
    }

    private static Handler getTimerThreadHandler() {
        return ThreadManager$TimerHandlerThreadHolder.access$500();
    }

    public static Executor newSerialExecutor() {
        ThreadManager$SerialExecutor threadManager$SerialExecutor = new ThreadManager$SerialExecutor(null);
        return threadManager$SerialExecutor;
    }

    public static void postAtTime(Runnable runnable2, long l8) {
        ThreadManager.getTimerThreadHandler().postAtTime(runnable2, l8);
    }

    public static void postDelayed(Runnable runnable2, long l8) {
        ThreadManager.getTimerThreadHandler().postDelayed(runnable2, l8);
    }

    public static void postDelayedAndRemoveBefore(Runnable runnable2, long l8) {
        ThreadManager.getTimerThreadHandler().removeCallbacks(runnable2);
        ThreadManager.getTimerThreadHandler().postDelayed(runnable2, l8);
    }

    public static void runInEventThread(Runnable runnable2) {
        ThreadManager.getEventThreadHandler().post(runnable2);
    }

    public static final ScheduledFuture schedule(Runnable runnable2, long l8) {
        ScheduledExecutorService scheduledExecutorService = ThreadManager.getScheduledExecutor();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return scheduledExecutorService.schedule(runnable2, l8, timeUnit);
    }

    public static final ScheduledFuture schedule(Callable callable, long l8) {
        ScheduledExecutorService scheduledExecutorService = ThreadManager.getScheduledExecutor();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return scheduledExecutorService.schedule(callable, l8, timeUnit);
    }

    public static final ScheduledFuture scheduleAtFixedRate(Runnable runnable2, long l8, long l9) {
        ScheduledExecutorService scheduledExecutorService = ThreadManager.getScheduledExecutor();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return scheduledExecutorService.scheduleAtFixedRate(runnable2, l8, l9, timeUnit);
    }

    public static ScheduledFuture scheduleWithFixedDelay(Runnable runnable2, long l8, long l9) {
        ScheduledExecutorService scheduledExecutorService = ThreadManager.getScheduledExecutor();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return scheduledExecutorService.scheduleWithFixedDelay(runnable2, l8, l9, timeUnit);
    }

    public static final Future submit(Runnable runnable2) {
        return ThreadManager.getExecutor().submit(runnable2);
    }

    public static final Future submit(Runnable runnable2, Object object) {
        return ThreadManager.getExecutor().submit(runnable2, object);
    }

    public static final Future submit(Callable callable) {
        return ThreadManager.getExecutor().submit(callable);
    }

    public static Future submitInSingle(Runnable runnable2) {
        return ThreadManager.getSingleExecutor().submit(runnable2);
    }

    public static Future submitInSingle(Runnable runnable2, Object object) {
        return ThreadManager.getSingleExecutor().submit(runnable2, object);
    }

    public static Future submitInSingle(Callable callable) {
        return ThreadManager.getSingleExecutor().submit(callable);
    }
}

