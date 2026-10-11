/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsAdBidding$innerLoadAd$2;

public final class k
implements Runnable {
    public final /* synthetic */ AbsAdBidding a;

    public /* synthetic */ k(AbsAdBidding absAdBidding) {
        this.a = absAdBidding;
    }

    public final void run() {
        AbsAdBidding$innerLoadAd$2.a(this.a);
    }
}

