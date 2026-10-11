/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending;

import com.transsion.home.adapter.trending.b;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.home.viewmodel.TrendingViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class a
implements Function0 {
    public final /* synthetic */ TrendingFragment a;
    public final /* synthetic */ com.transsion.home.preload.b b;
    public final /* synthetic */ b c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ TrendingViewModel e;

    public /* synthetic */ a(TrendingFragment trendingFragment, com.transsion.home.preload.b b9, b b10, Function1 function1, TrendingViewModel trendingViewModel) {
        this.a = trendingFragment;
        this.b = b9;
        this.c = b10;
        this.d = function1;
        this.e = trendingViewModel;
    }

    public final Object invoke() {
        TrendingFragment trendingFragment = this.a;
        com.transsion.home.preload.b b9 = this.b;
        b b10 = this.c;
        Function1 function1 = this.d;
        TrendingViewModel trendingViewModel = this.e;
        return com.transsion.home.adapter.trending.b.Q1(trendingFragment, b9, b10, function1, trendingViewModel);
    }
}

