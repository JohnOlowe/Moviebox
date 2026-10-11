package com.transsion.wrapperad.h5;

import android.app.Activity;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.wrapperadapi.H5AdStateEnum;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class H5VideoAdProvider {

    /* renamed from: a  reason: collision with root package name */
    public static final H5VideoAdProvider f70275a = new H5VideoAdProvider();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static jy.a f70276b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static boolean f70277c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static BiddingVideoManager f70278d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final a f70279e = new a();

    /* compiled from: source */
    public static final class a extends di.a {
        a() {
        }

        public void i(TAdErrorCode tAdErrorCode) {
            String str;
            super.i(tAdErrorCode);
            jy.a b11 = H5VideoAdProvider.f70276b;
            if (b11 != null) {
                String value = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
                if (tAdErrorCode != null) {
                    str = tAdErrorCode.getErrorMessage();
                } else {
                    str = null;
                }
                b11.onAdStateCallback(value, str);
            }
            H5VideoAdProvider.f70275a.g();
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            BiddingVideoManager d11;
            super.j(biddingIntermediateMaterialBean);
            Activity b11 = com.blankj.utilcode.util.a.b();
            if (b11 != null && (d11 = H5VideoAdProvider.f70278d) != null) {
                AbsAdBidding.R0(d11, b11, biddingIntermediateMaterialBean, false, 4, (Object) null);
            }
        }

        public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.m(biddingIntermediateMaterialBean);
            if (H5VideoAdProvider.f70277c) {
                jy.a b11 = H5VideoAdProvider.f70276b;
                if (b11 != null) {
                    b11.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_REWARDED.getValue(), "展示成功且有奖励");
                }
            } else {
                jy.a b12 = H5VideoAdProvider.f70276b;
                if (b12 != null) {
                    b12.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue(), "展示成功无奖励");
                }
            }
            H5VideoAdProvider.f70275a.g();
        }

        public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.o(biddingIntermediateMaterialBean);
            H5VideoAdProvider.f70277c = true;
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            jy.a b11 = H5VideoAdProvider.f70276b;
            if (b11 != null) {
                b11.onAdStateCallback(H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue(), "展示失败");
            }
            H5VideoAdProvider.f70275a.g();
        }
    }

    private H5VideoAdProvider() {
    }

    /* access modifiers changed from: private */
    public final void g() {
        BiddingVideoManager biddingVideoManager = f70278d;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        f70278d = null;
    }

    public final void h(String str, jy.a aVar) {
        Intrinsics.h(aVar, "callback");
        if (f70278d == null) {
            f70278d = new BiddingVideoManager();
        }
        f70276b = aVar;
        f70277c = false;
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new H5VideoAdProvider$h5OpenAd$1(str, (Continuation<? super H5VideoAdProvider$h5OpenAd$1>) null), 3, (Object) null);
    }
}
