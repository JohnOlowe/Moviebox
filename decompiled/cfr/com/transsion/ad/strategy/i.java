/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.view.View;
import com.transsion.ad.scene.b;
import kotlin.jvm.internal.Intrinsics;

public final class i {
    public static final i a;

    static {
        i i8;
        a = i8 = new i();
    }

    private i() {
    }

    public final void a(View view) {
        Intrinsics.h(view, "view");
        b b9 = b.a;
        int n8 = b9.m();
        if (n8 != 0) {
            n8 = 0;
            b9 = null;
            view.setVisibility(0);
        } else {
            n8 = 8;
            view.setVisibility(n8);
        }
    }
}

