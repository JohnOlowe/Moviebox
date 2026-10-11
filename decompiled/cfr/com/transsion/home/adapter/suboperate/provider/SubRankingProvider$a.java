/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import kotlin.jvm.internal.Intrinsics;

public final class SubRankingProvider$a
extends RecyclerView$l {
    final /* synthetic */ int a;
    final /* synthetic */ int b;

    SubRankingProvider$a(int n8, int n9) {
        this.a = n8;
        this.b = n9;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView$y recyclerView$y) {
        int n8;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(recyclerView$y, "state");
        rect.left = n8 = this.a;
        rect.right = n8;
        rect.top = n8 = this.b;
    }
}

