package com.transsion.ad.bidding.base;

/* compiled from: source */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsAdBidding f51220a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BiddingIntermediateMaterialBean f51221b;

    public /* synthetic */ d(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.f51220a = absAdBidding;
        this.f51221b = biddingIntermediateMaterialBean;
    }

    public final void run() {
        AbsAdBidding.H0(this.f51220a, this.f51221b);
    }
}
