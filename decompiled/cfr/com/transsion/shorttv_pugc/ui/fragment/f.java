/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment;
import p6.b;

public final class f
implements b {
    public final /* synthetic */ ShortTVDiscoverFragment a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ f(ShortTVDiscoverFragment shortTVDiscoverFragment, boolean bl) {
        this.a = shortTVDiscoverFragment;
        this.b = bl;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.a;
        boolean bl = this.b;
        ShortTVDiscoverFragment.n0(shortTVDiscoverFragment, bl, baseQuickAdapter, view, n8);
    }
}

