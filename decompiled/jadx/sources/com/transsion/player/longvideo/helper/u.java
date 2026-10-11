package com.transsion.player.longvideo.helper;

import ak.k;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.miniutils.constant.TimeConstants;
import com.noober.background.view.BLLinearLayout;
import com.noober.background.view.BLTextView;
import com.transsion.baselib.report.launch.b;
import com.transsion.mb.config.manager.ConfigBean;
import ej.f;
import ho.e;
import ho.j;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import sm.f;

/* compiled from: source */
public final class u {

    /* renamed from: l  reason: collision with root package name */
    public static final a f56907l = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final j f56908a;

    /* renamed from: b  reason: collision with root package name */
    private final Function0 f56909b;

    /* renamed from: c  reason: collision with root package name */
    private b f56910c;

    /* renamed from: d  reason: collision with root package name */
    private e f56911d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f56912e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f56913f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f56914g;

    /* renamed from: h  reason: collision with root package name */
    private final Handler f56915h = new Handler(Looper.getMainLooper());

    /* renamed from: i  reason: collision with root package name */
    private final Handler f56916i = new Handler(Looper.getMainLooper());

    /* renamed from: j  reason: collision with root package name */
    private final Handler f56917j = new Handler(Looper.getMainLooper());

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f56918k = LazyKt.b(new o());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public u(j jVar, Function0 function0) {
        String value;
        Object obj;
        Intrinsics.h(jVar, "viewBinding");
        Intrinsics.h(function0, "continuePlaCallback");
        this.f56908a = jVar;
        this.f56909b = function0;
        ConfigBean d11 = f.d(f.f2508c.a(), "sa_data_operator_config", false, 2, (Object) null);
        if (!(d11 == null || (value = d11.getValue()) == null)) {
            try {
                Result.Companion companion = Result.Companion;
                this.f56910c = (b) o.d(value, b.class);
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
        }
        b bVar = this.f56910c;
        if (bVar != null) {
            ho.f fVar = this.f56908a.f61785h.f61821s;
            fVar.f61748e.setOnClickListener(new p(this));
            fVar.f61746c.setOnClickListener(new q(this));
            String l11 = bVar.l();
            if (l11 != null) {
                fVar.f61750g.setText(l11);
            }
            String k11 = bVar.k();
            if (k11 != null) {
                fVar.f61749f.setText(k11);
            }
            String a11 = bVar.a();
            if (a11 != null) {
                fVar.f61747d.setText(a11);
            }
            String b11 = bVar.b();
            if (b11 != null) {
                f.a aVar = ej.f.f61182a;
                Context context = fVar.f61745b.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b c11 = aVar.m(context).g(b11).m(dk.a.b(16)).c(dk.a.b(16));
                AppCompatImageView appCompatImageView = fVar.f61745b;
                Intrinsics.g(appCompatImageView, "ivMore");
                c11.d(appCompatImageView);
            }
            ho.f fVar2 = this.f56908a.f61786i.f61841m;
            fVar2.f61748e.setOnClickListener(new r(this));
            fVar2.f61746c.setOnClickListener(new s(this));
            String l12 = bVar.l();
            if (l12 != null) {
                fVar2.f61750g.setText(l12);
            }
            String k12 = bVar.k();
            if (k12 != null) {
                fVar2.f61749f.setText(k12);
            }
            String a12 = bVar.a();
            if (a12 != null) {
                fVar2.f61747d.setText(a12);
            }
            String b12 = bVar.b();
            if (b12 != null) {
                f.a aVar2 = ej.f.f61182a;
                Context context2 = fVar2.f61745b.getContext();
                Intrinsics.g(context2, "getContext(...)");
                f.b c12 = aVar2.m(context2).g(b12).m(dk.a.b(16)).c(dk.a.b(16));
                AppCompatImageView appCompatImageView2 = fVar2.f61745b;
                Intrinsics.g(appCompatImageView2, "ivMore");
                c12.d(appCompatImageView2);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final long A() {
        String value;
        Long x10;
        ConfigBean d11 = sm.f.d(sm.f.f2508c.a(), "sa_data_switch", false, 2, (Object) null);
        if (d11 == null || (value = d11.getValue()) == null || (x10 = StringsKt.x(value)) == null) {
            return 720;
        }
        return x10.longValue();
    }

    private final void B() {
        String str;
        String h11;
        t();
        a.C0299a aVar = lg.a.f27369a;
        b bVar = this.f56910c;
        if (bVar != null) {
            str = bVar.h();
        } else {
            str = null;
        }
        a.C0299a.f(aVar, "LongVodMobileData", "onOperatorClick link:" + str, false, 4, (Object) null);
        b bVar2 = this.f56910c;
        if (!(bVar2 == null || (h11 = bVar2.h()) == null)) {
            k.h(h11, (String) null, 1, (Object) null);
        }
        b.f1681a.b().putLong("key_video_operator_last_open_time", System.currentTimeMillis());
    }

    private final void F(boolean z10) {
        int i11;
        try {
            Result.Companion companion = Result.Companion;
            a.C0299a.f(lg.a.f27369a, "LongVodMobileData", "showOperatorLayout", false, 4, (Object) null);
            if (z10) {
                BLLinearLayout b11 = this.f56908a.f61785h.f61821s.getRoot();
                Intrinsics.g(b11, "getRoot(...)");
                c.k(b11);
            } else {
                BLLinearLayout b12 = this.f56908a.f61786i.f61841m.getRoot();
                Intrinsics.g(b12, "getRoot(...)");
                c.k(b12);
            }
            b bVar = this.f56910c;
            if (bVar != null) {
                i11 = bVar.j();
            } else {
                i11 = 10;
            }
            this.f56917j.removeCallbacksAndMessages((Object) null);
            Result.m1constructorimpl(Boolean.valueOf(this.f56917j.postDelayed(new t(this), ((long) i11) * 1000)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final void G(u uVar) {
        try {
            Result.Companion companion = Result.Companion;
            uVar.t();
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void k() {
        int i11;
        ConstraintLayout b11;
        e eVar = this.f56911d;
        if (eVar != null && (b11 = eVar.getRoot()) != null && b11.getVisibility() == 0) {
            a.C0299a.v(lg.a.f27369a, "LongVodMobileData", "checkFullscreenPageShowOperator, mobile ui show~~", false, 4, (Object) null);
        } else if (this.f56913f) {
            a.C0299a.v(lg.a.f27369a, "LongVodMobileData", "checkFullscreenPageShowOperator shown return", false, 4, (Object) null);
        } else if (!u()) {
            a.C0299a.v(lg.a.f27369a, "LongVodMobileData", "checkFullscreenPageShowOperator intercept--", false, 4, (Object) null);
        } else {
            this.f56913f = true;
            b bVar = this.f56910c;
            if (bVar != null) {
                i11 = bVar.d();
            } else {
                i11 = 3;
            }
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.v(aVar, "LongVodMobileData", "checkFullscreenPageShowOperator delay show:" + i11 + "s", false, 4, (Object) null);
            this.f56915h.postDelayed(new l(this), ((long) i11) * 1000);
        }
    }

    /* access modifiers changed from: private */
    public static final void l(u uVar) {
        uVar.F(true);
    }

    private final void m() {
        int i11;
        if (!this.f56914g) {
            if (this.f56912e) {
                a.C0299a.v(lg.a.f27369a, "LongVodMobileData", "checkMiddlePageShowOperator shown return", false, 4, (Object) null);
            } else if (!u()) {
                a.C0299a.v(lg.a.f27369a, "LongVodMobileData", "checkMiddlePageShowOperator config--", false, 4, (Object) null);
            } else {
                this.f56912e = true;
                b bVar = this.f56910c;
                if (bVar != null) {
                    i11 = bVar.i();
                } else {
                    i11 = 3;
                }
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.v(aVar, "LongVodMobileData", "checkMiddlePageShowOperator delay show:" + i11 + "s", false, 4, (Object) null);
                this.f56916i.postDelayed(new k(this), ((long) i11) * 1000);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void n(u uVar) {
        uVar.F(false);
    }

    private final void o() {
        if (this.f56914g) {
            k();
        } else {
            m();
        }
    }

    private final long p() {
        return ((Number) this.f56918k.getValue()).longValue();
    }

    /* access modifiers changed from: private */
    public static final void r(u uVar, View view) {
        a.C0299a.f(lg.a.f27369a, "LongVodMobileData", "click-- play with mobile data", false, 4, (Object) null);
        io.a.f62019a.c(true);
        uVar.f56909b.invoke();
        uVar.o();
    }

    /* access modifiers changed from: private */
    public static final void s(u uVar, View view) {
        a.C0299a.f(lg.a.f27369a, "LongVodMobileData", "click-- page openDeeplink", false, 4, (Object) null);
        uVar.B();
    }

    private final void t() {
        a.C0299a.f(lg.a.f27369a, "LongVodMobileData", "hideOperatorLayout", false, 4, (Object) null);
        BLLinearLayout b11 = this.f56908a.f61785h.f61821s.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        c.g(b11);
        BLLinearLayout b12 = this.f56908a.f61786i.f61841m.getRoot();
        Intrinsics.g(b12, "getRoot(...)");
        c.g(b12);
    }

    private final boolean u() {
        String str;
        int i11;
        b bVar = this.f56910c;
        boolean z10 = false;
        if (bVar != null) {
            if (bVar != null) {
                str = bVar.h();
            } else {
                str = null;
            }
            if (!(str == null || str.length() == 0)) {
                long currentTimeMillis = System.currentTimeMillis() - b.f1681a.b().getLong("key_video_operator_last_open_time", 0);
                b bVar2 = this.f56910c;
                if (bVar2 != null) {
                    i11 = bVar2.c();
                } else {
                    i11 = 0;
                }
                if (currentTimeMillis >= ((long) (i11 * TimeConstants.HOUR))) {
                    z10 = true;
                }
                lg.a.f27369a.c("LongVodMobileData", "isShowDataOperator time :" + z10, true);
                return z10;
            }
        }
        a.C0299a.f(lg.a.f27369a, "LongVodMobileData", "isShowDataOperator config is null", false, 4, (Object) null);
        return false;
    }

    /* access modifiers changed from: private */
    public static final void w(u uVar, View view) {
        uVar.t();
    }

    /* access modifiers changed from: private */
    public static final void x(u uVar, View view) {
        a.C0299a.f(lg.a.f27369a, "LongVodMobileData", "click-- float openDeeplink", false, 4, (Object) null);
        uVar.B();
    }

    /* access modifiers changed from: private */
    public static final void y(u uVar, View view) {
        uVar.t();
    }

    /* access modifiers changed from: private */
    public static final void z(u uVar, View view) {
        a.C0299a.f(lg.a.f27369a, "LongVodMobileData", "click-- float openDeeplink", false, 4, (Object) null);
        uVar.B();
    }

    public final void C(boolean z10) {
        this.f56914g = z10;
        t();
        if (z10) {
            this.f56916i.removeCallbacksAndMessages((Object) null);
            a.C0299a.v(lg.a.f27369a, "LongVodMobileData", "onScreenChange enter full", false, 4, (Object) null);
            k();
            return;
        }
        this.f56915h.removeCallbacksAndMessages((Object) null);
        a.C0299a.v(lg.a.f27369a, "LongVodMobileData", "onScreenChange exit full to middle page", false, 4, (Object) null);
        m();
    }

    public final void D() {
        a.C0299a.f(lg.a.f27369a, "LongVodMobileData", "onVideoStart", false, 4, (Object) null);
        o();
    }

    public final void E() {
        ConstraintLayout b11;
        e eVar = this.f56911d;
        if (eVar != null && (b11 = eVar.getRoot()) != null) {
            c.g(b11);
        }
    }

    public final void q() {
        BLTextView bLTextView;
        BLTextView bLTextView2;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        e eVar;
        AppCompatTextView appCompatTextView3;
        BLTextView bLTextView3;
        AppCompatTextView appCompatTextView4;
        ConstraintLayout b11;
        a.C0299a aVar = lg.a.f27369a;
        boolean z10 = true;
        aVar.c("LongVodMobileData", "onPrepare2PlayVideo, is mobile , pause video. show layout", true);
        if (this.f56911d == null) {
            this.f56911d = e.a(this.f56908a.f61800w.inflate());
        }
        b.f1681a.b().putLong("key_mobile_data_switch_time", System.currentTimeMillis());
        e eVar2 = this.f56911d;
        if (!(eVar2 == null || (b11 = eVar2.getRoot()) == null)) {
            c.k(b11);
        }
        e eVar3 = this.f56911d;
        if (eVar3 != null) {
            if (!(eVar3 == null || (appCompatTextView4 = eVar3.f61742d) == null)) {
                c.g(appCompatTextView4);
            }
            e eVar4 = this.f56911d;
            if (!(eVar4 == null || (bLTextView3 = eVar4.f61740b) == null)) {
                c.g(bLTextView3);
            }
            if (u()) {
                a.C0299a.f(aVar, "LongVodMobileData", "mobile data layout, show operator ui--------", false, 4, (Object) null);
                b bVar = this.f56910c;
                if (bVar != null) {
                    String g11 = bVar.g();
                    if (!(g11 == null || (eVar = this.f56911d) == null || (appCompatTextView3 = eVar.f61743e) == null)) {
                        appCompatTextView3.setText(g11);
                    }
                    String f11 = bVar.f();
                    if (f11 != null) {
                        e eVar5 = this.f56911d;
                        if (!(eVar5 == null || (appCompatTextView2 = eVar5.f61742d) == null)) {
                            appCompatTextView2.setText(f11);
                        }
                        e eVar6 = this.f56911d;
                        if (!(eVar6 == null || (appCompatTextView = eVar6.f61742d) == null)) {
                            c.k(appCompatTextView);
                        }
                    }
                    String e11 = bVar.e();
                    if (e11 != null) {
                        e eVar7 = this.f56911d;
                        if (!(eVar7 == null || (bLTextView2 = eVar7.f61740b) == null)) {
                            bLTextView2.setText(e11);
                        }
                        e eVar8 = this.f56911d;
                        if (!(eVar8 == null || (bLTextView = eVar8.f61740b) == null)) {
                            c.k(bLTextView);
                        }
                    }
                }
            }
            eVar3.f61741c.setOnClickListener(new m(this));
            BLTextView bLTextView4 = eVar3.f61740b;
            Intrinsics.g(bLTextView4, "longVdTvOperator");
            int i11 = 0;
            if (!u()) {
                z10 = false;
            }
            if (!z10) {
                i11 = 8;
            }
            bLTextView4.setVisibility(i11);
            eVar3.f61740b.setOnClickListener(new n(this));
        }
    }

    public final boolean v() {
        long j11 = (long) 60;
        if (System.currentTimeMillis() - b.f1681a.b().getLong("key_mobile_data_switch_time", 0) >= p() * j11 * j11 * ((long) 1000)) {
            return true;
        }
        return false;
    }
}
