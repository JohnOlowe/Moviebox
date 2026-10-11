/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install.ui;

import android.os.Handler;
import android.os.Looper;
import com.transsion.wrapperad.install.appinfo.AppChangeInfo;
import com.transsion.wrapperad.install.ui.a;
import com.transsion.wrapperad.install.ui.b;
import com.transsion.wrapperad.install.ui.c;
import java.io.Serializable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

public final class d {
    public static final d a;
    private static AppChangeInfo b;
    private static final AtomicBoolean c;
    private static final ConcurrentLinkedQueue d;
    private static a e;
    private static final Handler f;

    static {
        Object object = new d();
        a = object;
        c = object = new AtomicBoolean(false);
        object = new ConcurrentLinkedQueue();
        d = object;
        Looper looper = Looper.getMainLooper();
        f = object = new Handler(looper);
    }

    private d() {
    }

    public static /* synthetic */ void a() {
        com.transsion.wrapperad.install.ui.d.g();
    }

    public static /* synthetic */ void b(int n8) {
        com.transsion.wrapperad.install.ui.d.f(n8);
    }

    private final void e(AppChangeInfo object) {
        if (object == null) {
            object = com.transsion.wrapperad.install.a.a;
            String string2 = this.k();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> displayTask() --> info == null");
            string2 = stringBuilder.toString();
            ((com.transsion.wrapperad.install.a)object).a(string2);
            return;
        }
        Object object2 = c;
        boolean bl = ((AtomicBoolean)object2).get();
        if (bl) {
            object = com.transsion.wrapperad.install.a.a;
            object2 = this.k();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(" --> displayTask() --> isTaskShowing == true");
            object2 = stringBuilder.toString();
            ((com.transsion.wrapperad.install.a)object).a((String)object2);
            return;
        }
        ((AtomicBoolean)object2).set(true);
        b = object;
        int n8 = yx.a.a.l();
        object2 = f;
        Runnable runnable2 = new b(n8);
        ((Handler)object2).post(runnable2);
        runnable2 = new c();
        long l8 = (long)n8 * 1000L;
        ((Handler)object2).postDelayed(runnable2, l8);
    }

    private static final void f(int n8) {
        Object object = e;
        if (object != null) {
            object.onAppInstalledTipStart();
        }
        object = com.transsion.wrapperad.install.a.a;
        String string2 = a.k();
        Object object2 = e;
        if (object2 != null) {
            int n9 = object2.hashCode();
            object2 = n9;
        } else {
            boolean bl = false;
            object2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> displayTask() --> listener = ");
        stringBuilder.append(object2);
        stringBuilder.append(" --> items = ");
        stringBuilder.append(n8);
        String string3 = stringBuilder.toString();
        ((com.transsion.wrapperad.install.a)object).a(string3);
    }

    private static final void g() {
        b = null;
        com.transsion.wrapperad.install.a a9 = com.transsion.wrapperad.install.a.a;
        d d9 = a;
        Object object = d9.k();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> displayTask() --> \u65f6\u95f4\u5230\u81ea\u52a8\u5173\u95ed");
        object = stringBuilder.toString();
        a9.a((String)object);
        object = e;
        if (object != null) {
            object.onAppInstalledTipEnd();
        }
        c.set(false);
        object = d9.k();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append((String)object);
        stringBuilder2.append(" --> displayTask() --> isTaskShowing = false");
        object = stringBuilder2.toString();
        a9.a((String)object);
        com.transsion.wrapperad.install.ui.d.i(d9, false, 1, null);
    }

    public static /* synthetic */ void i(d d9, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        d9.h(bl);
    }

    private final String k() {
        String string2 = a.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void c(AppChangeInfo object) {
        Intrinsics.h(object, "info");
        d.add(object);
        com.transsion.wrapperad.install.a a9 = com.transsion.wrapperad.install.a.a;
        String string2 = this.k();
        object = ((AppChangeInfo)object).getPackageName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> addAppChangeInfo() --> ");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        a9.a((String)object);
        com.transsion.wrapperad.install.ui.d.i(this, false, 1, null);
    }

    public final void d() {
        e = null;
        f.removeCallbacksAndMessages(null);
    }

    public final void h(boolean bl) {
        Object object = b;
        String string2 = null;
        if (object != null) {
            object = com.transsion.wrapperad.install.a.a;
            String string3 = this.k();
            Serializable serializable = b;
            if (serializable != null) {
                string2 = ((AppChangeInfo)serializable).getPackageName();
            }
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append(string3);
            ((StringBuilder)serializable).append(" --> doNextTask() --> \u6b63\u5728\u5c55\u793a pkg = ");
            ((StringBuilder)serializable).append(string2);
            ((StringBuilder)serializable).append("--> \u8fd4\u56de ");
            string2 = ((StringBuilder)serializable).toString();
            ((com.transsion.wrapperad.install.a)object).a(string2);
            return;
        }
        object = (AppChangeInfo)d.poll();
        com.transsion.wrapperad.install.a a9 = com.transsion.wrapperad.install.a.a;
        String string4 = this.k();
        if (object != null) {
            string2 = ((AppChangeInfo)object).getPackageName();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string4);
        stringBuilder.append(" --> doNextTask() --> ");
        stringBuilder.append(string2);
        stringBuilder.append(" --> \u6d88\u606f\u6e05\u7a7a");
        string2 = stringBuilder.toString();
        a9.a(string2);
        this.e((AppChangeInfo)object);
    }

    public final AppChangeInfo j() {
        AppChangeInfo appChangeInfo = b;
        if (appChangeInfo == null) {
            int n8 = 1;
            com.transsion.wrapperad.install.ui.d.i(this, false, n8, null);
            appChangeInfo = b;
        }
        return appChangeInfo;
    }

    public final void l(a a9) {
        e = a9;
    }
}

