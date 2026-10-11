/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.blankj.utilcode.util.a0;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdMccActivity$c
extends RecyclerView$l {
    TestAdMccActivity$c() {
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView object, RecyclerView$y recyclerView$y) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(object, "parent");
        String string2 = "state";
        Intrinsics.h(recyclerView$y, string2);
        super.getItemOffsets(rect, view, (RecyclerView)object, recyclerView$y);
        int n8 = ((RecyclerView)object).getChildAdapterPosition(view);
        object = ((RecyclerView)object).getAdapter();
        if (object != null && n8 == 0) {
            float f9 = 8.0f;
            rect.top = n8 = a0.a(f9);
        }
        rect.bottom = n8 = a0.a(16.0f);
    }
}

