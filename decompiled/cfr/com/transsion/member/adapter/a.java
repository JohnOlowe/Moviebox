/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends RecyclerView$l {
    private final int a;
    private final int b;

    public a(int n8, int n9) {
        this.a = n8;
        this.b = n9;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView$y recyclerView$y) {
        int n8;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(recyclerView$y, "state");
        int n9 = recyclerView.getChildAdapterPosition(view);
        int n10 = this.a;
        int n11 = this.b;
        rect.left = n8 = (n10 - (n9 %= n10)) * n11 / n10;
        rect.right = n11 = n11 * ++n9 / n10;
    }
}

