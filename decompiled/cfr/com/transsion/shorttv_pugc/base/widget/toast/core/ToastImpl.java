/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.transsion.shorttv_pugc.base.widget.toast.core.ToastImpl$1;
import com.transsion.shorttv_pugc.base.widget.toast.core.i;
import lt.a;

final class ToastImpl {
    private static final Handler g;
    private final a a;
    private final i b;
    private final String c;
    private boolean d;
    private final Runnable e;
    private final Runnable f;

    static {
        Handler handler;
        Looper looper = Looper.getMainLooper();
        g = handler = new Handler(looper);
    }

    ToastImpl(Activity activity, a object) {
        Runnable runnable2 = new ToastImpl$1(this);
        this.e = runnable2;
        super(this);
        this.f = runnable2;
        this.a = object;
        this.c = object = ((Context)activity).getPackageName();
        this.b = object = new i(activity);
    }

    static /* bridge */ /* synthetic */ String a(ToastImpl toastImpl) {
        return toastImpl.c;
    }

    static /* bridge */ /* synthetic */ a b(ToastImpl toastImpl) {
        return toastImpl.a;
    }

    static /* bridge */ /* synthetic */ i c(ToastImpl toastImpl) {
        return toastImpl.b;
    }

    static /* bridge */ /* synthetic */ Handler d() {
        return g;
    }

    void e() {
        boolean bl = this.f();
        if (!bl) {
            return;
        }
        Handler handler = g;
        Runnable runnable2 = this.f;
        handler.removeCallbacks(runnable2);
        runnable2 = this.f;
        handler.post(runnable2);
    }

    boolean f() {
        return this.d;
    }

    void g(boolean bl) {
        this.d = bl;
    }

    void h() {
        boolean bl = this.f();
        if (bl) {
            return;
        }
        Handler handler = g;
        Runnable runnable2 = this.e;
        handler.removeCallbacks(runnable2);
        runnable2 = this.e;
        handler.post(runnable2);
    }
}

