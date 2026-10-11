package com.transsion.shorttv.ad.common;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.ad.AdLoadState;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ur.a;

/* compiled from: source */
public final class STCommonNativeAdHelper {

    /* renamed from: a  reason: collision with root package name */
    private final String f64895a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final n0 f64896b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public BiddingNativeManager f64897c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f64898d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Function1 f64899e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Function1 f64900f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public WeakReference f64901g;

    /* renamed from: h  reason: collision with root package name */
    private String f64902h = "";
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public AdLoadState f64903i = AdLoadState.IDLE;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final STCommonNativeAdHelper$nativeAdListener$1 f64904j = new STCommonNativeAdHelper$nativeAdListener$1(this);

    public STCommonNativeAdHelper(String str, n0 n0Var) {
        Intrinsics.h(str, "sceneId");
        Intrinsics.h(n0Var, "scope");
        this.f64895a = str;
        this.f64896b = n0Var;
    }

    public static /* synthetic */ void n(STCommonNativeAdHelper sTCommonNativeAdHelper, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        sTCommonNativeAdHelper.m(i11);
    }

    public final void m(int i11) {
        this.f64903i = AdLoadState.DESTROYED;
        try {
            Result.Companion companion = Result.Companion;
            if (this.f64897c != null) {
                if (i11 == 0) {
                    a.f77324a.b(this.f64902h, "trigger destroy", this.f64895a);
                } else if (i11 == 1) {
                    a.f77324a.b(this.f64902h, "trigger destroy when load error", this.f64895a);
                } else if (i11 == 2) {
                    a.f77324a.b(this.f64902h, "trigger destroy when show error", this.f64895a);
                } else if (i11 == 3) {
                    a.f77324a.b(this.f64902h, "trigger destroy before load", this.f64895a);
                } else if (i11 != 4) {
                    a.f77324a.b(this.f64902h, "trigger destroy", this.f64895a);
                } else {
                    a.f77324a.b(this.f64902h, "trigger destroy when ad closed", this.f64895a);
                }
                BiddingNativeManager biddingNativeManager = this.f64897c;
                if (biddingNativeManager != null) {
                    biddingNativeManager.V();
                }
                this.f64897c = null;
            }
            this.f64898d = null;
            this.f64899e = null;
            this.f64900f = null;
            WeakReference weakReference = this.f64901g;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f64901g = null;
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public final String o() {
        return this.f64902h;
    }

    public final String p() {
        return this.f64895a;
    }

    public final void q(Function1 function1) {
        Intrinsics.h(function1, "callback");
        if (this.f64895a.length() == 0) {
            a.f77324a.d(this.f64902h, "trigger load ad error, sceneId is null", this.f64895a);
            return;
        }
        AdLoadState adLoadState = this.f64903i;
        if (adLoadState == AdLoadState.LOADING) {
            a.f77324a.d(this.f64902h, "trigger load ad error, current ad is loading", this.f64895a);
        } else if (adLoadState == AdLoadState.SUCCEED) {
            a.f77324a.d(this.f64902h, "trigger load ad error, current ad is already loaded succeed", this.f64895a);
        } else {
            t1 unused = k.d(this.f64896b, y0.c(), (CoroutineStart) null, new STCommonNativeAdHelper$loadAd$1(this, function1, (Continuation<? super STCommonNativeAdHelper$loadAd$1>) null), 2, (Object) null);
        }
    }

    public final void r(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f64902h = str;
    }

    public final void s(r rVar, NativeWrapperAdView nativeWrapperAdView, Function1 function1) {
        Intrinsics.h(rVar, "layoutProvider");
        Intrinsics.h(nativeWrapperAdView, "nativeAdView");
        if (this.f64897c == null || this.f64898d == null) {
            a.f77324a.d(this.f64902h, "trigger show ad error, nativeManager or maxEcpmObject is null", this.f64895a);
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        t1 unused = k.d(this.f64896b, y0.c(), (CoroutineStart) null, new STCommonNativeAdHelper$showAd$1(this, function1, nativeWrapperAdView, rVar, (Continuation<? super STCommonNativeAdHelper$showAd$1>) null), 2, (Object) null);
    }
}
