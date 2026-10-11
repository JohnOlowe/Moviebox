/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.view.View;
import com.transsion.shorttv_pugc.base.widget.DefaultView;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;

public final class x
implements View.OnClickListener {
    public final /* synthetic */ ShortTvDetailListFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ x(ShortTvDetailListFragment shortTvDetailListFragment, DefaultView defaultView) {
        this.a = shortTvDetailListFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        ShortTvDetailListFragment shortTvDetailListFragment = this.a;
        DefaultView defaultView = this.b;
        ShortTvDetailListFragment.m0(shortTvDetailListFragment, defaultView, view);
    }
}

