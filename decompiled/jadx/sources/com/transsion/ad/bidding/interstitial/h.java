package com.transsion.ad.bidding.interstitial;

import com.transsion.ad.view.RoundedCornerLayout;

/* compiled from: source */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BiddingBuyOutInterstitialActionActivity f51332a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RoundedCornerLayout f51333b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f51334c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f51335d;

    public /* synthetic */ h(BiddingBuyOutInterstitialActionActivity biddingBuyOutInterstitialActionActivity, RoundedCornerLayout roundedCornerLayout, int i11, int i12) {
        this.f51332a = biddingBuyOutInterstitialActionActivity;
        this.f51333b = roundedCornerLayout;
        this.f51334c = i11;
        this.f51335d = i12;
    }

    public final void run() {
        BiddingBuyOutInterstitialActionActivity.b1(this.f51332a, this.f51333b, this.f51334c, this.f51335d);
    }
}
