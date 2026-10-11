package com.transsion.ad.bidding.base;

/* compiled from: source */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsAdBidding f51226a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BiddingIntermediateMaterialBean f51227b;

    public /* synthetic */ g(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.f51226a = absAdBidding;
        this.f51227b = biddingIntermediateMaterialBean;
    }

    public final void run() {
        AbsAdBidding.E0(this.f51226a, this.f51227b);
    }
}
