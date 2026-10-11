/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.shorttv.ad.AdLoadState;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper$videoListener$1$onBiddingError$1;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper$videoListener$1$onBiddingLoad$1;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdRewarded$1;
import di.a;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public final class STCommonVideoAdHelper$videoListener$1
extends a {
    final /* synthetic */ STCommonVideoAdHelper d;

    STCommonVideoAdHelper$videoListener$1(STCommonVideoAdHelper sTCommonVideoAdHelper) {
        this.d = sTCommonVideoAdHelper;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        Object object = this.d;
        Object object2 = AdLoadState.FAILED;
        STCommonVideoAdHelper.k((STCommonVideoAdHelper)object, object2);
        object = ur.a.a;
        object2 = this.d.r();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onBiddingError, error=");
        charSequence.append(tAdErrorCode);
        charSequence = charSequence.toString();
        Object object3 = STCommonVideoAdHelper.g(this.d);
        object3 = object3 != null ? ((AbsAdBidding)object3).getSceneId() : null;
        ((ur.a)object).d((String)object2, (String)charSequence, (String)object3);
        n0 n02 = STCommonVideoAdHelper.e(this.d);
        a2 a22 = y0.c();
        object = this.d;
        STCommonVideoAdHelper$videoListener$1$onBiddingError$1 sTCommonVideoAdHelper$videoListener$1$onBiddingError$1 = new STCommonVideoAdHelper$videoListener$1$onBiddingError$1((STCommonVideoAdHelper)object, tAdErrorCode, null);
        i.d(n02, a22, null, sTCommonVideoAdHelper$videoListener$1$onBiddingError$1, 2, null);
    }

    public void j(BiddingIntermediateMaterialBean object) {
        super.j((BiddingIntermediateMaterialBean)object);
        Object object2 = this.d;
        Object object3 = AdLoadState.SUCCEED;
        STCommonVideoAdHelper.k((STCommonVideoAdHelper)object2, object3);
        object2 = ur.a.a;
        object3 = this.d.r();
        Object object4 = STCommonVideoAdHelper.g(this.d);
        object4 = object4 != null ? ((AbsAdBidding)object4).getSceneId() : null;
        ((ur.a)object2).b((String)object3, "onBiddingLoad", (String)object4);
        STCommonVideoAdHelper.l(this.d, (BiddingIntermediateMaterialBean)object);
        n0 n02 = STCommonVideoAdHelper.e(this.d);
        a2 a22 = y0.c();
        object = this.d;
        STCommonVideoAdHelper$videoListener$1$onBiddingLoad$1 sTCommonVideoAdHelper$videoListener$1$onBiddingLoad$1 = new STCommonVideoAdHelper$videoListener$1$onBiddingLoad$1((STCommonVideoAdHelper)object, null);
        i.d(n02, a22, null, sTCommonVideoAdHelper$videoListener$1$onBiddingLoad$1, 2, null);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        object = this.d;
        Object object2 = AdLoadState.CLOSED;
        STCommonVideoAdHelper.k((STCommonVideoAdHelper)object, object2);
        object = ur.a.a;
        object2 = this.d.r();
        boolean bl = STCommonVideoAdHelper.h(this.d);
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("onBiddingWrapperAdClose, isRewarded=");
        ((StringBuilder)object3).append(bl);
        String string2 = ((StringBuilder)object3).toString();
        object3 = STCommonVideoAdHelper.g(this.d);
        object3 = object3 != null ? ((AbsAdBidding)object3).getSceneId() : null;
        ((ur.a)object).b((String)object2, string2, (String)object3);
        boolean bl2 = STCommonVideoAdHelper.h(this.d);
        n0 n02 = STCommonVideoAdHelper.e(this.d);
        a2 a22 = y0.c();
        object2 = this.d;
        STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1 sTCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1 = new STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1((STCommonVideoAdHelper)object2, bl2, null);
        i.d(n02, a22, null, sTCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1, 2, null);
    }

    public void o(BiddingIntermediateMaterialBean object) {
        super.o((BiddingIntermediateMaterialBean)object);
        object = ur.a.a;
        String string2 = this.d.r();
        Object object2 = STCommonVideoAdHelper.g(this.d);
        object2 = object2 != null ? ((AbsAdBidding)object2).getSceneId() : null;
        ((ur.a)object).b(string2, "onBiddingWrapperAdRewarded", (String)object2);
        STCommonVideoAdHelper.m(this.d, true);
        n0 n02 = STCommonVideoAdHelper.e(this.d);
        a2 a22 = y0.c();
        object = this.d;
        STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdRewarded$1 sTCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdRewarded$1 = new STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdRewarded$1((STCommonVideoAdHelper)object, null);
        i.d(n02, a22, null, sTCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdRewarded$1, 2, null);
    }
}

