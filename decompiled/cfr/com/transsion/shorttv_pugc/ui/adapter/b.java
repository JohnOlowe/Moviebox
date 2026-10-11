/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView$b0;
import kotlin.jvm.internal.Intrinsics;
import ms.e0;

public final class b
extends RecyclerView$b0 {
    private final e0 a;

    public b(View object) {
        Intrinsics.h(object, "view");
        super((View)object);
        object = e0.a((View)object);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
    }

    public final e0 f() {
        return this.a;
    }
}

