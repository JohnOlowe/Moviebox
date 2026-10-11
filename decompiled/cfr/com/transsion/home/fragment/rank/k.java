/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import com.transsion.home.bean.RankAllData;
import com.transsion.home.fragment.rank.RankListFragment;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ RankListFragment a;

    public /* synthetic */ k(RankListFragment rankListFragment) {
        this.a = rankListFragment;
    }

    public final Object invoke(Object object) {
        RankListFragment rankListFragment = this.a;
        object = (RankAllData)object;
        return RankListFragment.a0(rankListFragment, (RankAllData)object);
    }
}

