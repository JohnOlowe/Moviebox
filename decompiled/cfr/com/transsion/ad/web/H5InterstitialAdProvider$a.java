/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web;

import android.app.Activity;
import com.blankj.utilcode.util.a;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.web.H5AdStateEnum;
import com.transsion.ad.web.H5InterstitialAdProvider;
import com.transsion.ad.web.b;

public final class H5InterstitialAdProvider$a
extends di.a {
    H5InterstitialAdProvider$a() {
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        b b9 = H5InterstitialAdProvider.b();
        if (b9 != null) {
            String string2 = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
            object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
            b9.onAdStateCallback(string2, (String)object);
        }
        H5InterstitialAdProvider.a(H5InterstitialAdProvider.a);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        BiddingInterstitialManager biddingInterstitialManager;
        super.j(biddingIntermediateMaterialBean);
        Activity activity = a.b();
        if (activity != null && (biddingInterstitialManager = H5InterstitialAdProvider.d()) != null) {
            int n8 = 4;
            AbsAdBidding.R0(biddingInterstitialManager, activity, biddingIntermediateMaterialBean, false, n8, null);
        }
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        object = H5InterstitialAdProvider.b();
        if (object != null) {
            String string2 = H5AdStateEnum.MB_H5_AD_STATE_ON_REWARDED.getValue();
            String string3 = "\u5c55\u793a\u6210\u529f";
            object.onAdStateCallback(string2, string3);
        }
        H5InterstitialAdProvider.a(H5InterstitialAdProvider.a);
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        object = H5InterstitialAdProvider.b();
        if (object != null) {
            String string2 = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
            String string3 = "\u5c55\u793a\u5931\u8d25";
            object.onAdStateCallback(string2, string3);
        }
        H5InterstitialAdProvider.a(H5InterstitialAdProvider.a);
    }
}

