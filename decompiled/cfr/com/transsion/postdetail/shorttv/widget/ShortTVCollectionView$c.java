/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVCollectionView$c
extends RecyclerView$l {
    final /* synthetic */ ShortTVCollectionView a;

    ShortTVCollectionView$c(ShortTVCollectionView shortTVCollectionView) {
        this.a = shortTVCollectionView;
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
                view = this.a;
                n8 = ShortTVCollectionView.access$isRTL$p((ShortTVCollectionView)view) ? 1 : 0;
                if (n8 != 0) {
                    view = this.a;
                    rect.right = n8 = ShortTVCollectionView.access$getDp8$p((ShortTVCollectionView)view) * 2;
                } else {
                    view = this.a;
                    rect.left = n8 = ShortTVCollectionView.access$getDp8$p((ShortTVCollectionView)view) * 2;
                }
            } else {
                int n9 = ((RecyclerView$Adapter)object).getItemCount() + -1;
                if (n8 == n9) {
                    rect.right = n8 = ShortTVCollectionView.access$getDp8$p(this.a);
                    view = this.a;
                    rect.left = n8 = ShortTVCollectionView.access$getDp8$p((ShortTVCollectionView)view);
                } else {
                    view = this.a;
                    n8 = ShortTVCollectionView.access$isRTL$p((ShortTVCollectionView)view) ? 1 : 0;
                    if (n8 != 0) {
                        view = this.a;
                        rect.right = n8 = ShortTVCollectionView.access$getDp8$p((ShortTVCollectionView)view);
                    } else {
                        view = this.a;
                        rect.left = n8 = ShortTVCollectionView.access$getDp8$p((ShortTVCollectionView)view);
                    }
                }
            }
        }
    }
}

