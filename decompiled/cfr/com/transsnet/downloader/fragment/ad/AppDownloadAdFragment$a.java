/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment.ad;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.blankj.utilcode.util.a0;
import kotlin.jvm.internal.Intrinsics;

public final class AppDownloadAdFragment$a
extends RecyclerView$l {
    final /* synthetic */ boolean a;

    AppDownloadAdFragment$a(boolean bl) {
        this.a = bl;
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
            boolean bl = this.a;
            float f9 = 8.0f;
            float f10 = 12.0f;
            if (n8 == 0) {
                if (bl) {
                    rect.right = n8 = a0.a(f10);
                    rect.left = n8 = a0.a(f9);
                } else {
                    rect.left = n8 = a0.a(f10);
                    rect.right = n8 = a0.a(f9);
                }
                rect.bottom = n8 = a0.a(f10);
            } else {
                int n9 = ((RecyclerView$Adapter)object).getItemCount() + -1;
                if (n8 == n9) {
                    if (bl) {
                        rect.left = n8 = a0.a(f10);
                    } else {
                        rect.right = n8 = a0.a(f10);
                    }
                    rect.bottom = n8 = a0.a(f10);
                } else {
                    if (bl) {
                        rect.left = n8 = a0.a(f9);
                    } else {
                        rect.right = n8 = a0.a(f9);
                    }
                    rect.bottom = n8 = a0.a(f10);
                }
            }
        }
    }
}

