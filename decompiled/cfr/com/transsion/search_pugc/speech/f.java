/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

public final class f {
    public static final f a;

    static {
        f f9;
        a = f9 = new f();
    }

    private f() {
    }

    public final void a(String string2) {
        Intrinsics.h(string2, "msg");
    }

    public final void b(String string2) {
        Intrinsics.h(string2, "msg");
        Log.w("sr_log", string2);
    }
}

