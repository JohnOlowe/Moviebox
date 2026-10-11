/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.animation.Animator;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.tencent.mmkv.MMKV;
import com.transsion.postdetail.layer.local.k1;
import com.transsion.postdetail.layer.local.q1$a;
import com.transsion.postdetail.ui.view.VideoDoubleClickBackgroundView;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class q1
implements Animator.AnimatorListener {
    public static final q1$a b;
    private static final Lazy c;
    private final ho.c a;

    static {
        Object object = new q1$a(null);
        b = object;
        object = new k1();
        c = LazyKt.b((Function0)object);
    }

    public q1(ho.c c9) {
        Intrinsics.h(c9, "bind");
        this.a = c9;
        c9.b.addAnimatorListener(this);
        c9.c.addAnimatorListener(this);
    }

    public static /* synthetic */ MMKV a() {
        return q1.d();
    }

    public static final /* synthetic */ Lazy b() {
        return c;
    }

    private final void c() {
        Object object = this.a;
        View view = ((ho.c)object).f;
        Intrinsics.g(view, "vDoubleClick");
        jg.c.g(view);
        view = ((ho.c)object).d;
        Intrinsics.g(view, "tvDoubleClickLeft");
        jg.c.g(view);
        view = ((ho.c)object).e;
        Intrinsics.g(view, "tvDoubleClickRight");
        jg.c.g(view);
        view = ((ho.c)object).b;
        Intrinsics.g(view, "lottieDoubleClickLeft");
        jg.c.g(view);
        view = ((ho.c)object).c;
        Intrinsics.g(view, "lottieDoubleClickRight");
        jg.c.g(view);
        ((ho.c)object).b.pauseAnimation();
        ((ho.c)object).c.pauseAnimation();
        object = ((ho.c)object).b();
        Intrinsics.g(object, "getRoot(...)");
        jg.c.g((View)object);
    }

    private static final MMKV d() {
        MMKV mMKV = MMKV.I("kv_video_double");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final void e(boolean n8) {
        View view;
        float f9;
        int n9;
        ho.c c9 = this.a;
        Object object = c9.f;
        String string2 = "vDoubleClick";
        Intrinsics.g(object, string2);
        jg.c.k((View)object);
        boolean bl = jg.c.f();
        if (bl) {
            n9 = n8;
        } else if (n8 == 0) {
            n9 = 1;
            f9 = Float.MIN_VALUE;
        } else {
            n9 = 0;
            f9 = 0.0f;
            string2 = null;
        }
        VideoDoubleClickBackgroundView videoDoubleClickBackgroundView = c9.f;
        videoDoubleClickBackgroundView.setLeftStyle(n9 != 0);
        n9 = -1082130432;
        f9 = -1.0f;
        if (n8 != 0) {
            if (bl) {
                view = c9.c;
                view.setScaleX(f9);
            }
            view = c9.e;
            Intrinsics.g(view, "tvDoubleClickRight");
            jg.c.k(view);
            view = c9.c;
            object = "lottieDoubleClickRight";
            Intrinsics.g(view, (String)object);
            jg.c.k(view);
            view = c9.c;
            ((LottieAnimationView)view).playAnimation();
        } else {
            if (bl) {
                view = c9.b;
                view.setScaleX(f9);
            }
            view = c9.d;
            Intrinsics.g(view, "tvDoubleClickLeft");
            jg.c.k(view);
            view = c9.b;
            object = "lottieDoubleClickLeft";
            Intrinsics.g(view, (String)object);
            jg.c.k(view);
            view = c9.b;
            ((LottieAnimationView)view).playAnimation();
        }
        view = c9.b();
        Intrinsics.g(view, "getRoot(...)");
        jg.c.k(view);
    }

    public void onAnimationCancel(Animator animator2) {
        Intrinsics.h(animator2, "animation");
        this.c();
    }

    public void onAnimationEnd(Animator animator2) {
        Intrinsics.h(animator2, "animation");
        this.c();
    }

    public void onAnimationRepeat(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationStart(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }
}

