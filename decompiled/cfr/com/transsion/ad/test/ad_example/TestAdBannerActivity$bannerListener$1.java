/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.test.ad_example.TestAdBannerActivity;
import com.transsion.ad.test.ad_example.TestAdBannerActivity$bannerListener$1$onBiddingLoad$1;
import di.a;
import kotlinx.coroutines.i;
import oi.b$a;

public final class TestAdBannerActivity$bannerListener$1
extends a {
    final /* synthetic */ TestAdBannerActivity d;

    TestAdBannerActivity$bannerListener$1(TestAdBannerActivity testAdBannerActivity) {
        this.d = testAdBannerActivity;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        TestAdBannerActivity testAdBannerActivity = this.d;
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onBiddingError() --> Banner \u5e7f\u544a\u52a0\u8f7d\u5931\u8d25 --> errorMessage = ");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        b$a.c(testAdBannerActivity, 6, string2, null, false, 12, null);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.d);
        TestAdBannerActivity testAdBannerActivity = this.d;
        TestAdBannerActivity$bannerListener$1$onBiddingLoad$1 testAdBannerActivity$bannerListener$1$onBiddingLoad$1 = new TestAdBannerActivity$bannerListener$1$onBiddingLoad$1(biddingIntermediateMaterialBean, testAdBannerActivity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdBannerActivity$bannerListener$1$onBiddingLoad$1, 3, null);
    }
}

