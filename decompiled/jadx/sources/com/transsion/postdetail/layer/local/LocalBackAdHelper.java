package com.transsion.postdetail.layer.local;

import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.strategy.d;
import di.a;
import ii.b;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class LocalBackAdHelper {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f57820a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final n0 f57821b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final Function0 f57822c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final Function0 f57823d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final boolean f57824e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public BiddingInterstitialManager f57825f;

    /* renamed from: g  reason: collision with root package name */
    private t1 f57826g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f57827h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f57828i;

    public LocalBackAdHelper(String str, n0 n0Var, Function0 function0, Function0 function02, boolean z10) {
        Intrinsics.h(str, "sceneId");
        Intrinsics.h(n0Var, "scope");
        Intrinsics.h(function0, "getActivity");
        Intrinsics.h(function02, "onFinish");
        this.f57820a = str;
        this.f57821b = n0Var;
        this.f57822c = function0;
        this.f57823d = function02;
        this.f57824e = z10;
    }

    /* access modifiers changed from: private */
    public final void m() {
        t1 t1Var = this.f57826g;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f57826g = null;
    }

    /* access modifiers changed from: private */
    public final a n() {
        return new LocalBackAdHelper$createListener$1(this);
    }

    /* access modifiers changed from: private */
    public final void p() {
        if (!this.f57827h) {
            this.f57827h = true;
            this.f57828i = false;
            BiddingInterstitialManager biddingInterstitialManager = this.f57825f;
            if (biddingInterstitialManager != null) {
                biddingInterstitialManager.V();
            }
            this.f57825f = null;
            b.f61994a.e(this.f57820a, false);
            this.f57823d.invoke();
        }
    }

    private final void s() {
        this.f57826g = k.d(this.f57821b, (CoroutineContext) null, (CoroutineStart) null, new LocalBackAdHelper$startTimeout$1(this, (Continuation<? super LocalBackAdHelper$startTimeout$1>) null), 3, (Object) null);
    }

    public final void o() {
        this.f57828i = false;
        m();
        BiddingInterstitialManager biddingInterstitialManager = this.f57825f;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        this.f57825f = null;
    }

    public final void q(String str) {
        BiddingInterstitialManager.f51323w.a(this.f57820a, d.f51589a.a(str));
        b.f61994a.h(this.f57820a);
    }

    public final void r(String str) {
        if (!this.f57828i) {
            this.f57827h = false;
            if (!b.f61994a.a(this.f57820a)) {
                this.f57823d.invoke();
                return;
            }
            this.f57828i = true;
            t1 unused = k.d(this.f57821b, (CoroutineContext) null, (CoroutineStart) null, new LocalBackAdHelper$show$1(this, str, (Continuation<? super LocalBackAdHelper$show$1>) null), 3, (Object) null);
            s();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LocalBackAdHelper(String str, n0 n0Var, Function0 function0, Function0 function02, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, n0Var, function0, function02, (i11 & 16) != 0 ? false : z10);
    }
}
