/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.internal.Intrinsics;
import ms.x;

public final class ShortTVDiscoverFragment$h
extends RecyclerView$r {
    private int a;
    final /* synthetic */ ShortTVDiscoverFragment b;

    ShortTVDiscoverFragment$h(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.b = shortTVDiscoverFragment;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        boolean bl;
        String string2 = "recyclerView";
        Intrinsics.h(object, string2);
        super.onScrollStateChanged((RecyclerView)object, n8);
        if (n8 == 0 && (object = (x)this.b.getMViewBinding()) != null && (object = ((x)object).b) != null && !(bl = ((View)object).canScrollVertically(n8 = -1))) {
            object = this.b;
            n8 = ShortTVDiscoverFragment.B0((ShortTVDiscoverFragment)object) ? 1 : 0;
            ShortTVDiscoverFragment.y0((ShortTVDiscoverFragment)object, n8 != 0);
            object = this.b;
            n8 = 0;
            ((ShortTVDiscoverFragment)object).y1(false);
            this.a = 0;
        }
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Intrinsics.h(recyclerView, "recyclerView");
        ShortTVDiscoverFragment.E0(this.b, n9);
    }
}

