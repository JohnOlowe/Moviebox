/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.anr;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

public final class c {
    public static final c a;

    static {
        c c9;
        a = c9 = new c();
    }

    private c() {
    }

    public final void a(String string2) {
        Intrinsics.h(string2, "msg");
        Log.w("zxb_log_consume", string2);
    }
}

