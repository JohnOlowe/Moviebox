/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.transsion.videodetail.adapter.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class c
extends RecyclerView$l {
    private final int a;

    public c(int n8) {
        this.a = n8;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView object, RecyclerView$y object2) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(object, "parent");
        Intrinsics.h(object2, "state");
        super.getItemOffsets(rect, view, (RecyclerView)object, (RecyclerView$y)object2);
        int n8 = ((RecyclerView)object).getChildAdapterPosition(view);
        object2 = ((RecyclerView)object).getAdapter();
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.videodetail.adapter.VideoDetailEpisodeAdapter");
        object2 = ((b)object2).getData();
        int n9 = object2.size();
        object = ((RecyclerView)object).getLayoutManager();
        String string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager";
        Intrinsics.f(object, string2);
        object = (GridLayoutManager)object;
        int n10 = ((GridLayoutManager)object).U();
        n10 = n9 % n10;
        if (n10 == 0) {
            n10 = 3;
        }
        n9 -= n10;
        n10 = 0;
        object = null;
        rect.bottom = n8 >= (n9 = RangesKt.f(n9, 0)) ? (n8 = this.a) : 0;
    }
}

