/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.fragment.tab.TrendingFragment;

public final class t1
implements Runnable {
    public final /* synthetic */ TrendingFragment a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;

    public /* synthetic */ t1(TrendingFragment trendingFragment, boolean bl, int n8) {
        this.a = trendingFragment;
        this.b = bl;
        this.c = n8;
    }

    public final void run() {
        TrendingFragment trendingFragment = this.a;
        boolean bl = this.b;
        int n8 = this.c;
        TrendingFragment.C0(trendingFragment, bl, n8);
    }
}

