package com.transsion.ad.bidding.video;

import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: source */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f51413a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BiddingBuyOutBuyOutVideoActivity f51414b;

    public /* synthetic */ e(ConstraintLayout constraintLayout, BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        this.f51413a = constraintLayout;
        this.f51414b = biddingBuyOutBuyOutVideoActivity;
    }

    public final void run() {
        BiddingBuyOutBuyOutVideoActivity.e1(this.f51413a, this.f51414b);
    }
}
