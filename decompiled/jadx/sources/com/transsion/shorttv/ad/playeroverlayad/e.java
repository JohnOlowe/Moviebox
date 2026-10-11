package com.transsion.shorttv.ad.playeroverlayad;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f64939a;

    /* renamed from: b  reason: collision with root package name */
    private final n0 f64940b;

    /* renamed from: c  reason: collision with root package name */
    private final STCommonNativeAdHelper f64941c;

    /* renamed from: d  reason: collision with root package name */
    private ShortTvPlayerOverlayAdContainer f64942d;

    /* renamed from: e  reason: collision with root package name */
    private e7.e f64943e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Long f64944f;

    /* renamed from: g  reason: collision with root package name */
    private long f64945g;

    /* compiled from: source */
    public static final class a extends e7.e {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ e f64946f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ ShortTvPlayerOverlayAdContainer f64947g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ Function0 f64948h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(e eVar, ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer, Function0 function0, long j11) {
            super(j11, 1000);
            this.f64946f = eVar;
            this.f64947g = shortTvPlayerOverlayAdContainer;
            this.f64948h = function0;
        }

        public void e() {
            this.f64946f.o(this.f64948h);
        }

        public void f(long j11) {
            long ceil = (long) ((float) Math.ceil((double) (((float) j11) / 1000.0f)));
            this.f64946f.f64944f = Long.valueOf(ceil);
            TextView countdownView = this.f64947g.getCountdownView();
            if (countdownView != null) {
                countdownView.setText(ceil + "s");
            }
        }
    }

    public e(String str, n0 n0Var) {
        Intrinsics.h(str, "sceneId");
        Intrinsics.h(n0Var, "lifecycleScope");
        this.f64939a = str;
        this.f64940b = n0Var;
        STCommonNativeAdHelper sTCommonNativeAdHelper = new STCommonNativeAdHelper(str, n0Var);
        sTCommonNativeAdHelper.r("overlay");
        this.f64941c = sTCommonNativeAdHelper;
    }

    private final void g() {
        e7.e eVar = this.f64943e;
        if (eVar != null) {
            eVar.d();
        }
        this.f64943e = null;
    }

    /* access modifiers changed from: private */
    public static final void l(e eVar, Function0 function0, View view) {
        eVar.o(function0);
    }

    /* access modifiers changed from: private */
    public static final void m(ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer, e eVar) {
        NativeWrapperAdView nativeAdView = shortTvPlayerOverlayAdContainer.getNativeAdView();
        if (nativeAdView != null) {
            STCommonNativeAdHelper sTCommonNativeAdHelper = eVar.f64941c;
            Context a11 = com.cloud.sdk.commonutil.util.e.a();
            Intrinsics.g(a11, "getContext(...)");
            sTCommonNativeAdHelper.s(new f(a11), nativeAdView, new d(eVar));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit n(e eVar, boolean z10) {
        if (z10) {
            eVar.f64945g = System.currentTimeMillis();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void o(Function0 function0) {
        f();
        function0.invoke();
    }

    public final void f() {
        STCommonNativeAdHelper.n(this.f64941c, 0, 1, (Object) null);
        g();
        this.f64944f = null;
        ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer = this.f64942d;
        if (shortTvPlayerOverlayAdContainer != null) {
            shortTvPlayerOverlayAdContainer.removeAdView();
        }
        ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer2 = this.f64942d;
        if (shortTvPlayerOverlayAdContainer2 != null) {
            shortTvPlayerOverlayAdContainer2.setVisibility(8);
        }
        this.f64942d = null;
        this.f64945g = 0;
    }

    public final long h() {
        return this.f64945g;
    }

    public final void i(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f64941c.q(function1);
    }

    public final void j() {
        g();
        ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer = this.f64942d;
        if (shortTvPlayerOverlayAdContainer != null) {
            shortTvPlayerOverlayAdContainer.removeAdView();
        }
        ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer2 = this.f64942d;
        if (shortTvPlayerOverlayAdContainer2 != null) {
            shortTvPlayerOverlayAdContainer2.setVisibility(8);
        }
    }

    public final void k(ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer, Function0 function0) {
        Intrinsics.h(shortTvPlayerOverlayAdContainer, "adContainerView");
        Intrinsics.h(function0, "timerEndCallback");
        shortTvPlayerOverlayAdContainer.setVisibility(0);
        shortTvPlayerOverlayAdContainer.bringToFront();
        ImageView closeView = shortTvPlayerOverlayAdContainer.getCloseView();
        if (closeView != null) {
            closeView.setOnClickListener(new b(this, function0));
        }
        shortTvPlayerOverlayAdContainer.addAdView();
        shortTvPlayerOverlayAdContainer.post(new c(shortTvPlayerOverlayAdContainer, this));
        this.f64942d = shortTvPlayerOverlayAdContainer;
        g();
        Long l11 = this.f64944f;
        if (l11 == null) {
            l11 = Long.valueOf((long) com.transsion.ad.scene.a.f51559a.e("ShortTvPlayerOverlayScene"));
            if (l11.longValue() <= 0) {
                l11 = null;
            }
            if (l11 == null) {
                TextView countdownView = shortTvPlayerOverlayAdContainer.getCountdownView();
                if (countdownView != null) {
                    countdownView.setVisibility(8);
                    return;
                }
                return;
            }
        }
        long longValue = l11.longValue();
        TextView countdownView2 = shortTvPlayerOverlayAdContainer.getCountdownView();
        if (countdownView2 != null) {
            countdownView2.setVisibility(0);
        }
        a aVar = new a(this, shortTvPlayerOverlayAdContainer, function0, longValue * 1000);
        this.f64943e = aVar;
        aVar.g();
    }
}
