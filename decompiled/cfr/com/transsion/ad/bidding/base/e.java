/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;

public final class e
implements Runnable {
    public final /* synthetic */ AbsAdBidding a;
    public final /* synthetic */ TAdErrorCode b;

    public /* synthetic */ e(AbsAdBidding absAdBidding, TAdErrorCode tAdErrorCode) {
        this.a = absAdBidding;
        this.b = tAdErrorCode;
    }

    public final void run() {
        AbsAdBidding absAdBidding = this.a;
        TAdErrorCode tAdErrorCode = this.b;
        AbsAdBidding.G(absAdBidding, tAdErrorCode);
    }
}

