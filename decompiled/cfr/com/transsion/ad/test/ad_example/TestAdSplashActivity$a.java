/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.app.Activity;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.test.ad_example.TestAdSplashActivity;
import di.a;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;

public final class TestAdSplashActivity$a
extends a {
    final /* synthetic */ TestAdSplashActivity d;

    TestAdSplashActivity$a(TestAdSplashActivity testAdSplashActivity) {
        this.d = testAdSplashActivity;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        TestAdSplashActivity testAdSplashActivity = this.d;
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onBiddingError() --> p0 = ");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        b$a.c(testAdSplashActivity, 6, string2, null, false, 12, null);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        Object object = oi.a.a;
        Object object2 = AdPlanUtil.a;
        Object object3 = biddingIntermediateMaterialBean != null ? biddingIntermediateMaterialBean.getPlans() : null;
        object2 = ((AdPlanUtil)object2).a((AdPlans)object3);
        object2 = object2 != null ? ((AdMaterialList)object2).getH5Link() : null;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("h5:");
        ((StringBuilder)object3).append((String)object2);
        object3 = ((StringBuilder)object3).toString();
        int n8 = 12;
        object2 = "SplashH5";
        oi.a.g((oi.a)object, (String)object2, (String)object3, 0, false, n8, null);
        object = TestAdSplashActivity.U(this.d);
        if (object == null) {
            object = "splashManager";
            Intrinsics.z((String)object);
            object2 = null;
        } else {
            object2 = object;
        }
        object3 = this.d;
        AbsAdBidding.R0((AbsAdBidding)object2, (Activity)object3, biddingIntermediateMaterialBean, false, 4, null);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.m(biddingIntermediateMaterialBean);
        this.d.finish();
    }
}

