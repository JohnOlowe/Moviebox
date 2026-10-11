/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import com.transsion.home.bean.RankAllData;
import com.transsion.home.fragment.rank.RankListFragment;

public final class l
implements Runnable {
    public final /* synthetic */ RankListFragment a;
    public final /* synthetic */ RankAllData b;

    public /* synthetic */ l(RankListFragment rankListFragment, RankAllData rankAllData) {
        this.a = rankListFragment;
        this.b = rankAllData;
    }

    public final void run() {
        RankListFragment rankListFragment = this.a;
        RankAllData rankAllData = this.b;
        RankListFragment.d0(rankListFragment, rankAllData);
    }
}

