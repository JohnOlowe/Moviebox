package com.transsion.shorttv.ad.common;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.shorttv.ad.AdLoadState;
import di.a;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class STCommonVideoAdHelper$videoListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ STCommonVideoAdHelper f64917d;

    STCommonVideoAdHelper$videoListener$1(STCommonVideoAdHelper sTCommonVideoAdHelper) {
        this.f64917d = sTCommonVideoAdHelper;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        String str;
        super.i(tAdErrorCode);
        this.f64917d.f64914i = AdLoadState.FAILED;
        ur.a aVar = ur.a.f77324a;
        String r11 = this.f64917d.r();
        String str2 = "onBiddingError, error=" + tAdErrorCode;
        BiddingVideoManager g11 = this.f64917d.f64908c;
        if (g11 != null) {
            str = g11.getSceneId();
        } else {
            str = null;
        }
        aVar.d(r11, str2, str);
        t1 unused = k.d(this.f64917d.f64907b, y0.c(), (CoroutineStart) null, new STCommonVideoAdHelper$videoListener$1$onBiddingError$1(this.f64917d, tAdErrorCode, (Continuation<? super STCommonVideoAdHelper$videoListener$1$onBiddingError$1>) null), 2, (Object) null);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        super.j(biddingIntermediateMaterialBean);
        this.f64917d.f64914i = AdLoadState.SUCCEED;
        ur.a aVar = ur.a.f77324a;
        String r11 = this.f64917d.r();
        BiddingVideoManager g11 = this.f64917d.f64908c;
        if (g11 != null) {
            str = g11.getSceneId();
        } else {
            str = null;
        }
        aVar.b(r11, "onBiddingLoad", str);
        this.f64917d.f64909d = biddingIntermediateMaterialBean;
        t1 unused = k.d(this.f64917d.f64907b, y0.c(), (CoroutineStart) null, new STCommonVideoAdHelper$videoListener$1$onBiddingLoad$1(this.f64917d, (Continuation<? super STCommonVideoAdHelper$videoListener$1$onBiddingLoad$1>) null), 2, (Object) null);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        super.m(biddingIntermediateMaterialBean);
        this.f64917d.f64914i = AdLoadState.CLOSED;
        ur.a aVar = ur.a.f77324a;
        String r11 = this.f64917d.r();
        String str2 = "onBiddingWrapperAdClose, isRewarded=" + this.f64917d.f64915j;
        BiddingVideoManager g11 = this.f64917d.f64908c;
        if (g11 != null) {
            str = g11.getSceneId();
        } else {
            str = null;
        }
        aVar.b(r11, str2, str);
        t1 unused = k.d(this.f64917d.f64907b, y0.c(), (CoroutineStart) null, new STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1(this.f64917d, this.f64917d.f64915j, (Continuation<? super STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1>) null), 2, (Object) null);
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        super.o(biddingIntermediateMaterialBean);
        ur.a aVar = ur.a.f77324a;
        String r11 = this.f64917d.r();
        BiddingVideoManager g11 = this.f64917d.f64908c;
        if (g11 != null) {
            str = g11.getSceneId();
        } else {
            str = null;
        }
        aVar.b(r11, "onBiddingWrapperAdRewarded", str);
        this.f64917d.f64915j = true;
        t1 unused = k.d(this.f64917d.f64907b, y0.c(), (CoroutineStart) null, new STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdRewarded$1(this.f64917d, (Continuation<? super STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdRewarded$1>) null), 2, (Object) null);
    }
}
