/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.fragment.tab.TrendingFragment;
import java.util.List;

public final class i1
implements Runnable {
    public final /* synthetic */ TrendingFragment a;
    public final /* synthetic */ List b;

    public /* synthetic */ i1(TrendingFragment trendingFragment, List list2) {
        this.a = trendingFragment;
        this.b = list2;
    }

    public final void run() {
        TrendingFragment trendingFragment = this.a;
        List list2 = this.b;
        TrendingFragment.A0(trendingFragment, list2);
    }
}

