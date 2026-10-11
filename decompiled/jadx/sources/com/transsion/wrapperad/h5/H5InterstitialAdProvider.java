package com.transsion.wrapperad.h5;

import android.app.Activity;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.wrapperadapi.H5AdStateEnum;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class H5InterstitialAdProvider {

    /* renamed from: a  reason: collision with root package name */
    public static final H5InterstitialAdProvider f70271a = new H5InterstitialAdProvider();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static jy.a f70272b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static BiddingInterstitialManager f70273c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final a f70274d = new a();

    /* compiled from: source */
    public static final class a extends di.a {
        a() {
        }

        public void i(TAdErrorCode tAdErrorCode) {
            String str;
            super.i(tAdErrorCode);
            jy.a b11 = H5InterstitialAdProvider.f70272b;
            if (b11 != null) {
                String value = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
                if (tAdErrorCode != null) {
                    str = tAdErrorCode.getErrorMessage();
                } else {
                    str = null;
                }
                b11.onAdStateCallback(value, str);
            }
            H5InterstitialAdProvider.f70271a.e();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            BiddingInterstitialManager d11;
            super.j(biddingIntermediateMaterialBean);
            Activity b11 = com.blankj.utilcode.util.a.b();
            if (b11 != null && (d11 = H5InterstitialAdProvider.f70273c) != null) {
                AbsAdBidding.R0(d11, b11, biddingIntermediateMaterialBean, false, 4, (Object) null);
            }
        }

        public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.m(biddingIntermediateMaterialBean);
            jy.a b11 = H5InterstitialAdProvider.f70272b;
            if (b11 != null) {
                b11.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_REWARDED.getValue(), "展示成功");
            }
            H5InterstitialAdProvider.f70271a.e();
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            jy.a b11 = H5InterstitialAdProvider.f70272b;
            if (b11 != null) {
                b11.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue(), "展示失败");
            }
            H5InterstitialAdProvider.f70271a.e();
        }
    }

    private H5InterstitialAdProvider() {
    }

    /* access modifiers changed from: private */
    public final void e() {
        BiddingInterstitialManager biddingInterstitialManager = f70273c;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        f70273c = null;
    }

    public final void f(String str, jy.a aVar) {
        Intrinsics.h(aVar, "callback");
        if (f70273c == null) {
            f70273c = new BiddingInterstitialManager();
        }
        f70272b = aVar;
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new H5InterstitialAdProvider$h5OpenAd$1(str, (Continuation<? super H5InterstitialAdProvider$h5OpenAd$1>) null), 3, (Object) null);
    }
}
