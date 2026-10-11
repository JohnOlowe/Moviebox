/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.transsion.shorttv_pugc.ui.adapter.provider.ShortTvFavoriteProvider;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvFavoriteProvider$c
extends RecyclerView$l {
    final /* synthetic */ ShortTvFavoriteProvider a;

    ShortTvFavoriteProvider$c(ShortTvFavoriteProvider shortTvFavoriteProvider) {
        this.a = shortTvFavoriteProvider;
    }

    public void getItemOffsets(Rect rect, View object, RecyclerView object2, RecyclerView$y recyclerView$y) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(object, "view");
        Intrinsics.h(object2, "parent");
        String string2 = "state";
        Intrinsics.h(recyclerView$y, string2);
        super.getItemOffsets(rect, (View)object, (RecyclerView)object2, recyclerView$y);
        int n8 = ((RecyclerView)object2).getChildAdapterPosition((View)object);
        object2 = ((RecyclerView)object2).getAdapter();
        if (object2 != null) {
            if (n8 == 0) {
                object = this.a;
                n8 = ShortTvFavoriteProvider.G((ShortTvFavoriteProvider)object) ? 1 : 0;
                if (n8 != 0) {
                    object = this.a;
                    rect.right = n8 = ShortTvFavoriteProvider.C((ShortTvFavoriteProvider)object) * 2;
                } else {
                    object = this.a;
                    rect.left = n8 = ShortTvFavoriteProvider.C((ShortTvFavoriteProvider)object) * 2;
                }
            } else {
                int n9 = ((RecyclerView$Adapter)object2).getItemCount() + -1;
                if (n8 == n9) {
                    rect.right = n8 = ShortTvFavoriteProvider.C(this.a);
                    object = this.a;
                    rect.left = n8 = ShortTvFavoriteProvider.C((ShortTvFavoriteProvider)object);
                } else {
                    object = this.a;
                    n8 = ShortTvFavoriteProvider.G((ShortTvFavoriteProvider)object) ? 1 : 0;
                    if (n8 != 0) {
                        object = this.a;
                        rect.right = n8 = ShortTvFavoriteProvider.C((ShortTvFavoriteProvider)object);
                    } else {
                        object = this.a;
                        rect.left = n8 = ShortTvFavoriteProvider.C((ShortTvFavoriteProvider)object);
                    }
                }
            }
        }
    }
}

