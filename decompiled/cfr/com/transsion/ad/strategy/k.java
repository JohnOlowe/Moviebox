/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.transsion.ad.strategy.a;
import kotlin.jvm.internal.Intrinsics;

public final class k
implements f {
    public static final k a;

    static {
        k k8;
        a = k8 = new k();
    }

    private k() {
    }

    public /* synthetic */ void onCreate(u u8) {
        e.a(this, u8);
    }

    public /* synthetic */ void onDestroy(u u8) {
        e.b(this, u8);
    }

    public /* synthetic */ void onPause(u u8) {
        e.c(this, u8);
    }

    public /* synthetic */ void onResume(u u8) {
        e.d(this, u8);
    }

    public void onStart(u u8) {
        Intrinsics.h(u8, "owner");
        e.e(this, u8);
        com.transsion.ad.strategy.a.a.a();
    }

    public void onStop(u u8) {
        Intrinsics.h(u8, "owner");
        e.f(this, u8);
        com.transsion.ad.strategy.a.a.b();
    }
}

