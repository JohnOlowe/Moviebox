/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.nativead.BiddingListManager;

public final class e
implements Runnable {
    public final /* synthetic */ BiddingListManager a;

    public /* synthetic */ e(BiddingListManager biddingListManager) {
        this.a = biddingListManager;
    }

    public final void run() {
        BiddingListManager.a(this.a);
    }
}

