package com.transsion.shorttv.ad.common;

import android.app.Activity;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.shorttv.ad.AdLoadState;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ur.a;

/* compiled from: source */
public final class STCommonVideoAdHelper {

    /* renamed from: a  reason: collision with root package name */
    private final String f64906a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final n0 f64907b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public BiddingVideoManager f64908c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f64909d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Function3 f64910e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Function0 f64911f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public Function1 f64912g;

    /* renamed from: h  reason: collision with root package name */
    private String f64913h = "";
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public AdLoadState f64914i = AdLoadState.IDLE;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f64915j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final STCommonVideoAdHelper$videoListener$1 f64916k = new STCommonVideoAdHelper$videoListener$1(this);

    public STCommonVideoAdHelper(String str, n0 n0Var) {
        Intrinsics.h(str, "sceneId");
        Intrinsics.h(n0Var, "scope");
        this.f64906a = str;
        this.f64907b = n0Var;
    }

    public static /* synthetic */ void q(STCommonVideoAdHelper sTCommonVideoAdHelper, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        sTCommonVideoAdHelper.p(i11);
    }

    public final void p(int i11) {
        this.f64914i = AdLoadState.DESTROYED;
        try {
            Result.Companion companion = Result.Companion;
            if (this.f64908c != null) {
                if (i11 == 0) {
                    a.f77324a.b(this.f64913h, "trigger destroy", this.f64906a);
                } else if (i11 == 1) {
                    a.f77324a.b(this.f64913h, "trigger destroy when load error", this.f64906a);
                } else if (i11 == 3) {
                    a.f77324a.b(this.f64913h, "trigger destroy before load", this.f64906a);
                } else if (i11 != 4) {
                    a.f77324a.b(this.f64913h, "trigger destroy", this.f64906a);
                } else {
                    a.f77324a.b(this.f64913h, "trigger destroy when ad closed", this.f64906a);
                }
                BiddingVideoManager biddingVideoManager = this.f64908c;
                if (biddingVideoManager != null) {
                    biddingVideoManager.V();
                }
                this.f64908c = null;
            }
            this.f64909d = null;
            this.f64910e = null;
            this.f64911f = null;
            this.f64912g = null;
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public final String r() {
        return this.f64913h;
    }

    public final String s() {
        return this.f64906a;
    }

    public final void t(Function3 function3) {
        if (this.f64906a.length() == 0) {
            a.f77324a.d(this.f64913h, "trigger load ad error, sceneId is null", this.f64906a);
            return;
        }
        AdLoadState adLoadState = this.f64914i;
        if (adLoadState == AdLoadState.LOADING) {
            a.f77324a.d(this.f64913h, "trigger load ad error, current ad is loading", this.f64906a);
        } else if (adLoadState == AdLoadState.SUCCEED) {
            a.f77324a.d(this.f64913h, "trigger load ad error, current ad is already loaded succeed", this.f64906a);
        } else {
            t1 unused = k.d(this.f64907b, y0.c(), (CoroutineStart) null, new STCommonVideoAdHelper$loadAd$1(this, function3, (Continuation<? super STCommonVideoAdHelper$loadAd$1>) null), 2, (Object) null);
        }
    }

    public final void u(Activity activity, Function0 function0, Function1 function1) {
        Intrinsics.h(activity, "activity");
        if (this.f64908c == null || this.f64909d == null) {
            a.f77324a.d(this.f64913h, "trigger show ad error, videoManager or maxEcpmObject is null", this.f64906a);
        } else {
            t1 unused = k.d(this.f64907b, y0.c(), (CoroutineStart) null, new STCommonVideoAdHelper$showAd$1(this, function0, function1, activity, (Continuation<? super STCommonVideoAdHelper$showAd$1>) null), 2, (Object) null);
        }
    }
}
