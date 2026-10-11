/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.fragment.tab.TrendingFragment;
import kotlin.jvm.internal.Ref$BooleanRef;

public final class s1
implements Runnable {
    public final /* synthetic */ TrendingFragment a;
    public final /* synthetic */ Ref$BooleanRef b;

    public /* synthetic */ s1(TrendingFragment trendingFragment, Ref$BooleanRef ref$BooleanRef) {
        this.a = trendingFragment;
        this.b = ref$BooleanRef;
    }

    public final void run() {
        TrendingFragment trendingFragment = this.a;
        Ref$BooleanRef ref$BooleanRef = this.b;
        TrendingFragment.F0(trendingFragment, ref$BooleanRef);
    }
}

