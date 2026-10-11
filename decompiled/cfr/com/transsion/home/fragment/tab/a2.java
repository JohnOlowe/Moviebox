/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.fragment.tab.TrendingUGCFragment;
import java.util.List;

public final class a2
implements Runnable {
    public final /* synthetic */ TrendingUGCFragment a;
    public final /* synthetic */ List b;

    public /* synthetic */ a2(TrendingUGCFragment trendingUGCFragment, List list2) {
        this.a = trendingUGCFragment;
        this.b = list2;
    }

    public final void run() {
        TrendingUGCFragment trendingUGCFragment = this.a;
        List list2 = this.b;
        TrendingUGCFragment.A0(trendingUGCFragment, list2);
    }
}

