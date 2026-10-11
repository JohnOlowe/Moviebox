/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.MainOperateData;
import com.transsion.home.fragment.tab.TrendingFragment;
import kotlin.jvm.functions.Function1;

public final class e1
implements Function1 {
    public final /* synthetic */ TrendingFragment a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ e1(TrendingFragment trendingFragment, Function1 function1) {
        this.a = trendingFragment;
        this.b = function1;
    }

    public final Object invoke(Object object) {
        TrendingFragment trendingFragment = this.a;
        Function1 function1 = this.b;
        object = (MainOperateData)object;
        return TrendingFragment.I0(trendingFragment, function1, (MainOperateData)object);
    }
}

