/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import com.transsion.ad.bidding.interstitial.BiddingBuyOutInterstitialActionActivity;
import com.transsion.ad.view.RoundedCornerLayout;

public final class h
implements Runnable {
    public final /* synthetic */ BiddingBuyOutInterstitialActionActivity a;
    public final /* synthetic */ RoundedCornerLayout b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ h(BiddingBuyOutInterstitialActionActivity biddingBuyOutInterstitialActionActivity, RoundedCornerLayout roundedCornerLayout, int n8, int n9) {
        this.a = biddingBuyOutInterstitialActionActivity;
        this.b = roundedCornerLayout;
        this.c = n8;
        this.d = n9;
    }

    public final void run() {
        BiddingBuyOutInterstitialActionActivity biddingBuyOutInterstitialActionActivity = this.a;
        RoundedCornerLayout roundedCornerLayout = this.b;
        int n8 = this.c;
        int n9 = this.d;
        BiddingBuyOutInterstitialActionActivity.Z0(biddingBuyOutInterstitialActionActivity, roundedCornerLayout, n8, n9);
    }
}

