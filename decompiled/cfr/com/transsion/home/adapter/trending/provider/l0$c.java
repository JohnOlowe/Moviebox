/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import kotlin.jvm.internal.Intrinsics;
import rl.j;

public final class l0$c
extends RecyclerView$r {
    final /* synthetic */ j a;
    final /* synthetic */ RecyclerView b;

    l0$c(j j8, RecyclerView recyclerView) {
        this.a = j8;
        this.b = recyclerView;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        Object object2 = "recyclerView";
        Intrinsics.h(object, (String)object2);
        if (n8 == 0) {
            object = this.a;
            n8 = ((j)object).a();
            object2 = this.b;
            ((j)object).d(n8, (RecyclerView)object2);
        }
    }
}

