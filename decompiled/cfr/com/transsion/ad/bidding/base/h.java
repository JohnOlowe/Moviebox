/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;

public final class h
implements Runnable {
    public final /* synthetic */ AbsAdBidding a;
    public final /* synthetic */ BiddingIntermediateMaterialBean b;
    public final /* synthetic */ long c;

    public /* synthetic */ h(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, long l8) {
        this.a = absAdBidding;
        this.b = biddingIntermediateMaterialBean;
        this.c = l8;
    }

    public final void run() {
        AbsAdBidding absAdBidding = this.a;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.b;
        long l8 = this.c;
        AbsAdBidding.D(absAdBidding, biddingIntermediateMaterialBean, l8);
    }
}

