/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsBiddingActivity;

public final class n
implements Runnable {
    public final /* synthetic */ AbsBiddingActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ n(AbsBiddingActivity absBiddingActivity, String string2) {
        this.a = absBiddingActivity;
        this.b = string2;
    }

    public final void run() {
        AbsBiddingActivity absBiddingActivity = this.a;
        String string2 = this.b;
        AbsBiddingActivity.V(absBiddingActivity, string2);
    }
}

