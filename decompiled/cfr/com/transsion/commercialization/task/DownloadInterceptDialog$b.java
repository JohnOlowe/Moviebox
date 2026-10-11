/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.blankj.utilcode.util.a0;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadInterceptDialog$b
extends RecyclerView$l {
    DownloadInterceptDialog$b() {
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
        if (object != null) {
            int n9 = ((RecyclerView$Adapter)object).getItemCount();
            float f9 = 8.0f;
            int n10 = 1;
            if (n9 == n10) {
                rect.top = n8 = a0.a(f9);
            } else {
                n9 = 0x41400000;
                float f10 = 12.0f;
                if (n8 == 0) {
                    rect.top = n8 = a0.a(f9);
                    rect.bottom = n8 = a0.a(f10);
                } else {
                    int n11 = ((RecyclerView$Adapter)object).getItemCount() - n10;
                    if (n8 == n11) {
                        float f11 = 4.0f;
                        rect.bottom = n8 = a0.a(f11);
                    } else {
                        rect.bottom = n8 = a0.a(f10);
                    }
                }
            }
        }
    }
}

