/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.video;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.ad.bidding.video.BiddingBuyOutBuyOutVideoActivity;

public final class e
implements Runnable {
    public final /* synthetic */ ConstraintLayout a;
    public final /* synthetic */ BiddingBuyOutBuyOutVideoActivity b;

    public /* synthetic */ e(ConstraintLayout constraintLayout, BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        this.a = constraintLayout;
        this.b = biddingBuyOutBuyOutVideoActivity;
    }

    public final void run() {
        ConstraintLayout constraintLayout = this.a;
        BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity = this.b;
        BiddingBuyOutBuyOutVideoActivity.c1(constraintLayout, biddingBuyOutBuyOutVideoActivity);
    }
}

