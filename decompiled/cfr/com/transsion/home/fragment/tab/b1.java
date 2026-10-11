/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.TrendingFragment;

public final class b1
implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TrendingFragment c;
    public final /* synthetic */ OperateItem d;

    public /* synthetic */ b1(int n8, int n9, TrendingFragment trendingFragment, OperateItem operateItem) {
        this.a = n8;
        this.b = n9;
        this.c = trendingFragment;
        this.d = operateItem;
    }

    public final void run() {
        int n8 = this.a;
        int n9 = this.b;
        TrendingFragment trendingFragment = this.c;
        OperateItem operateItem = this.d;
        TrendingFragment.M0(n8, n9, trendingFragment, operateItem);
    }
}

