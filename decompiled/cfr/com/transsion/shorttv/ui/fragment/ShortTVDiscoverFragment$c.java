/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVDiscoverFragment$c
extends RecyclerView$r {
    final /* synthetic */ ShortTVDiscoverFragment a;

    ShortTVDiscoverFragment$c(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.a = shortTVDiscoverFragment;
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Object object = "recyclerView";
        Intrinsics.h(recyclerView, (String)object);
        if (n9 > 0) {
            object = this.a;
            ShortTVDiscoverFragment.x0((ShortTVDiscoverFragment)object, recyclerView);
        }
    }
}

