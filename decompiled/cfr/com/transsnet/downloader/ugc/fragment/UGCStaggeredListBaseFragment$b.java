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
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$e;
import dk.a;
import kotlin.jvm.internal.Intrinsics;

public final class UGCStaggeredListBaseFragment$b
extends RecyclerView$l {
    UGCStaggeredListBaseFragment$b() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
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
        object4 = ((RecyclerView)object2).getAdapter();
        int n10 = object4 instanceof UGCDownloadStaggeredAdapter;
        Object object5 = null;
        if (n10 == 0) return;
        object4 = (UGCDownloadStaggeredAdapter)object4;
        if (object4 == null) {
            return;
        }
        n10 = ((BaseQuickAdapter)object4).getItemCount();
        if (n8 < 0) return;
        if (n8 >= n10) {
            return;
        }
        try {
            object3 = ((BaseQuickAdapter)object4).getItem(n8);
            object3 = (c)object3;
            if (object3 == null) {
                return;
            }
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            return;
        }
        n8 = object3 instanceof c$e;
        if (n8 == 0) {
            boolean bl = false;
            object = null;
            rect.left = 0;
            rect.right = 0;
            return;
        }
        n8 = (object2 = ((RecyclerView)object2).getLayoutManager()) instanceof StaggeredGridLayoutManager;
        if (n8 == 0) return;
        object2 = (StaggeredGridLayoutManager)object2;
        if (object2 == null) {
            return;
        }
        int n11 = (object = ((View)object).getLayoutParams()) instanceof StaggeredGridLayoutManager$b;
        if (n11 != 0) {
            object5 = object;
            object5 = (StaggeredGridLayoutManager$b)object;
        }
        if (object5 == null) {
            return;
        }
        int n12 = ((StaggeredGridLayoutManager$b)object5).a();
        n11 = a.b(12);
        n8 = a.b(8);
        if (n12 == 0) {
            rect.left = n11;
            rect.right = n8 /= 2;
            return;
        }
        rect.left = n8 /= 2;
        rect.right = n11;
    }
}

