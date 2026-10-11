/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

public final class o {
    public static final o a;

    static {
        o o8;
        a = o8 = new o();
    }

    private o() {
    }

    public final void a(View[] viewArray, View.OnClickListener onClickListener) {
        Intrinsics.h(viewArray, "view");
        String string2 = "click";
        Intrinsics.h(onClickListener, string2);
        for (View view : viewArray) {
            if (view == null) continue;
            view.setOnClickListener(onClickListener);
        }
    }
}

