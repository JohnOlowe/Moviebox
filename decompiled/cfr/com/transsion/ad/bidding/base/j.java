/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsAdBidding;
import java.util.List;

public final class j
implements Runnable {
    public final /* synthetic */ AbsAdBidding a;
    public final /* synthetic */ List b;

    public /* synthetic */ j(AbsAdBidding absAdBidding, List list2) {
        this.a = absAdBidding;
        this.b = list2;
    }

    public final void run() {
        AbsAdBidding absAdBidding = this.a;
        List list2 = this.b;
        AbsAdBidding.B(absAdBidding, list2);
    }
}

