package com.transsion.postdetail.layer.local;

import android.animation.Animator;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.tencent.mmkv.MMKV;
import com.transsion.postdetail.ui.view.VideoDoubleClickBackgroundView;
import ho.c;
import ho.j;
import ho.l;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class q1 implements Animator.AnimatorListener {

    /* renamed from: b  reason: collision with root package name */
    public static final a f57988b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final Lazy f57989c = LazyKt.b(new k1());

    /* renamed from: a  reason: collision with root package name */
    private final c f57990a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public static final Unit g(View view) {
            q1.f57988b.l(view);
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final void h(View view, Function0 function0, View view2) {
            q1.f57988b.l(view);
            view.removeCallbacks(new o1(function0));
        }

        /* access modifiers changed from: private */
        public static final void i(Function0 function0) {
            function0.invoke();
        }

        /* access modifiers changed from: private */
        public static final void j(Function0 function0) {
            function0.invoke();
        }

        private final void l(View view) {
            ViewPropertyAnimator animate = view.animate();
            animate.setDuration(300);
            animate.alpha(0.0f);
            animate.withEndAction(new p1(view)).start();
        }

        /* access modifiers changed from: private */
        public static final void m(View view) {
            jg.c.g(view);
        }

        public final void f(j jVar) {
            ViewParent viewParent;
            View inflate;
            l lVar;
            ViewStub viewStub;
            if (!k().getBoolean("video_show_guide", false)) {
                if (jVar == null || (lVar = jVar.f61786i) == null || (viewStub = lVar.f61844p) == null) {
                    viewParent = null;
                } else {
                    viewParent = viewStub.getParent();
                }
                if (viewParent != null && (inflate = jVar.f61786i.f61844p.inflate()) != null) {
                    q1.f57988b.k().putBoolean("video_show_guide", true);
                    l1 l1Var = new l1(inflate);
                    inflate.setOnClickListener(new m1(inflate, l1Var));
                    inflate.postDelayed(new n1(l1Var), 3000);
                }
            }
        }

        public final MMKV k() {
            return (MMKV) q1.f57989c.getValue();
        }

        private a() {
        }
    }

    public q1(c cVar) {
        Intrinsics.h(cVar, "bind");
        this.f57990a = cVar;
        cVar.f61730b.addAnimatorListener(this);
        cVar.f61731c.addAnimatorListener(this);
    }

    private final void c() {
        c cVar = this.f57990a;
        VideoDoubleClickBackgroundView videoDoubleClickBackgroundView = cVar.f61734f;
        Intrinsics.g(videoDoubleClickBackgroundView, "vDoubleClick");
        jg.c.g(videoDoubleClickBackgroundView);
        AppCompatTextView appCompatTextView = cVar.f61732d;
        Intrinsics.g(appCompatTextView, "tvDoubleClickLeft");
        jg.c.g(appCompatTextView);
        AppCompatTextView appCompatTextView2 = cVar.f61733e;
        Intrinsics.g(appCompatTextView2, "tvDoubleClickRight");
        jg.c.g(appCompatTextView2);
        LottieAnimationView lottieAnimationView = cVar.f61730b;
        Intrinsics.g(lottieAnimationView, "lottieDoubleClickLeft");
        jg.c.g(lottieAnimationView);
        LottieAnimationView lottieAnimationView2 = cVar.f61731c;
        Intrinsics.g(lottieAnimationView2, "lottieDoubleClickRight");
        jg.c.g(lottieAnimationView2);
        cVar.f61730b.pauseAnimation();
        cVar.f61731c.pauseAnimation();
        ConstraintLayout b11 = cVar.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        jg.c.g(b11);
    }

    /* access modifiers changed from: private */
    public static final MMKV d() {
        MMKV I = MMKV.I("kv_video_double");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final void e(boolean z10) {
        boolean z11;
        c cVar = this.f57990a;
        VideoDoubleClickBackgroundView videoDoubleClickBackgroundView = cVar.f61734f;
        Intrinsics.g(videoDoubleClickBackgroundView, "vDoubleClick");
        jg.c.k(videoDoubleClickBackgroundView);
        boolean f11 = jg.c.f();
        if (f11) {
            z11 = z10;
        } else if (!z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        cVar.f61734f.setLeftStyle(z11);
        if (z10) {
            if (f11) {
                cVar.f61731c.setScaleX(-1.0f);
            }
            AppCompatTextView appCompatTextView = cVar.f61733e;
            Intrinsics.g(appCompatTextView, "tvDoubleClickRight");
            jg.c.k(appCompatTextView);
            LottieAnimationView lottieAnimationView = cVar.f61731c;
            Intrinsics.g(lottieAnimationView, "lottieDoubleClickRight");
            jg.c.k(lottieAnimationView);
            cVar.f61731c.playAnimation();
        } else {
            if (f11) {
                cVar.f61730b.setScaleX(-1.0f);
            }
            AppCompatTextView appCompatTextView2 = cVar.f61732d;
            Intrinsics.g(appCompatTextView2, "tvDoubleClickLeft");
            jg.c.k(appCompatTextView2);
            LottieAnimationView lottieAnimationView2 = cVar.f61730b;
            Intrinsics.g(lottieAnimationView2, "lottieDoubleClickLeft");
            jg.c.k(lottieAnimationView2);
            cVar.f61730b.playAnimation();
        }
        ConstraintLayout b11 = cVar.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        jg.c.k(b11);
    }

    public void onAnimationCancel(Animator animator) {
        Intrinsics.h(animator, "animation");
        c();
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.h(animator, "animation");
        c();
    }

    public void onAnimationRepeat(Animator animator) {
        Intrinsics.h(animator, "animation");
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.h(animator, "animation");
    }
}
