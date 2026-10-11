/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.view.View;
import com.transsion.shorttv.base.widget.DefaultView;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;

public final class e0
implements View.OnClickListener {
    public final /* synthetic */ ShortTvDetailListFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ e0(ShortTvDetailListFragment shortTvDetailListFragment, DefaultView defaultView) {
        this.a = shortTvDetailListFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        ShortTvDetailListFragment shortTvDetailListFragment = this.a;
        DefaultView defaultView = this.b;
        ShortTvDetailListFragment.m0(shortTvDetailListFragment, defaultView, view);
    }
}

