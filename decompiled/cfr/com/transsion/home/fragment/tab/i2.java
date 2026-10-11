/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.MainOperateData;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import kotlin.jvm.functions.Function1;

public final class i2
implements Function1 {
    public final /* synthetic */ TrendingUGCFragment a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ i2(TrendingUGCFragment trendingUGCFragment, Function1 function1) {
        this.a = trendingUGCFragment;
        this.b = function1;
    }

    public final Object invoke(Object object) {
        TrendingUGCFragment trendingUGCFragment = this.a;
        Function1 function1 = this.b;
        object = (MainOperateData)object;
        return TrendingUGCFragment.z0(trendingUGCFragment, function1, (MainOperateData)object);
    }
}

