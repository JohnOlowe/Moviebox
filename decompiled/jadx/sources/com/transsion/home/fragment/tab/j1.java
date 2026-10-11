package com.transsion.home.fragment.tab;

import java.util.List;

/* compiled from: source */
public final /* synthetic */ class j1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrendingFragment f54556a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f54557b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f54558c;

    public /* synthetic */ j1(TrendingFragment trendingFragment, List list, boolean z10) {
        this.f54556a = trendingFragment;
        this.f54557b = list;
        this.f54558c = z10;
    }

    public final void run() {
        TrendingFragment.k1(this.f54556a, this.f54557b, this.f54558c);
    }
}
