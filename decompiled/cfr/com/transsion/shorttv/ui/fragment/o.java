/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import p6.b;

public final class o
implements b {
    public final /* synthetic */ ShortTVDiscoverFragment a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ o(ShortTVDiscoverFragment shortTVDiscoverFragment, boolean bl) {
        this.a = shortTVDiscoverFragment;
        this.b = bl;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.a;
        boolean bl = this.b;
        ShortTVDiscoverFragment.u0(shortTVDiscoverFragment, bl, baseQuickAdapter, view, n8);
    }
}

