/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoDialogPlayListTabFragment$c
extends RecyclerView$l {
    final /* synthetic */ int a;
    final /* synthetic */ int b;

    UGCVideoDialogPlayListTabFragment$c(int n8, int n9) {
        this.a = n8;
        this.b = n9;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView object, RecyclerView$y recyclerView$y) {
        int n8;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(object, "parent");
        String string2 = "state";
        Intrinsics.h(recyclerView$y, string2);
        int n9 = ((RecyclerView)object).getChildAdapterPosition(view);
        object = ((RecyclerView)object).getAdapter();
        if (object != null) {
            n8 = ((RecyclerView$Adapter)object).getItemCount();
        } else {
            n8 = 0;
            object = null;
        }
        n8 += -1;
        if (n9 == 0) {
            rect.left = n9 = this.a;
            rect.right = n9 = this.b;
        } else if (n9 == n8) {
            rect.left = n9 = this.b;
            rect.right = n9 = this.a;
        } else {
            rect.left = n9 = this.b;
            rect.right = n9;
        }
    }
}

