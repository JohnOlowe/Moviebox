/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.transsion.member.view.CheckInView;
import kotlin.jvm.internal.Intrinsics;

public final class CheckInView$e
extends RecyclerView$l {
    private final int a;
    private final int b;
    private final int c;
    final /* synthetic */ CheckInView d;

    public CheckInView$e(CheckInView checkInView, int n8, int n9, int n10) {
        this.d = checkInView;
        this.a = n8;
        this.b = n9;
        this.c = n10;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView$y recyclerView$y) {
        int n8;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(recyclerView, "parent");
        String string2 = "state";
        Intrinsics.h(recyclerView$y, string2);
        int n9 = recyclerView.getChildAdapterPosition(view);
        int n10 = this.a;
        int n11 = n9 % n10;
        int n12 = this.b;
        rect.left = n8 = n11 * n12 / n10;
        n11 = (n11 + 1) * n12 / n10;
        rect.right = n12 -= n11;
        if (n9 >= n10) {
            rect.top = n9 = this.c;
        }
    }
}

