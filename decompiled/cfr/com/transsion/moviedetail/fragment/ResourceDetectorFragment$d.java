/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import dk.a;
import kotlin.jvm.internal.Intrinsics;

public final class ResourceDetectorFragment$d
extends RecyclerView$l {
    ResourceDetectorFragment$d() {
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView object, RecyclerView$y recyclerView$y) {
        int n8;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(object, "parent");
        String string2 = "state";
        Intrinsics.h(recyclerView$y, string2);
        super.getItemOffsets(rect, view, (RecyclerView)object, recyclerView$y);
        int n9 = ((RecyclerView)object).getChildAdapterPosition(view);
        object = ((RecyclerView)object).getAdapter();
        recyclerView$y = null;
        if (object != null) {
            n8 = ((RecyclerView$Adapter)object).getItemCount();
        } else {
            n8 = 0;
            object = null;
        }
        int n10 = 4;
        if (n9 == 0) {
            rect.left = 0;
            rect.right = n9 = a.b(n10);
        } else if (n9 == (n8 += -1)) {
            rect.left = n9 = a.b(n10);
            rect.right = 0;
        } else {
            rect.left = n9 = a.b(n10);
            rect.right = n9 = a.b(n10);
        }
    }
}

