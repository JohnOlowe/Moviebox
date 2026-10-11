/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.blankj.utilcode.util.a0;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdIconActivity$c
extends RecyclerView$l {
    TestAdIconActivity$c() {
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView$y recyclerView$y) {
        int n8;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(recyclerView$y, "state");
        super.getItemOffsets(rect, view, recyclerView, recyclerView$y);
        recyclerView.getChildAdapterPosition(view);
        rect.right = n8 = a0.a(12.0f);
    }
}

