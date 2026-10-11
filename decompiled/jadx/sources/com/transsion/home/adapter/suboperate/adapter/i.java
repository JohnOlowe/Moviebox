package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter;
import com.transsion.home.bean.BannerData;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class i implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BannerData f53602a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubBannerChildPagerAdapter.SubViewPagerViewHolder f53603b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f53604c;

    public /* synthetic */ i(BannerData bannerData, SubBannerChildPagerAdapter.SubViewPagerViewHolder subViewPagerViewHolder, int i11) {
        this.f53602a = bannerData;
        this.f53603b = subViewPagerViewHolder;
        this.f53604c = i11;
    }

    public final Object invoke(Object obj) {
        return SubBannerChildPagerAdapter.SubViewPagerViewHolder.h(this.f53602a, this.f53603b, this.f53604c, (View) obj);
    }
}
