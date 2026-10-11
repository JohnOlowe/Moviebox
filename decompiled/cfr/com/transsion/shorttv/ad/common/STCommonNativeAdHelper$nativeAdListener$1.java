/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.shorttv.ad.AdLoadState;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper$nativeAdListener$1$onBiddingError$1;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper$nativeAdListener$1$onBiddingLoad$1;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1;
import di.a;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public final class STCommonNativeAdHelper$nativeAdListener$1
extends a {
    final /* synthetic */ STCommonNativeAdHelper d;

    STCommonNativeAdHelper$nativeAdListener$1(STCommonNativeAdHelper sTCommonNativeAdHelper) {
        this.d = sTCommonNativeAdHelper;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        Object object2 = this.d;
        Object object3 = AdLoadState.FAILED;
        STCommonNativeAdHelper.h((STCommonNativeAdHelper)object2, object3);
        object2 = ur.a.a;
        object3 = this.d.o();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("onBiddingError, error=");
        ((StringBuilder)object4).append(object);
        object = ((StringBuilder)object4).toString();
        object4 = STCommonNativeAdHelper.d(this.d);
        object4 = object4 != null ? ((AbsAdBidding)object4).getSceneId() : null;
        ((ur.a)object2).d((String)object3, (String)object, (String)object4);
        n0 n02 = STCommonNativeAdHelper.e(this.d);
        a2 a22 = y0.c();
        object = this.d;
        STCommonNativeAdHelper$nativeAdListener$1$onBiddingError$1 sTCommonNativeAdHelper$nativeAdListener$1$onBiddingError$1 = new STCommonNativeAdHelper$nativeAdListener$1$onBiddingError$1((STCommonNativeAdHelper)object, null);
        i.d(n02, a22, null, sTCommonNativeAdHelper$nativeAdListener$1$onBiddingError$1, 2, null);
    }

    public void j(BiddingIntermediateMaterialBean object) {
        super.j((BiddingIntermediateMaterialBean)object);
        Object object2 = this.d;
        Object object3 = AdLoadState.SUCCEED;
        STCommonNativeAdHelper.h((STCommonNativeAdHelper)object2, object3);
        object2 = ur.a.a;
        object3 = this.d.o();
        Object object4 = STCommonNativeAdHelper.d(this.d);
        object4 = object4 != null ? ((AbsAdBidding)object4).getSceneId() : null;
        ((ur.a)object2).b((String)object3, "onBiddingLoad", (String)object4);
        STCommonNativeAdHelper.i(this.d, (BiddingIntermediateMaterialBean)object);
        n0 n02 = STCommonNativeAdHelper.e(this.d);
        a2 a22 = y0.c();
        object = this.d;
        STCommonNativeAdHelper$nativeAdListener$1$onBiddingLoad$1 sTCommonNativeAdHelper$nativeAdListener$1$onBiddingLoad$1 = new STCommonNativeAdHelper$nativeAdListener$1$onBiddingLoad$1((STCommonNativeAdHelper)object, null);
        i.d(n02, a22, null, sTCommonNativeAdHelper$nativeAdListener$1$onBiddingLoad$1, 2, null);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        object = this.d;
        Object object2 = AdLoadState.CLOSED;
        STCommonNativeAdHelper.h((STCommonNativeAdHelper)object, object2);
        object = ur.a.a;
        object2 = this.d.o();
        Object object3 = STCommonNativeAdHelper.d(this.d);
        object3 = object3 != null ? ((AbsAdBidding)object3).getSceneId() : null;
        ((ur.a)object).d((String)object2, "onBiddingWrapperAdClose", (String)object3);
        this.d.m(4);
    }

    public void n(BiddingIntermediateMaterialBean object) {
        super.n((BiddingIntermediateMaterialBean)object);
        object = ur.a.a;
        String string2 = this.d.o();
        Object object2 = STCommonNativeAdHelper.d(this.d);
        object2 = object2 != null ? ((AbsAdBidding)object2).getSceneId() : null;
        ((ur.a)object).b(string2, "onBiddingWrapperAdDisplay", (String)object2);
        n0 n02 = STCommonNativeAdHelper.e(this.d);
        a2 a22 = y0.c();
        object = this.d;
        STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1 sTCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1 = new STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1((STCommonNativeAdHelper)object, null);
        i.d(n02, a22, null, sTCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1, 2, null);
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        object = ur.a.a;
        String string2 = this.d.o();
        Object object2 = STCommonNativeAdHelper.d(this.d);
        object2 = object2 != null ? ((AbsAdBidding)object2).getSceneId() : null;
        ((ur.a)object).d(string2, "onBiddingWrapperAdShowError", (String)object2);
        n0 n02 = STCommonNativeAdHelper.e(this.d);
        a2 a22 = y0.c();
        object = this.d;
        STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1 sTCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1 = new STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1((STCommonNativeAdHelper)object, null);
        i.d(n02, a22, null, sTCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1, 2, null);
    }
}

