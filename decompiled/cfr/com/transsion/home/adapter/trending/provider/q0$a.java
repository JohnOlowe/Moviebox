/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class q0$a
implements View.OnAttachStateChangeListener {
    final /* synthetic */ Function0 a;

    q0$a(Function0 function0) {
        this.a = function0;
    }

    public void onViewAttachedToWindow(View view) {
        Intrinsics.h(view, "v");
        this.a.invoke();
    }

    public void onViewDetachedFromWindow(View view) {
        Intrinsics.h(view, "v");
    }
}

