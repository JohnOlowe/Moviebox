package com.transsion.ad.bidding.base;

/* compiled from: source */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsAdBidding f51224a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BiddingIntermediateMaterialBean f51225b;

    public /* synthetic */ f(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.f51224a = absAdBidding;
        this.f51225b = biddingIntermediateMaterialBean;
    }

    public final void run() {
        AbsAdBidding.G0(this.f51224a, this.f51225b);
    }
}
