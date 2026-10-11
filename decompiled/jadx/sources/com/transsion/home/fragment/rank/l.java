package com.transsion.home.fragment.rank;

import com.transsion.home.bean.RankAllData;

/* compiled from: source */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RankListFragment f54353a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RankAllData f54354b;

    public /* synthetic */ l(RankListFragment rankListFragment, RankAllData rankAllData) {
        this.f54353a = rankListFragment;
        this.f54354b = rankAllData;
    }

    public final void run() {
        RankListFragment.i0(this.f54353a, this.f54354b);
    }
}
