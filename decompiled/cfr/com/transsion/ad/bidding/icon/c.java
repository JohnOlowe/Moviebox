/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import com.transsion.ad.bidding.icon.BiddingIconAdManager;

public final class c
implements Runnable {
    public final /* synthetic */ BiddingIconAdManager a;

    public /* synthetic */ c(BiddingIconAdManager biddingIconAdManager) {
        this.a = biddingIconAdManager;
    }

    public final void run() {
        BiddingIconAdManager.y(this.a);
    }
}

