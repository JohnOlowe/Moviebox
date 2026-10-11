/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

public class ThreadManager$TimerHandlerThreadHolder {
    private static Handler mHandler;
    private static HandlerThread mHandlerThread;

    static {
        Object object = new HandlerThread("globle_timer");
        mHandlerThread = object;
        ((Thread)object).start();
        Looper looper = mHandlerThread.getLooper();
        mHandler = object = new Handler(looper);
    }

    private ThreadManager$TimerHandlerThreadHolder() {
    }

    public static /* synthetic */ Handler access$500() {
        return mHandler;
    }
}

