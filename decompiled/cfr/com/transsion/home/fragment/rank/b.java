/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import com.transsion.home.bean.RankAllData;
import com.transsion.home.fragment.rank.RankAllFragment;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ RankAllFragment a;

    public /* synthetic */ b(RankAllFragment rankAllFragment) {
        this.a = rankAllFragment;
    }

    public final Object invoke(Object object) {
        RankAllFragment rankAllFragment = this.a;
        object = (RankAllData)object;
        return RankAllFragment.d0(rankAllFragment, (RankAllData)object);
    }
}

