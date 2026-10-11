package com.transsion.home.fragment.tab;

import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class b1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f54498a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f54499b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TrendingFragment f54500c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ OperateItem f54501d;

    public /* synthetic */ b1(int i11, int i12, TrendingFragment trendingFragment, OperateItem operateItem) {
        this.f54498a = i11;
        this.f54499b = i12;
        this.f54500c = trendingFragment;
        this.f54501d = operateItem;
    }

    public final void run() {
        TrendingFragment.f2(this.f54498a, this.f54499b, this.f54500c, this.f54501d);
    }
}
