package com.transsion.postdetail.layer.local;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.ad.scene.b;
import com.transsion.postdetail.ui.view.AdCountDownView;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lg.a;

/* compiled from: source */
public final class i0 {

    /* renamed from: v  reason: collision with root package name */
    public static final a f57930v = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public static final Lazy f57931w = LazyKt.b(new d0());

    /* renamed from: a  reason: collision with root package name */
    private long f57932a;

    /* renamed from: b  reason: collision with root package name */
    private long f57933b;

    /* renamed from: c  reason: collision with root package name */
    private int f57934c;

    /* renamed from: d  reason: collision with root package name */
    private int f57935d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f57936e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f57937f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f57938g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f57939h;

    /* renamed from: i  reason: collision with root package name */
    private int f57940i;

    /* renamed from: j  reason: collision with root package name */
    private AdCountDownView f57941j;

    /* renamed from: k  reason: collision with root package name */
    private AppCompatImageView f57942k;

    /* renamed from: l  reason: collision with root package name */
    private Function1 f57943l;

    /* renamed from: m  reason: collision with root package name */
    private Function0 f57944m;

    /* renamed from: n  reason: collision with root package name */
    private int f57945n = 15;

    /* renamed from: o  reason: collision with root package name */
    private int f57946o = 15;

    /* renamed from: p  reason: collision with root package name */
    private long f57947p = 180000;

    /* renamed from: q  reason: collision with root package name */
    private int f57948q;

    /* renamed from: r  reason: collision with root package name */
    private Handler f57949r = new Handler(Looper.getMainLooper());

    /* renamed from: s  reason: collision with root package name */
    private int f57950s = 1;

    /* renamed from: t  reason: collision with root package name */
    private int f57951t = 1;

    /* renamed from: u  reason: collision with root package name */
    private final Runnable f57952u = new e0(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i0 a() {
            return (i0) i0.f57931w.getValue();
        }

        private a() {
        }
    }

    private final void h() {
        this.f57949r.postDelayed(this.f57952u, 1000);
    }

    /* access modifiers changed from: private */
    public static final void i(i0 i0Var) {
        int i11;
        int i12;
        if (i0Var.f57948q < 1) {
            i0Var.m();
            return;
        }
        if (i0Var.f57940i == 1) {
            i11 = i0Var.f57950s;
        } else {
            i11 = i0Var.f57951t;
        }
        if (b.f51560a.l() && i0Var.f57946o - i0Var.f57948q >= i11 && ((i12 = i0Var.f57940i) == 1 || i12 == 3)) {
            AppCompatImageView appCompatImageView = i0Var.f57942k;
            if (appCompatImageView != null) {
                c.k(appCompatImageView);
            }
            a.C0299a.f(lg.a.f27369a, "LocalVideoLandAdControl", "countdownRunnable, show adCloseView", false, 4, (Object) null);
        }
        AdCountDownView adCountDownView = i0Var.f57941j;
        if (adCountDownView != null) {
            int i13 = i0Var.f57948q;
            i0Var.f57948q = i13 - 1;
            adCountDownView.refreshCountDown(i13);
        }
        i0Var.h();
    }

    /* access modifiers changed from: private */
    public static final i0 j() {
        return new i0();
    }

    private final boolean l() {
        return this.f57936e;
    }

    private final void m() {
        a.C0299a aVar = lg.a.f27369a;
        int i11 = this.f57940i;
        a.C0299a.f(aVar, "LocalVideoLandAdControl", "onCountdownFinish, curAdType = " + i11, false, 4, (Object) null);
        int i12 = this.f57940i;
        if (i12 == 1) {
            this.f57934c = this.f57935d;
            Function0 function0 = this.f57944m;
            if (function0 != null) {
                function0.invoke();
            }
            AdCountDownView adCountDownView = this.f57941j;
            if (adCountDownView != null) {
                adCountDownView.setVisibility(8);
            }
            if (k()) {
                a.C0299a.f(aVar, "LocalVideoLandAdControl", "onCountdownFinish, start finish, show end", false, 4, (Object) null);
                g(this.f57940i);
                v(3, new f0());
            } else if (l()) {
                a.C0299a.f(aVar, "LocalVideoLandAdControl", "onCountdownFinish, start finish, show pause", false, 4, (Object) null);
                g(this.f57940i);
                v(2, new g0());
            } else {
                a.C0299a.f(aVar, "LocalVideoLandAdControl", "onCountdownFinish, start finish now", false, 4, (Object) null);
                Function1 function1 = this.f57943l;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(this.f57940i));
                }
            }
        } else if (i12 == 2) {
            a.C0299a.f(aVar, "LocalVideoLandAdControl", "onCountdownFinish, pause finish now", false, 4, (Object) null);
            Function1 function12 = this.f57943l;
            if (function12 != null) {
                function12.invoke(Integer.valueOf(this.f57940i));
            }
        } else if (i12 == 3) {
            this.f57937f = true;
            this.f57938g = false;
            AdCountDownView adCountDownView2 = this.f57941j;
            if (adCountDownView2 != null) {
                adCountDownView2.setVisibility(8);
            }
            if (l()) {
                a.C0299a.f(aVar, "LocalVideoLandAdControl", "onCountdownFinish, end finish , show pause", false, 4, (Object) null);
                g(this.f57940i);
                v(2, new h0());
                return;
            }
            a.C0299a.f(aVar, "LocalVideoLandAdControl", "onCountdownFinish, end finish now", false, 4, (Object) null);
            Function1 function13 = this.f57943l;
            if (function13 != null) {
                function13.invoke(Integer.valueOf(this.f57940i));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit n(int i11) {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o(int i11) {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p(int i11) {
        return Unit.f74408a;
    }

    private final void q(Function1 function1) {
        w(this.f57946o);
    }

    private final void r(Function1 function1) {
        AdCountDownView adCountDownView = this.f57941j;
        if (adCountDownView != null) {
            adCountDownView.refreshCountDown(-1);
        }
        AdCountDownView adCountDownView2 = this.f57941j;
        if (adCountDownView2 != null) {
            adCountDownView2.setVisibility(0);
        }
        a.C0299a.f(lg.a.f27369a, "LocalVideoLandAdControl", "onShowPauseAd", false, 4, (Object) null);
    }

    private final void s(Function1 function1) {
        a.C0299a.f(lg.a.f27369a, "LocalVideoLandAdControl", "onShowStartAd", false, 4, (Object) null);
        w(this.f57945n);
    }

    private final void u() {
        this.f57949r.removeCallbacksAndMessages(this.f57952u);
    }

    private final void w(int i11) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "LocalVideoLandAdControl", "startCountdown, countdownTime = " + i11, false, 4, (Object) null);
        this.f57948q = i11;
        AdCountDownView adCountDownView = this.f57941j;
        if (adCountDownView != null) {
            adCountDownView.setVisibility(0);
        }
        this.f57949r.post(this.f57952u);
    }

    public final void g(int i11) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "LocalVideoLandAdControl", "----closeLandAd, adType = " + i11, false, 4, (Object) null);
        this.f57940i = 0;
        u();
        AppCompatImageView appCompatImageView = this.f57942k;
        if (appCompatImageView != null) {
            c.g(appCompatImageView);
        }
    }

    public final boolean k() {
        if (this.f57937f || this.f57938g || this.f57932a - this.f57933b > this.f57947p) {
            return false;
        }
        if (!this.f57939h) {
            this.f57939h = true;
        }
        return true;
    }

    public final void t(long j11, long j12) {
        this.f57933b = j11;
        this.f57932a = j12;
    }

    public final void v(int i11, Function1 function1) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "LocalVideoLandAdControl", "----showLandAd, adType = " + i11, false, 4, (Object) null);
        this.f57940i = i11;
        if (i11 == 1) {
            s(function1);
        } else if (i11 == 2) {
            r(function1);
        } else if (i11 == 3) {
            q(function1);
        }
    }
}
