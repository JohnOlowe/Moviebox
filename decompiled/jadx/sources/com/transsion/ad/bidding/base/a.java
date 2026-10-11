package com.transsion.ad.bidding.base;

/* compiled from: source */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsAdBidding f51215a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BiddingIntermediateMaterialBean f51216b;

    public /* synthetic */ a(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.f51215a = absAdBidding;
        this.f51216b = biddingIntermediateMaterialBean;
    }

    public final void run() {
        AbsAdBidding.F0(this.f51215a, this.f51216b);
    }
}
