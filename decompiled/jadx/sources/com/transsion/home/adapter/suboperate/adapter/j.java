package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.bean.BannerData;

/* compiled from: source */
public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BannerData f53605a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubBannerViewHolder f53606b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f53607c;

    public /* synthetic */ j(BannerData bannerData, SubBannerViewHolder subBannerViewHolder, int i11) {
        this.f53605a = bannerData;
        this.f53606b = subBannerViewHolder;
        this.f53607c = i11;
    }

    public final void onClick(View view) {
        SubBannerViewHolder.h(this.f53605a, this.f53606b, this.f53607c, view);
    }
}
