package com.transsion.ad.bidding.base;

/* compiled from: source */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsAdBidding f51228a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BiddingIntermediateMaterialBean f51229b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f51230c;

    public /* synthetic */ h(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, long j11) {
        this.f51228a = absAdBidding;
        this.f51229b = biddingIntermediateMaterialBean;
        this.f51230c = j11;
    }

    public final void run() {
        AbsAdBidding.y0(this.f51228a, this.f51229b, this.f51230c);
    }
}
