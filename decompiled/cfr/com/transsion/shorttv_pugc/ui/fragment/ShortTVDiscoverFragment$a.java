/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVDiscoverFragment$a
extends RecyclerView$r {
    final /* synthetic */ ShortTVDiscoverFragment a;

    ShortTVDiscoverFragment$a(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.a = shortTVDiscoverFragment;
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Object object = "recyclerView";
        Intrinsics.h(recyclerView, (String)object);
        if (n9 > 0) {
            object = this.a;
            ShortTVDiscoverFragment.s0((ShortTVDiscoverFragment)object, recyclerView);
        }
    }
}

