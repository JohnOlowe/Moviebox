/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class LocalVideoMiddleHeaderView$b
extends RecyclerView$l {
    final /* synthetic */ int a;

    LocalVideoMiddleHeaderView$b(int n8) {
        this.a = n8;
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
            if (n8 == 0) {
                n8 = c.f() ? 1 : 0;
                boolean bl = false;
                object = null;
                if (n8 != 0) {
                    rect.right = 0;
                    rect.left = n8 = this.a;
                } else {
                    rect.left = 0;
                    rect.right = n8 = this.a;
                }
            } else {
                int n9 = ((RecyclerView$Adapter)object).getItemCount() + -1;
                if (n8 == n9) {
                    n8 = c.f() ? 1 : 0;
                    if (n8 != 0) {
                        rect.right = n8 = this.a;
                        rect.left = n8 *= 3;
                    } else {
                        rect.left = n8 = this.a;
                        rect.right = n8 *= 3;
                    }
                } else {
                    rect.right = n8 = this.a;
                    rect.left = n8;
                }
            }
        }
    }
}

