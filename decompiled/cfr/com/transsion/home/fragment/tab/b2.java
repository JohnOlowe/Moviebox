/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.view.View;
import com.tn.lib.view.DefaultView;
import com.transsion.home.fragment.tab.TrendingUGCFragment;

public final class b2
implements View.OnClickListener {
    public final /* synthetic */ TrendingUGCFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ b2(TrendingUGCFragment trendingUGCFragment, DefaultView defaultView) {
        this.a = trendingUGCFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        TrendingUGCFragment trendingUGCFragment = this.a;
        DefaultView defaultView = this.b;
        TrendingUGCFragment.v0(trendingUGCFragment, defaultView, view);
    }
}

