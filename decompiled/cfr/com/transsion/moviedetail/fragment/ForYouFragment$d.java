/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import dk.a;
import kotlin.jvm.internal.Intrinsics;

public final class ForYouFragment$d
extends RecyclerView$l {
    ForYouFragment$d() {
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView$y recyclerView$y) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(recyclerView, "parent");
        String string2 = "state";
        Intrinsics.h(recyclerView$y, string2);
        int n8 = recyclerView.getChildAdapterPosition(view);
        int n9 = -1;
        if (n8 == n9) {
            return;
        }
        n8 = 4;
        n9 = a.b(n8);
        int n10 = a.b(8);
        n8 = a.b(n8);
        rect.set(n9, n10, n8, 0);
    }
}

