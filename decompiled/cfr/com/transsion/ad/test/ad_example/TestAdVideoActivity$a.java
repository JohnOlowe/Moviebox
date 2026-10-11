/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.test.ad_example.TestAdVideoActivity;
import di.a;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;

public final class TestAdVideoActivity$a
extends a {
    final /* synthetic */ TestAdVideoActivity d;

    TestAdVideoActivity$a(TestAdVideoActivity testAdVideoActivity) {
        this.d = testAdVideoActivity;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        TestAdVideoActivity testAdVideoActivity = this.d;
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onBiddingError() --> p0 = ");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        b$a.c(testAdVideoActivity, 6, string2, null, false, 12, null);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        BiddingVideoManager biddingVideoManager = TestAdVideoActivity.U(this.d);
        if (biddingVideoManager == null) {
            Intrinsics.z("videoManager");
            biddingVideoManager = null;
        }
        TestAdVideoActivity testAdVideoActivity = this.d;
        AbsAdBidding.R0(biddingVideoManager, testAdVideoActivity, biddingIntermediateMaterialBean, false, 4, null);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        b$a.c(this.d, 6, "onBiddingWrapperAdShowError() --> \u5c55\u793a\u5931\u8d25", null, false, 12, null);
    }
}

