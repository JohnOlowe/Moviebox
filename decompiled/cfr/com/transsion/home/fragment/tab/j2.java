/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import kotlin.jvm.functions.Function1;

public final class j2
implements Function1 {
    public final /* synthetic */ TrendingUGCFragment a;

    public /* synthetic */ j2(TrendingUGCFragment trendingUGCFragment) {
        this.a = trendingUGCFragment;
    }

    public final Object invoke(Object object) {
        TrendingUGCFragment trendingUGCFragment = this.a;
        object = (TrendingRespData)object;
        return TrendingUGCFragment.D0(trendingUGCFragment, (TrendingRespData)object);
    }
}

