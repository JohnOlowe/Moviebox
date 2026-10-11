/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.blankj.utilcode.util.a0;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVFavoriteFragment$e
extends RecyclerView$l {
    ShortTVFavoriteFragment$e() {
    }

    public void getItemOffsets(Rect rect, View object, RecyclerView recyclerView, RecyclerView$y recyclerView$y) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(object, "view");
        Intrinsics.h(recyclerView, "parent");
        String string2 = "state";
        Intrinsics.h(recyclerView$y, string2);
        super.getItemOffsets(rect, (View)object, recyclerView, recyclerView$y);
        object = recyclerView.getAdapter();
        if (object != null) {
            int n8;
            float f9 = 16.0f;
            rect.top = n8 = a0.a(f9);
        }
    }
}

