package com.transsion.ad.bidding.base;

/* compiled from: source */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsAdBidding f51231a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BiddingIntermediateMaterialBean f51232b;

    public /* synthetic */ i(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.f51231a = absAdBidding;
        this.f51232b = biddingIntermediateMaterialBean;
    }

    public final void run() {
        AbsAdBidding.I0(this.f51231a, this.f51232b);
    }
}
