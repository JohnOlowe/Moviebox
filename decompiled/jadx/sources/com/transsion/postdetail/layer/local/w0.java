package com.transsion.postdetail.layer.local;

import android.animation.Animator;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.tencent.mmkv.MMKV;
import com.transsion.postdetail.ui.view.VideoDoubleClickBackgroundView;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import so.a0;

/* compiled from: source */
public final class w0 implements Animator.AnimatorListener {

    /* renamed from: b  reason: collision with root package name */
    public static final a f58025b = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f58026c = LazyKt.b(new v0());

    /* renamed from: a  reason: collision with root package name */
    private final a0 f58027a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public w0(a0 a0Var) {
        Intrinsics.h(a0Var, "bind");
        this.f58027a = a0Var;
        a0Var.f63256b.addAnimatorListener(this);
        a0Var.f63257c.addAnimatorListener(this);
    }

    private final void b() {
        a0 a0Var = this.f58027a;
        VideoDoubleClickBackgroundView videoDoubleClickBackgroundView = a0Var.f63260f;
        Intrinsics.g(videoDoubleClickBackgroundView, "vDoubleClick");
        c.g(videoDoubleClickBackgroundView);
        AppCompatTextView appCompatTextView = a0Var.f63258d;
        Intrinsics.g(appCompatTextView, "tvDoubleClickLeft");
        c.g(appCompatTextView);
        AppCompatTextView appCompatTextView2 = a0Var.f63259e;
        Intrinsics.g(appCompatTextView2, "tvDoubleClickRight");
        c.g(appCompatTextView2);
        LottieAnimationView lottieAnimationView = a0Var.f63256b;
        Intrinsics.g(lottieAnimationView, "lottieDoubleClickLeft");
        c.g(lottieAnimationView);
        LottieAnimationView lottieAnimationView2 = a0Var.f63257c;
        Intrinsics.g(lottieAnimationView2, "lottieDoubleClickRight");
        c.g(lottieAnimationView2);
        a0Var.f63256b.pauseAnimation();
        a0Var.f63257c.pauseAnimation();
        ConstraintLayout b11 = a0Var.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        c.g(b11);
    }

    /* access modifiers changed from: private */
    public static final MMKV c() {
        MMKV I = MMKV.I("kv_video_double");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final void d(boolean z10) {
        a0 a0Var = this.f58027a;
        VideoDoubleClickBackgroundView videoDoubleClickBackgroundView = a0Var.f63260f;
        Intrinsics.g(videoDoubleClickBackgroundView, "vDoubleClick");
        c.k(videoDoubleClickBackgroundView);
        a0Var.f63260f.setLeftStyle(!z10);
        if (z10) {
            AppCompatTextView appCompatTextView = a0Var.f63259e;
            Intrinsics.g(appCompatTextView, "tvDoubleClickRight");
            c.k(appCompatTextView);
            LottieAnimationView lottieAnimationView = a0Var.f63257c;
            Intrinsics.g(lottieAnimationView, "lottieDoubleClickRight");
            c.k(lottieAnimationView);
            a0Var.f63257c.playAnimation();
        } else {
            AppCompatTextView appCompatTextView2 = a0Var.f63258d;
            Intrinsics.g(appCompatTextView2, "tvDoubleClickLeft");
            c.k(appCompatTextView2);
            LottieAnimationView lottieAnimationView2 = a0Var.f63256b;
            Intrinsics.g(lottieAnimationView2, "lottieDoubleClickLeft");
            c.k(lottieAnimationView2);
            a0Var.f63256b.playAnimation();
        }
        ConstraintLayout b11 = a0Var.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        c.k(b11);
    }

    public void onAnimationCancel(Animator animator) {
        Intrinsics.h(animator, "animation");
        b();
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.h(animator, "animation");
        b();
    }

    public void onAnimationRepeat(Animator animator) {
        Intrinsics.h(animator, "animation");
    }

    public void onAnimationStart(Animator animator) {
        Intrinsics.h(animator, "animation");
    }
}
