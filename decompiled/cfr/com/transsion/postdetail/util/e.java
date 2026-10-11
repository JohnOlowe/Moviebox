/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.view.View;
import com.transsion.postdetail.util.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class e {
    public static final e a;

    static {
        e e9;
        a = e9 = new e();
    }

    private e() {
    }

    public static /* synthetic */ void a(Function0 function0, View view) {
        e.c(function0, view);
    }

    private static final void c(Function0 function0, View view) {
        function0.invoke();
    }

    public final void b(View[] viewArray, Function0 function0) {
        Intrinsics.h(viewArray, "view");
        String string2 = "click";
        Intrinsics.h(function0, string2);
        for (View view : viewArray) {
            d d9 = new d(function0);
            view.setOnClickListener(d9);
        }
    }
}

