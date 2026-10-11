package com.transsion.home.adapter.trending;

import android.widget.ImageView;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.mediation.ad.TMediaView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.R$id;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class BannerADDataHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final BannerADDataHelper f53774a = new BannerADDataHelper();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static int f53775b = 1;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static BiddingNativeManager f53776c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static Function2 f53777d;

    /* renamed from: e  reason: collision with root package name */
    private static NativeWrapperAdView f53778e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static boolean f53779f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static boolean f53780g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final a f53781h = new a();

    /* renamed from: i  reason: collision with root package name */
    public static final int f53782i = 8;

    /* compiled from: source */
    public static final class a extends di.a {
        a() {
        }

        public void i(TAdErrorCode tAdErrorCode) {
            String str;
            super.i(tAdErrorCode);
            a.C0299a aVar = lg.a.f27369a;
            if (tAdErrorCode != null) {
                str = tAdErrorCode.getErrorMessage();
            } else {
                str = null;
            }
            a.C0299a.f(aVar, "BannerADDataHelper", "--> onBiddingError() --> p0 = " + str, false, 4, (Object) null);
            Function2 a11 = BannerADDataHelper.f53777d;
            if (a11 != null) {
                a11.invoke((Object) null, Integer.valueOf(BannerADDataHelper.f53775b));
            }
            BannerADDataHelper.f53779f = false;
            BannerADDataHelper.f53780g = true;
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "BannerADDataHelper", "--> onBiddingLoad() --> " + biddingIntermediateMaterialBean, false, 4, (Object) null);
            Function2 a11 = BannerADDataHelper.f53777d;
            if (a11 != null) {
                a11.invoke(biddingIntermediateMaterialBean, Integer.valueOf(BannerADDataHelper.f53775b));
            }
            BannerADDataHelper.f53779f = false;
            BannerADDataHelper.f53780g = false;
        }

        public void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.n(biddingIntermediateMaterialBean);
            BannerADDataHelper.f53780g = true;
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            BannerADDataHelper.f53780g = true;
        }
    }

    private BannerADDataHelper() {
    }

    public final void i(NativeWrapperAdView nativeWrapperAdView, r rVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        f53778e = nativeWrapperAdView;
        if (nativeWrapperAdView != null) {
            nativeWrapperAdView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        if (nativeWrapperAdView != null) {
            nativeWrapperAdView.bindNativeView(f53776c, rVar, biddingIntermediateMaterialBean);
        }
    }

    public final void j() {
        BiddingNativeManager biddingNativeManager = f53776c;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        f53776c = null;
    }

    public final void k(Function2 function2) {
        if (!f53779f) {
            f53779f = true;
            f53777d = function2;
            j();
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new BannerADDataHelper$fetchData$1((Continuation<? super BannerADDataHelper$fetchData$1>) null), 3, (Object) null);
        }
    }

    public final void l() {
        TMediaView tMediaView;
        NativeWrapperAdView nativeWrapperAdView = f53778e;
        if (nativeWrapperAdView != null && (tMediaView = (TMediaView) nativeWrapperAdView.findViewById(R$id.ad_media)) != null) {
            tMediaView.performClick();
        }
    }

    public final boolean m() {
        return f53780g;
    }

    public final void n() {
        f53778e = null;
    }
}
