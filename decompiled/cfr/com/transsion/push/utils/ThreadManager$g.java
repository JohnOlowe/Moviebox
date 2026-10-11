/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

abstract class ThreadManager$g {
    private static HandlerThread a;
    private static Handler b;

    static {
        Object object = new HandlerThread("globle_timer");
        a = object;
        ((Thread)object).start();
        Looper looper = a.getLooper();
        b = object = new Handler(looper);
    }

    static /* synthetic */ Handler a() {
        return b;
    }
}

