/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVFavoriteFragment$b
extends RecyclerView$r {
    final /* synthetic */ ShortTVFavoriteFragment a;

    ShortTVFavoriteFragment$b(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        this.a = shortTVFavoriteFragment;
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Object object = "recyclerView";
        Intrinsics.h(recyclerView, (String)object);
        if (n9 > 0) {
            object = this.a;
            ShortTVFavoriteFragment.J0((ShortTVFavoriteFragment)object, recyclerView);
        }
    }
}

