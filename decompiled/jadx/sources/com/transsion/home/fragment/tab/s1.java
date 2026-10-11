package com.transsion.home.fragment.tab;

import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class s1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrendingFragment f54593a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f54594b;

    public /* synthetic */ s1(TrendingFragment trendingFragment, Ref.BooleanRef booleanRef) {
        this.f54593a = trendingFragment;
        this.f54594b = booleanRef;
    }

    public final void run() {
        TrendingFragment.U1(this.f54593a, this.f54594b);
    }
}
