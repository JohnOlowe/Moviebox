package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter;
import com.transsion.home.bean.BannerData;

/* compiled from: source */
public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubHorizontalViewPagerAdapter.a f53613a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BannerData f53614b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SubHorizontalViewPagerAdapter f53615c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f53616d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f53617e;

    public /* synthetic */ m(SubHorizontalViewPagerAdapter.a aVar, BannerData bannerData, SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter, Context context, int i11) {
        this.f53613a = aVar;
        this.f53614b = bannerData;
        this.f53615c = subHorizontalViewPagerAdapter;
        this.f53616d = context;
        this.f53617e = i11;
    }

    public final void onClick(View view) {
        SubHorizontalViewPagerAdapter.m(this.f53613a, this.f53614b, this.f53615c, this.f53616d, this.f53617e, view);
    }
}
