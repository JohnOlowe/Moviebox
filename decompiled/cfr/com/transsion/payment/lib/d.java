/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import kotlin.jvm.internal.Intrinsics;
import lg.a;

public final class d {
    public static final d a;

    static {
        d d9;
        a = d9 = new d();
    }

    private d() {
    }

    public final void a(String string2) {
        Intrinsics.h(string2, "msg");
        lg.a.a.c("co_pay", string2, true);
    }

    public final void b(String string2) {
        Intrinsics.h(string2, "msg");
        lg.a.a.i("co_pay", string2, true);
    }

    public final void c(String string2) {
        Intrinsics.h(string2, "msg");
        lg.a.a.x("co_pay", string2, true);
    }
}

