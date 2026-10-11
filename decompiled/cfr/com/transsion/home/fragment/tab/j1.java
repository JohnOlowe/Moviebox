/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.fragment.tab.TrendingFragment;
import java.util.List;

public final class j1
implements Runnable {
    public final /* synthetic */ TrendingFragment a;
    public final /* synthetic */ List b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ j1(TrendingFragment trendingFragment, List list2, boolean bl) {
        this.a = trendingFragment;
        this.b = list2;
        this.c = bl;
    }

    public final void run() {
        TrendingFragment trendingFragment = this.a;
        List list2 = this.b;
        boolean bl = this.c;
        TrendingFragment.J0(trendingFragment, list2, bl);
    }
}

