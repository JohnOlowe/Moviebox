package com.transsion.subroom.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;
import com.cloud.hisavana.sdk.common.util.l0;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.ad.scene.d;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout;
import com.transsion.wrapperad.view.secondfloor.SecondFloorArcCoverView;
import ii.b;
import java.util.concurrent.CancellationException;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class SecondFloorHelper {
    private Function0 A;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public au.a f66755a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final long f66756b = 400;

    /* renamed from: c  reason: collision with root package name */
    private final long f66757c = 500;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final String f66758d = "TrendingTwoLevelloftScene";

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f66759e = LazyKt.b(new d0(this));

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f66760f = LazyKt.b(new e0(this));

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f66761g = LazyKt.b(new f0(this));
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public AnimatorSet f66762h;

    /* renamed from: i  reason: collision with root package name */
    private AnimatorSet f66763i;

    /* renamed from: j  reason: collision with root package name */
    private Function1 f66764j;

    /* renamed from: k  reason: collision with root package name */
    private String f66765k = CustomSwipeRefreshLayout.IDLE;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final n0 f66766l = o0.a(y0.c().plus(l2.b((t1) null, 1, (Object) null)));
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public t1 f66767m;

    /* renamed from: n  reason: collision with root package name */
    private t1 f66768n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public t1 f66769o;

    /* renamed from: p  reason: collision with root package name */
    private t1 f66770p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f66771q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f66772r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f66773s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f66774t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public boolean f66775u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public boolean f66776v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f66777w;

    /* renamed from: x  reason: collision with root package name */
    private final String f66778x = "show_guide";

    /* renamed from: y  reason: collision with root package name */
    private int f66779y;

    /* renamed from: z  reason: collision with root package name */
    private final Lazy f66780z = LazyKt.b(new g0(this));

    /* compiled from: source */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SecondFloorHelper f66781a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f66782b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f66783c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f66784d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f66785e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ boolean f66786f;

        a(SecondFloorHelper secondFloorHelper, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
            this.f66781a = secondFloorHelper;
            this.f66782b = z10;
            this.f66783c = z11;
            this.f66784d = z12;
            this.f66785e = z13;
            this.f66786f = z14;
        }

        public void onAnimationCancel(Animator animator) {
            Intrinsics.h(animator, "animation");
            super.onAnimationCancel(animator);
            this.f66781a.f66776v = false;
            this.f66781a.P(this.f66782b, this.f66783c, this.f66784d, this.f66785e, this.f66786f);
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
            super.onAnimationEnd(animator);
            this.f66781a.f66776v = false;
            this.f66781a.P(this.f66782b, this.f66783c, this.f66784d, this.f66785e, this.f66786f);
        }
    }

    public SecondFloorHelper(au.a aVar) {
        Intrinsics.h(aVar, "viewBinding");
        this.f66755a = aVar;
        this.f66755a.f64447k.setLoadCallback(new h0(this));
        this.f66755a.f64447k.setClickCallback(new i0(this));
    }

    /* access modifiers changed from: private */
    public static final float A(SecondFloorHelper secondFloorHelper) {
        return ((float) (secondFloorHelper.f66755a.getRoot().getContext().getResources().getDisplayMetrics().widthPixels * 9)) / 16.0f;
    }

    /* access modifiers changed from: private */
    public static final float B(SecondFloorHelper secondFloorHelper) {
        return ((float) ((secondFloorHelper.f66755a.getRoot().getContext().getResources().getDisplayMetrics().widthPixels * 9) / 16)) / 2.0f;
    }

    private final void C() {
        t1 t1Var = this.f66768n;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        t1 t1Var2 = this.f66769o;
        if (t1Var2 != null) {
            t1.a.b(t1Var2, (CancellationException) null, 1, (Object) null);
        }
        t1 t1Var3 = this.f66770p;
        if (t1Var3 != null) {
            t1.a.b(t1Var3, (CancellationException) null, 1, (Object) null);
        }
        t1 t1Var4 = this.f66767m;
        if (t1Var4 != null) {
            t1.a.b(t1Var4, (CancellationException) null, 1, (Object) null);
        }
        this.f66768n = null;
        this.f66769o = null;
        this.f66770p = null;
        this.f66767m = null;
    }

    /* access modifiers changed from: private */
    public final void E() {
        f0();
        d0(this, J(), true, false, false, true, false, 44, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void F() {
        f0();
        d0(this, K(), true, false, true, false, false, 52, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void G(boolean z10) {
        if (this.f66755a.f64440d.getTranslationY() <= 0.0f) {
            SecondFloorArcCoverView secondFloorArcCoverView = this.f66755a.f64438b;
            Intrinsics.g(secondFloorArcCoverView, "arcCover");
            c.g(secondFloorArcCoverView);
        } else if (!this.f66776v) {
            this.f66776v = true;
            f0();
            d0(this, 0.0f, true, true, false, false, z10, 24, (Object) null);
            this.f66755a.f64447k.idleTrigger();
        }
    }

    static /* synthetic */ void H(SecondFloorHelper secondFloorHelper, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        secondFloorHelper.G(z10);
    }

    private final void I() {
        f0();
        d0(this, J(), false, false, false, false, false, 62, (Object) null);
    }

    private final float J() {
        return ((Number) this.f66759e.getValue()).floatValue();
    }

    /* access modifiers changed from: private */
    public final float K() {
        return ((Number) this.f66760f.getValue()).floatValue();
    }

    private final int L() {
        return ((Number) this.f66780z.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public final long M() {
        return ((Number) this.f66761g.getValue()).longValue();
    }

    /* access modifiers changed from: private */
    public static final int O(SecondFloorHelper secondFloorHelper) {
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b(secondFloorHelper.f66758d);
        if (b11 == null || (jsonElement = b11.get("guideShowMax")) == null) {
            return 1;
        }
        return jsonElement.getAsInt();
    }

    /* access modifiers changed from: private */
    public final void P(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        if (z10) {
            this.f66755a.f64438b.setAlpha(0.0f);
            SecondFloorArcCoverView secondFloorArcCoverView = this.f66755a.f64438b;
            Intrinsics.g(secondFloorArcCoverView, "arcCover");
            c.g(secondFloorArcCoverView);
        }
        if (z11) {
            Y(CustomSwipeRefreshLayout.IDLE);
            b.f61994a.e(this.f66758d, this.f66775u);
            this.f66775u = false;
            if (z14) {
                W();
            } else if (this.f66774t) {
                this.f66755a.f64447k.resetAd();
                this.f66774t = false;
                V(this, false, true, 1, (Object) null);
            }
        }
        if (z12) {
            Y(CustomSwipeRefreshLayout.HOVER_HALF);
        }
        if (z13) {
            Y(CustomSwipeRefreshLayout.HOVER_FULL);
        }
        this.f66763i = null;
    }

    /* access modifiers changed from: private */
    public static final long R(SecondFloorHelper secondFloorHelper) {
        int e11 = com.transsion.ad.scene.a.f51559a.e(secondFloorHelper.f66758d);
        if (e11 > 0) {
            return ((long) e11) * 1000;
        }
        return 5000;
    }

    public static /* synthetic */ void V(SecondFloorHelper secondFloorHelper, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        secondFloorHelper.U(z10, z11);
    }

    private final void c0(float f11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        float f12;
        AnimatorSet animatorSet = this.f66763i;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f66755a.f64440d, "translationY", new float[]{f11});
        ofFloat.setDuration(this.f66756b);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        SecondFloorArcCoverView secondFloorArcCoverView = this.f66755a.f64438b;
        if (z10) {
            f12 = 0.0f;
        } else {
            f12 = 1.0f;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(secondFloorArcCoverView, "alpha", new float[]{f12});
        ofFloat2.setDuration(this.f66756b);
        ofFloat2.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f66755a.f64438b, "translationY", new float[]{f11});
        ofFloat3.setDuration(this.f66756b);
        ofFloat3.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(new Animator[]{ofFloat2, ofFloat3});
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(new Animator[]{ofFloat, animatorSet2});
        animatorSet3.addListener(new a(this, z10, z11, z12, z13, z14));
        this.f66763i = animatorSet3;
        animatorSet3.start();
    }

    static /* synthetic */ void d0(SecondFloorHelper secondFloorHelper, float f11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i11, Object obj) {
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19 = false;
        if ((i11 & 2) != 0) {
            z15 = false;
        } else {
            z15 = z10;
        }
        if ((i11 & 4) != 0) {
            z16 = false;
        } else {
            z16 = z11;
        }
        if ((i11 & 8) != 0) {
            z17 = false;
        } else {
            z17 = z12;
        }
        if ((i11 & 16) != 0) {
            z18 = false;
        } else {
            z18 = z13;
        }
        if ((i11 & 32) == 0) {
            z19 = z14;
        }
        secondFloorHelper.c0(f11, z15, z16, z17, z18, z19);
    }

    /* access modifiers changed from: private */
    public final void e0() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f66755a.f64440d, "translationY", new float[]{K()});
        ofFloat.setDuration(this.f66757c);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f66755a.f64438b, "translationY", new float[]{K()});
        ofFloat2.setDuration(this.f66757c);
        ofFloat2.setInterpolator(new DecelerateInterpolator());
        this.f66755a.f64438b.setAlpha(0.0f);
        SecondFloorArcCoverView secondFloorArcCoverView = this.f66755a.f64438b;
        Intrinsics.g(secondFloorArcCoverView, "arcCover");
        c.k(secondFloorArcCoverView);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f66755a.f64438b, "alpha", new float[]{1.0f});
        ofFloat3.setDuration(this.f66757c);
        ofFloat3.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofFloat2, ofFloat3});
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(new Animator[]{ofFloat, animatorSet});
        animatorSet2.addListener(new SecondFloorHelper$startGuideAnimation$1$1(this));
        this.f66762h = animatorSet2;
        animatorSet2.start();
    }

    private final void f0() {
        AnimatorSet animatorSet = this.f66762h;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f66762h = null;
        AnimatorSet animatorSet2 = this.f66763i;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.f66763i = null;
        C();
    }

    /* access modifiers changed from: private */
    public static final Unit g(SecondFloorHelper secondFloorHelper, boolean z10) {
        if (z10) {
            secondFloorHelper.b0();
        } else {
            b.d(b.f61994a, secondFloorHelper.f66758d, false, 2, (Object) null);
            if (secondFloorHelper.f66771q) {
                secondFloorHelper.W();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(SecondFloorHelper secondFloorHelper) {
        secondFloorHelper.f66777w = true;
        secondFloorHelper.Y(CustomSwipeRefreshLayout.IDLE);
        H(secondFloorHelper, false, 1, (Object) null);
        return Unit.f74408a;
    }

    public final void D() {
        b.f61994a.e(this.f66758d, false);
        this.f66775u = false;
        o0.d(this.f66766l, (CancellationException) null, 1, (Object) null);
        f0();
        this.f66755a.f64447k.destroy();
        this.A = null;
    }

    public final void N() {
        this.f66779y++;
        com.transsion.baselib.report.launch.b.f1681a.b().putInt(this.f66778x, this.f66779y);
    }

    public final boolean Q() {
        return this.f66755a.f64447k.hasAd();
    }

    public final boolean S() {
        int i11;
        boolean z10;
        if (T()) {
            i11 = 0;
        } else {
            i11 = com.transsion.baselib.report.launch.b.f1681a.b().getInt(this.f66778x, 0);
        }
        this.f66779y = i11;
        if (i11 < L()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            b.d(b.f61994a, this.f66758d, false, 2, (Object) null);
        }
        return z10;
    }

    public final boolean T() {
        boolean z10;
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        long j11 = bVar.b().getLong("zero_clock_timestamp_SecondFloorGuide", 0);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - j11 >= 86400000) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            bVar.b().putLong("zero_clock_timestamp_SecondFloorGuide", l0.c(currentTimeMillis));
        }
        return z10;
    }

    public final void U(boolean z10, boolean z11) {
        this.f66771q = z10;
        this.f66755a.f64447k.loadAd(z11);
    }

    public final void W() {
        Function0 function0;
        if (!this.f66777w && (function0 = this.A) != null) {
            function0.invoke();
            this.A = null;
        }
    }

    public final void X(String str, float f11, float f12) {
        Intrinsics.h(str, EventConstants.KEY_ACTION);
        switch (str.hashCode()) {
            case -1435393951:
                if (str.equals(CustomSwipeRefreshLayout.SECOND_FLOOR)) {
                    this.f66755a.f64447k.adClick();
                    this.f66774t = true;
                    this.f66770p = k.d(this.f66766l, (CoroutineContext) null, (CoroutineStart) null, new SecondFloorHelper$onAction$4(this, (Continuation<? super SecondFloorHelper$onAction$4>) null), 3, (Object) null);
                    return;
                }
                return;
            case -1294619603:
                if (str.equals(CustomSwipeRefreshLayout.IDLE_TRIGGER)) {
                    this.f66755a.f64438b.idleTrigger();
                    return;
                }
                return;
            case -659833836:
                if (str.equals(CustomSwipeRefreshLayout.REFRESH_TRIGGER)) {
                    this.f66755a.f64438b.refreshTrigger();
                    return;
                }
                return;
            case 2715:
                if (str.equals(CustomSwipeRefreshLayout.UP)) {
                    this.f66773s = false;
                    return;
                }
                return;
            case 2104482:
                if (str.equals(CustomSwipeRefreshLayout.DOWN)) {
                    f0();
                    return;
                }
                return;
            case 2242516:
                if (str.equals(CustomSwipeRefreshLayout.IDLE)) {
                    this.f66772r = true;
                    H(this, false, 1, (Object) null);
                    b.d(b.f61994a, this.f66758d, false, 2, (Object) null);
                    return;
                }
                return;
            case 2372561:
                if (str.equals(CustomSwipeRefreshLayout.MOVE)) {
                    if (!this.f66773s) {
                        b bVar = b.f61994a;
                        if (bVar.a(this.f66758d)) {
                            this.f66755a.f64447k.showAd();
                            b.g(bVar, this.f66758d, (Function0) null, 2, (Object) null);
                            this.f66775u = true;
                            this.f66773s = true;
                        }
                    }
                    this.f66755a.f64440d.setTranslationY(f11);
                    SecondFloorArcCoverView secondFloorArcCoverView = this.f66755a.f64438b;
                    secondFloorArcCoverView.setAbMode(CustomSwipeRefreshLayout.Companion.b());
                    secondFloorArcCoverView.setTranslationY(f11);
                    secondFloorArcCoverView.setAlpha(f12);
                    Intrinsics.e(secondFloorArcCoverView);
                    c.k(secondFloorArcCoverView);
                    return;
                }
                return;
            case 351156154:
                if (str.equals(CustomSwipeRefreshLayout.SECOND_FLOOR_TRIGGER)) {
                    this.f66755a.f64438b.secondFloorTrigger();
                    return;
                }
                return;
            case 784487378:
                if (str.equals(CustomSwipeRefreshLayout.HOVER_FULL)) {
                    this.f66768n = k.d(this.f66766l, (CoroutineContext) null, (CoroutineStart) null, new SecondFloorHelper$onAction$3(this, (Continuation<? super SecondFloorHelper$onAction$3>) null), 3, (Object) null);
                    return;
                }
                return;
            case 784527734:
                if (str.equals(CustomSwipeRefreshLayout.HOVER_HALF)) {
                    this.f66768n = k.d(this.f66766l, (CoroutineContext) null, (CoroutineStart) null, new SecondFloorHelper$onAction$2(this, (Continuation<? super SecondFloorHelper$onAction$2>) null), 3, (Object) null);
                    return;
                }
                return;
            case 1803427515:
                if (str.equals(CustomSwipeRefreshLayout.REFRESH)) {
                    this.f66774t = true;
                    I();
                    this.f66755a.f64438b.refreshing();
                    this.f66755a.f64447k.refreshing();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void Y(String str) {
        Intrinsics.h(str, "state");
        this.f66765k = str;
        Function1 function1 = this.f66764j;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    public final void Z(Function0 function0) {
        this.A = function0;
    }

    public final void a0(Function1 function1) {
        this.f66764j = function1;
    }

    public final void b0() {
        if (this.f66771q) {
            if (!b.f61994a.a(this.f66758d)) {
                W();
                return;
            }
            t1 t1Var = this.f66767m;
            if (t1Var != null) {
                t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
            }
            this.f66767m = k.d(this.f66766l, (CoroutineContext) null, (CoroutineStart) null, new SecondFloorHelper$showGuide$1(this, (Continuation<? super SecondFloorHelper$showGuide$1>) null), 3, (Object) null);
        }
    }
}
