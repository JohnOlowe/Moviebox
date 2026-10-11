/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.transsion.postdetail.layer.SystemTimeManager$a;
import com.transsion.postdetail.layer.SystemTimeManager$mTrackingRunnable$1;

public final class SystemTimeManager {
    private Handler a;
    private SystemTimeManager$a b;
    private boolean c;
    private final HandlerThread d;
    private final Runnable e;

    public SystemTimeManager(SystemTimeManager$a systemTimeManager$a) {
        Object object = new HandlerThread("SystemTimeManager");
        this.d = object;
        Object object2 = new SystemTimeManager$mTrackingRunnable$1(this);
        this.e = object2;
        ((Thread)object).start();
        object = ((HandlerThread)object).getLooper();
        this.a = object2 = new Handler((Looper)object);
        this.b = systemTimeManager$a;
    }

    public static final /* synthetic */ Handler a(SystemTimeManager systemTimeManager) {
        return systemTimeManager.a;
    }

    public static final /* synthetic */ SystemTimeManager$a b(SystemTimeManager systemTimeManager) {
        return systemTimeManager.b;
    }

    public final void c() {
        this.e();
        this.c = false;
        Handler handler = this.a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.a = null;
        this.b = null;
        this.d.quitSafely();
    }

    public final void d() {
        Runnable runnable2;
        boolean bl = this.c;
        if (bl) {
            return;
        }
        this.c = bl = true;
        Handler handler = this.a;
        if (handler != null) {
            runnable2 = this.e;
            handler.removeCallbacks(runnable2);
        }
        if ((handler = this.a) != null) {
            runnable2 = this.e;
            handler.post(runnable2);
        }
    }

    public final void e() {
        boolean bl = this.c;
        if (!bl) {
            return;
        }
        bl = false;
        this.c = false;
        Handler handler = this.a;
        if (handler != null) {
            Runnable runnable2 = this.e;
            handler.removeCallbacks(runnable2);
        }
    }
}

