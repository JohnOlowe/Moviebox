/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import kotlin.jvm.internal.Intrinsics;

public final class CategoryDiscoverDialog$c
extends RecyclerView$l {
    private final int a;
    private final int b;
    private final boolean c;

    public CategoryDiscoverDialog$c(int n8, int n9, boolean bl) {
        this.a = n8;
        this.b = n9;
        this.c = bl;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView$y recyclerView$y) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(recyclerView, "parent");
        String string2 = "state";
        Intrinsics.h(recyclerView$y, string2);
        int n8 = recyclerView.getChildAdapterPosition(view);
        int n9 = this.a;
        int n10 = n8 % n9;
        int n11 = this.c;
        if (n11 != 0) {
            n11 = this.b;
            int n12 = n10 * n11 / n9;
            rect.left = n12 = n11 - n12;
            rect.right = n10 = (n10 + 1) * n11 / n9;
            if (n8 < n9) {
                rect.top = n11;
            }
            rect.bottom = n11;
        } else {
            int n13;
            n11 = this.b;
            rect.left = n13 = n10 * n11 / n9;
            n10 = (n10 + 1) * n11 / n9;
            rect.right = n10 = n11 - n10;
            if (n8 >= n9) {
                rect.top = n11;
            }
        }
    }
}

