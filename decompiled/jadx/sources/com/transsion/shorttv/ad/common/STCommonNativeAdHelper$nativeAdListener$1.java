package com.transsion.shorttv.ad.common;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.ad.AdLoadState;
import di.a;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class STCommonNativeAdHelper$nativeAdListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ STCommonNativeAdHelper f64905d;

    STCommonNativeAdHelper$nativeAdListener$1(STCommonNativeAdHelper sTCommonNativeAdHelper) {
        this.f64905d = sTCommonNativeAdHelper;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        String str;
        super.i(tAdErrorCode);
        this.f64905d.f64903i = AdLoadState.FAILED;
        ur.a aVar = ur.a.f77324a;
        String o11 = this.f64905d.o();
        String str2 = "onBiddingError, error=" + tAdErrorCode;
        BiddingNativeManager d11 = this.f64905d.f64897c;
        if (d11 != null) {
            str = d11.getSceneId();
        } else {
            str = null;
        }
        aVar.d(o11, str2, str);
        t1 unused = k.d(this.f64905d.f64896b, y0.c(), (CoroutineStart) null, new STCommonNativeAdHelper$nativeAdListener$1$onBiddingError$1(this.f64905d, (Continuation<? super STCommonNativeAdHelper$nativeAdListener$1$onBiddingError$1>) null), 2, (Object) null);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        super.j(biddingIntermediateMaterialBean);
        this.f64905d.f64903i = AdLoadState.SUCCEED;
        ur.a aVar = ur.a.f77324a;
        String o11 = this.f64905d.o();
        BiddingNativeManager d11 = this.f64905d.f64897c;
        if (d11 != null) {
            str = d11.getSceneId();
        } else {
            str = null;
        }
        aVar.b(o11, "onBiddingLoad", str);
        this.f64905d.f64898d = biddingIntermediateMaterialBean;
        t1 unused = k.d(this.f64905d.f64896b, y0.c(), (CoroutineStart) null, new STCommonNativeAdHelper$nativeAdListener$1$onBiddingLoad$1(this.f64905d, (Continuation<? super STCommonNativeAdHelper$nativeAdListener$1$onBiddingLoad$1>) null), 2, (Object) null);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        super.m(biddingIntermediateMaterialBean);
        this.f64905d.f64903i = AdLoadState.CLOSED;
        ur.a aVar = ur.a.f77324a;
        String o11 = this.f64905d.o();
        BiddingNativeManager d11 = this.f64905d.f64897c;
        if (d11 != null) {
            str = d11.getSceneId();
        } else {
            str = null;
        }
        aVar.d(o11, "onBiddingWrapperAdClose", str);
        this.f64905d.m(4);
    }

    public void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        super.n(biddingIntermediateMaterialBean);
        ur.a aVar = ur.a.f77324a;
        String o11 = this.f64905d.o();
        BiddingNativeManager d11 = this.f64905d.f64897c;
        if (d11 != null) {
            str = d11.getSceneId();
        } else {
            str = null;
        }
        aVar.b(o11, "onBiddingWrapperAdDisplay", str);
        t1 unused = k.d(this.f64905d.f64896b, y0.c(), (CoroutineStart) null, new STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1(this.f64905d, (Continuation<? super STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1>) null), 2, (Object) null);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        super.p(biddingIntermediateMaterialBean);
        ur.a aVar = ur.a.f77324a;
        String o11 = this.f64905d.o();
        BiddingNativeManager d11 = this.f64905d.f64897c;
        if (d11 != null) {
            str = d11.getSceneId();
        } else {
            str = null;
        }
        aVar.d(o11, "onBiddingWrapperAdShowError", str);
        t1 unused = k.d(this.f64905d.f64896b, y0.c(), (CoroutineStart) null, new STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1(this.f64905d, (Continuation<? super STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1>) null), 2, (Object) null);
    }
}
