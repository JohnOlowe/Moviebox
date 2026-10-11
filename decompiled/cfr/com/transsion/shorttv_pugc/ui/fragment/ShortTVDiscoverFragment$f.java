/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.internal.Intrinsics;
import ms.x;

public final class ShortTVDiscoverFragment$f
extends RecyclerView$r {
    private int a;
    final /* synthetic */ ShortTVDiscoverFragment b;

    ShortTVDiscoverFragment$f(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.b = shortTVDiscoverFragment;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        boolean bl;
        String string2 = "recyclerView";
        Intrinsics.h(object, string2);
        super.onScrollStateChanged((RecyclerView)object, n8);
        if (n8 == 0 && (object = (x)this.b.getMViewBinding()) != null && (object = ((x)object).b) != null && !(bl = ((View)object).canScrollVertically(n8 = -1))) {
            object = this.b;
            n8 = ShortTVDiscoverFragment.v0((ShortTVDiscoverFragment)object) ? 1 : 0;
            ShortTVDiscoverFragment.t0((ShortTVDiscoverFragment)object, n8 != 0);
            object = this.b;
            n8 = 0;
            ((ShortTVDiscoverFragment)object).e1(false);
            this.a = 0;
        }
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Intrinsics.h(recyclerView, "recyclerView");
        ShortTVDiscoverFragment.w0(this.b, n9);
    }
}

