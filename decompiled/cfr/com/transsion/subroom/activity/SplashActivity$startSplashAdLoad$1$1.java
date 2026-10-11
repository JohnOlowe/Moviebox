/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.startup.pref.consume.c;
import com.transsion.subroom.activity.SplashActivity;
import com.transsion.subroom.activity.SplashActivity$startSplashAdLoad$1$1$onBiddingError$1;
import com.transsion.subroom.activity.SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1;
import com.transsion.subroom.activity.SplashActivity$startSplashAdLoad$1$1$onBiddingWrapperAdShowError$1;
import di.a;
import kotlinx.coroutines.i;

public final class SplashActivity$startSplashAdLoad$1$1
extends a {
    final /* synthetic */ SplashActivity d;

    SplashActivity$startSplashAdLoad$1$1(SplashActivity splashActivity) {
        this.d = splashActivity;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.d);
        object = this.d;
        SplashActivity$startSplashAdLoad$1$1$onBiddingError$1 splashActivity$startSplashAdLoad$1$1$onBiddingError$1 = new SplashActivity$startSplashAdLoad$1$1$onBiddingError$1((SplashActivity)object, null);
        i.d(lifecycleCoroutineScope, null, null, splashActivity$startSplashAdLoad$1$1$onBiddingError$1, 3, null);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.d);
        SplashActivity splashActivity = this.d;
        SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1 splashActivity$startSplashAdLoad$1$1$onBiddingLoad$1 = new SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1(splashActivity, biddingIntermediateMaterialBean, null);
        i.d(lifecycleCoroutineScope, null, null, splashActivity$startSplashAdLoad$1$1$onBiddingLoad$1, 3, null);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        object = AppStartReport.a;
        AppStartDotState appStartDotState = new AppStartDotState("ad_end", 0L, 2, null);
        ((AppStartReport)object).f(appStartDotState);
        c.a.q();
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.d);
        object = this.d;
        SplashActivity$startSplashAdLoad$1$1$onBiddingWrapperAdShowError$1 splashActivity$startSplashAdLoad$1$1$onBiddingWrapperAdShowError$1 = new SplashActivity$startSplashAdLoad$1$1$onBiddingWrapperAdShowError$1((SplashActivity)object, null);
        i.d(lifecycleCoroutineScope, null, null, splashActivity$startSplashAdLoad$1$1$onBiddingWrapperAdShowError$1, 3, null);
    }
}

