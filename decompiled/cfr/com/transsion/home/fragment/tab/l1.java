/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.view.View;
import com.tn.lib.view.DefaultView;
import com.transsion.home.fragment.tab.TrendingFragment;

public final class l1
implements View.OnClickListener {
    public final /* synthetic */ TrendingFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ l1(TrendingFragment trendingFragment, DefaultView defaultView) {
        this.a = trendingFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        TrendingFragment trendingFragment = this.a;
        DefaultView defaultView = this.b;
        TrendingFragment.D0(trendingFragment, defaultView, view);
    }
}

