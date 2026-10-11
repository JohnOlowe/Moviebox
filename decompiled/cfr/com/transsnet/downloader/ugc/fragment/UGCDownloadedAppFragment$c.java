/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$e;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment;
import dk.a;
import kotlin.jvm.internal.Intrinsics;

public final class UGCDownloadedAppFragment$c
extends RecyclerView$l {
    final /* synthetic */ UGCDownloadedAppFragment a;

    UGCDownloadedAppFragment$c(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        this.a = uGCDownloadedAppFragment;
    }

    public void getItemOffsets(Rect rect, View object, RecyclerView object2, RecyclerView$y object3) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(object, "view");
        Intrinsics.h(object2, "parent");
        Object object4 = "state";
        Intrinsics.h(object3, (String)object4);
        int n8 = ((RecyclerView)object2).getChildAdapterPosition((View)object);
        int n9 = -1;
        if (n8 == n9) {
            return;
        }
        object4 = UGCDownloadedAppFragment.i0(this.a);
        if (object4 != null && (object3 = (c)((BaseQuickAdapter)object4).f0(n8)) != null && (n8 = object3 instanceof c$e) != 0) {
            int n10;
            object2 = ((RecyclerView)object2).getLayoutManager();
            n8 = object2 instanceof StaggeredGridLayoutManager;
            n9 = 0;
            object4 = null;
            if (n8 != 0) {
                object2 = (StaggeredGridLayoutManager)object2;
            } else {
                n10 = 0;
                object2 = null;
            }
            if (object2 == null) {
                return;
            }
            n10 = (object = ((View)object).getLayoutParams()) instanceof StaggeredGridLayoutManager$b;
            if (n10 != 0) {
                object4 = object;
                object4 = (StaggeredGridLayoutManager$b)object;
            }
            if (object4 == null) {
                return;
            }
            int n11 = ((StaggeredGridLayoutManager$b)object4).a();
            n10 = dk.a.b(12);
            n8 = 8;
            n9 = dk.a.b(n8);
            if (n11 != 0) {
                int n12 = 1;
                if (n11 == n12) {
                    rect.left = n9 /= 2;
                    rect.right = n10;
                }
            } else {
                rect.left = n10;
                rect.right = n9 /= 2;
            }
            rect.bottom = n11 = dk.a.b(n8);
        }
    }
}

