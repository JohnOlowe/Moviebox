/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.blankj.utilcode.util.a0;
import kotlin.jvm.internal.Intrinsics;

public final class MemberGuideDialog$b
extends RecyclerView$l {
    MemberGuideDialog$b() {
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
            float f9 = 16.0f;
            float f10 = 24.0f;
            if (n8 == 0) {
                rect.top = n8 = a0.a(f10);
                rect.bottom = n8 = a0.a(f9);
            } else {
                int n9 = ((RecyclerView$Adapter)object).getItemCount() + -1;
                if (n8 != n9) {
                    rect.bottom = n8 = a0.a(f9);
                } else {
                    int n10 = ((RecyclerView$Adapter)object).getItemCount() + -1;
                    if (n8 == n10) {
                        rect.bottom = n8 = a0.a(f10);
                    }
                }
            }
        }
    }
}

