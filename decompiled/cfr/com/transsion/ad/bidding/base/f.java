/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;

public final class f
implements Runnable {
    public final /* synthetic */ AbsAdBidding a;
    public final /* synthetic */ BiddingIntermediateMaterialBean b;

    public /* synthetic */ f(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.a = absAdBidding;
        this.b = biddingIntermediateMaterialBean;
    }

    public final void run() {
        AbsAdBidding absAdBidding = this.a;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.b;
        AbsAdBidding.y(absAdBidding, biddingIntermediateMaterialBean);
    }
}

