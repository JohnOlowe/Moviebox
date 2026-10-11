package com.transsion.ad.bidding.base;

/* compiled from: source */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsAdBidding f51217a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BiddingIntermediateMaterialBean f51218b;

    public /* synthetic */ b(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.f51217a = absAdBidding;
        this.f51218b = biddingIntermediateMaterialBean;
    }

    public final void run() {
        AbsAdBidding.C0(this.f51217a, this.f51218b);
    }
}
