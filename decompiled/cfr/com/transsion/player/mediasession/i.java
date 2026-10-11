/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

public final class i {
    public static final i a;

    static {
        i i8;
        a = i8 = new i();
    }

    private i() {
    }

    public final void a(String string2) {
        Intrinsics.h(string2, "msg");
    }

    public final void b(String string2) {
        Intrinsics.h(string2, "msg");
        Log.e("m_log", string2);
    }
}

