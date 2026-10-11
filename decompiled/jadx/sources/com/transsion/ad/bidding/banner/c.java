package com.transsion.ad.bidding.banner;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;

/* compiled from: source */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BiddingBuyOutBannerView f51152a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f51153b;

    public /* synthetic */ c(BiddingBuyOutBannerView biddingBuyOutBannerView, AppCompatImageView appCompatImageView) {
        this.f51152a = biddingBuyOutBannerView;
        this.f51153b = appCompatImageView;
    }

    public final void onClick(View view) {
        BiddingBuyOutBannerView.n(this.f51152a, this.f51153b, view);
    }
}
