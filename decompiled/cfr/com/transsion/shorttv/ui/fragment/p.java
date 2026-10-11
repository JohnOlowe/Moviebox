/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;

public final class p
implements SwipeRefreshLayout$j {
    public final /* synthetic */ SwipeRefreshLayout a;
    public final /* synthetic */ ShortTVDiscoverFragment b;

    public /* synthetic */ p(SwipeRefreshLayout swipeRefreshLayout, ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.a = swipeRefreshLayout;
        this.b = shortTVDiscoverFragment;
    }

    public final void a() {
        SwipeRefreshLayout swipeRefreshLayout = this.a;
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.b;
        ShortTVDiscoverFragment.h0(swipeRefreshLayout, shortTVDiscoverFragment);
    }
}

