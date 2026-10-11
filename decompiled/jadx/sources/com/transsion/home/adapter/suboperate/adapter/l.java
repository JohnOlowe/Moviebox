package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.bean.BannerData;

/* compiled from: source */
public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BannerData f53610a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubHorizontalViewPagerAdapter f53611b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f53612c;

    public /* synthetic */ l(BannerData bannerData, SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter, int i11) {
        this.f53610a = bannerData;
        this.f53611b = subHorizontalViewPagerAdapter;
        this.f53612c = i11;
    }

    public final void onClick(View view) {
        SubHorizontalViewPagerAdapter.l(this.f53610a, this.f53611b, this.f53612c, view);
    }
}
