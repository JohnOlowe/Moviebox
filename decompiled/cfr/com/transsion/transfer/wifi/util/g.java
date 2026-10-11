/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.util;

import kotlin.jvm.internal.Intrinsics;
import lg.a;

public final class g {
    public static final g a;

    static {
        g g9;
        a = g9 = new g();
    }

    private g() {
    }

    public static /* synthetic */ void b(g g9, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = true;
        }
        g9.a(string2, bl);
    }

    public static /* synthetic */ void d(g g9, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = true;
        }
        g9.c(string2, bl);
    }

    public static /* synthetic */ void f(g g9, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        g9.e(string2, bl);
    }

    public static /* synthetic */ void h(g g9, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = true;
        }
        g9.g(string2, bl);
    }

    public final void a(String string2, boolean bl) {
        Intrinsics.h(string2, "msg");
        lg.a.a.c("mb_wifi", string2, bl);
    }

    public final void c(String string2, boolean bl) {
        Intrinsics.h(string2, "msg");
        lg.a.a.i("mb_wifi", string2, bl);
    }

    public final void e(String string2, boolean bl) {
        Intrinsics.h(string2, "msg");
        lg.a.a.x("mb_wifi_r", string2, bl);
    }

    public final void g(String string2, boolean bl) {
        Intrinsics.h(string2, "msg");
        lg.a.a.x("mb_wifi", string2, bl);
    }
}

