/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsBiddingActivity;

public final class l
implements Runnable {
    public final /* synthetic */ AbsBiddingActivity a;

    public /* synthetic */ l(AbsBiddingActivity absBiddingActivity) {
        this.a = absBiddingActivity;
    }

    public final void run() {
        AbsBiddingActivity.T(this.a);
    }
}

