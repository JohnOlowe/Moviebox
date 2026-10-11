/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.test.ad_example.TestAdInterstitialActivity;
import di.a;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdInterstitialActivity$a
extends a {
    final /* synthetic */ TestAdInterstitialActivity d;

    TestAdInterstitialActivity$a(TestAdInterstitialActivity testAdInterstitialActivity) {
        this.d = testAdInterstitialActivity;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        BiddingInterstitialManager biddingInterstitialManager = TestAdInterstitialActivity.U(this.d);
        if (biddingInterstitialManager == null) {
            Intrinsics.z("interstitialManager");
            biddingInterstitialManager = null;
        }
        TestAdInterstitialActivity testAdInterstitialActivity = this.d;
        AbsAdBidding.R0(biddingInterstitialManager, testAdInterstitialActivity, biddingIntermediateMaterialBean, false, 4, null);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
    }
}

