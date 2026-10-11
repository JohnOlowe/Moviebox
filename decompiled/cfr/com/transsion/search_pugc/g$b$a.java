/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc;

import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.transsion.search_pugc.g;
import kotlin.jvm.internal.Intrinsics;

public final class g$b$a
implements f {
    g$b$a() {
    }

    public /* synthetic */ void onCreate(u u8) {
        e.a(this, u8);
    }

    public void onDestroy(u u8) {
        Intrinsics.h(u8, "owner");
        g.c().remove(u8);
    }

    public /* synthetic */ void onPause(u u8) {
        e.c(this, u8);
    }

    public /* synthetic */ void onResume(u u8) {
        e.d(this, u8);
    }

    public /* synthetic */ void onStart(u u8) {
        e.e(this, u8);
    }

    public /* synthetic */ void onStop(u u8) {
        e.f(this, u8);
    }
}

