/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import com.transsion.ad.bidding.icon.BiddingIconAdManager;

public final class d
implements Runnable {
    public final /* synthetic */ BiddingIconAdManager a;

    public /* synthetic */ d(BiddingIconAdManager biddingIconAdManager) {
        this.a = biddingIconAdManager;
    }

    public final void run() {
        BiddingIconAdManager.z(this.a);
    }
}

