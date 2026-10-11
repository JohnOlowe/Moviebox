package com.transsion.player.longvideo.helper;

import android.animation.Animator;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.tencent.mmkv.MMKV;
import com.transsion.postdetail.ui.view.VideoDoubleClickBackgroundView;
import ho.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class i implements Animator.AnimatorListener {

    /* renamed from: b  reason: collision with root package name */
    public static final a f56883b = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f56884c = LazyKt.b(new h());

    /* renamed from: a  reason: collision with root package name */
    private final c f56885a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public i(c cVar) {
        Intrinsics.h(cVar, "bind");
        this.f56885a = cVar;
        cVar.f61730b.addAnimatorListener(this);
        cVar.f61731c.addAnimatorListener(this);
    }

    private final void b() {
        c cVar = this.f56885a;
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
    public static final MMKV c() {
        MMKV I = MMKV.I("kv_video_double");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final void d(boolean z10) {
        boolean z11;
        c cVar = this.f56885a;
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
