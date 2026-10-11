package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import com.transsion.shorttv_pugc.bean.BannerData;

/* compiled from: source */
public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BannerData f66219a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ShortTVBannerAdapter f66220b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f66221c;

    public /* synthetic */ a(BannerData bannerData, ShortTVBannerAdapter shortTVBannerAdapter, int i11) {
        this.f66219a = bannerData;
        this.f66220b = shortTVBannerAdapter;
        this.f66221c = i11;
    }

    public final void onClick(View view) {
        ShortTVBannerAdapter.i(this.f66219a, this.f66220b, this.f66221c, view);
    }
}
