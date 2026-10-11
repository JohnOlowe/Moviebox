/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.blankj.utilcode.util.a0;
import kotlin.jvm.internal.Intrinsics;

public final class BaseMusicLikedFragment$b
extends RecyclerView$l {
    BaseMusicLikedFragment$b() {
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView object, RecyclerView$y object2) {
        int n8;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(object, "parent");
        String string2 = "state";
        Intrinsics.h(object2, string2);
        super.getItemOffsets(rect, view, (RecyclerView)object, (RecyclerView$y)object2);
        int n9 = ((RecyclerView)object).getChildAdapterPosition(view);
        object2 = ((RecyclerView)object).getAdapter();
        if (object2 != null) {
            int n10;
            float f9 = 10.0f;
            rect.top = n10 = a0.a(f9);
        }
        if ((object = ((RecyclerView)object).getAdapter()) != null && n9 == (n8 = ((RecyclerView$Adapter)object).getItemCount() + -1)) {
            float f10 = 16.0f;
            rect.bottom = n9 = a0.a(f10);
        }
    }
}

