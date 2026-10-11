/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.fragment.tab.TrendingFragment;
import kotlin.jvm.functions.Function1;

public final class a1
implements Function1 {
    public final /* synthetic */ TrendingFragment a;

    public /* synthetic */ a1(TrendingFragment trendingFragment) {
        this.a = trendingFragment;
    }

    public final Object invoke(Object object) {
        TrendingFragment trendingFragment = this.a;
        object = (TrendingRespData)object;
        return TrendingFragment.P0(trendingFragment, (TrendingRespData)object);
    }
}

