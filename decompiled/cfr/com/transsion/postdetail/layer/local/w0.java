/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.animation.Animator;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.tencent.mmkv.MMKV;
import com.transsion.postdetail.layer.local.v0;
import com.transsion.postdetail.layer.local.w0$a;
import com.transsion.postdetail.ui.view.VideoDoubleClickBackgroundView;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import so.a0;

public final class w0
implements Animator.AnimatorListener {
    public static final w0$a b;
    private static final Lazy c;
    private final a0 a;

    static {
        Object object = new w0$a(null);
        b = object;
        object = new v0();
        c = LazyKt.b((Function0)object);
    }

    public w0(a0 a02) {
        Intrinsics.h(a02, "bind");
        this.a = a02;
        a02.b.addAnimatorListener(this);
        a02.c.addAnimatorListener(this);
    }

    public static /* synthetic */ MMKV a() {
        return w0.c();
    }

    private final void b() {
        Object object = this.a;
        View view = ((a0)object).f;
        Intrinsics.g(view, "vDoubleClick");
        jg.c.g(view);
        view = ((a0)object).d;
        Intrinsics.g(view, "tvDoubleClickLeft");
        jg.c.g(view);
        view = ((a0)object).e;
        Intrinsics.g(view, "tvDoubleClickRight");
        jg.c.g(view);
        view = ((a0)object).b;
        Intrinsics.g(view, "lottieDoubleClickLeft");
        jg.c.g(view);
        view = ((a0)object).c;
        Intrinsics.g(view, "lottieDoubleClickRight");
        jg.c.g(view);
        ((a0)object).b.pauseAnimation();
        ((a0)object).c.pauseAnimation();
        object = ((a0)object).b();
        Intrinsics.g(object, "getRoot(...)");
        jg.c.g((View)object);
    }

    private static final MMKV c() {
        MMKV mMKV = MMKV.I("kv_video_double");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final void d(boolean bl) {
        View view;
        a0 a02 = this.a;
        Object object = a02.f;
        String string2 = "vDoubleClick";
        Intrinsics.g(object, string2);
        jg.c.k((View)object);
        object = a02.f;
        boolean bl2 = bl ^ true;
        ((VideoDoubleClickBackgroundView)object).setLeftStyle(bl2);
        if (bl) {
            view = a02.e;
            Intrinsics.g(view, "tvDoubleClickRight");
            jg.c.k(view);
            view = a02.c;
            object = "lottieDoubleClickRight";
            Intrinsics.g(view, (String)object);
            jg.c.k(view);
            view = a02.c;
            ((LottieAnimationView)view).playAnimation();
        } else {
            view = a02.d;
            Intrinsics.g(view, "tvDoubleClickLeft");
            jg.c.k(view);
            view = a02.b;
            object = "lottieDoubleClickLeft";
            Intrinsics.g(view, (String)object);
            jg.c.k(view);
            view = a02.b;
            ((LottieAnimationView)view).playAnimation();
        }
        view = a02.b();
        Intrinsics.g(view, "getRoot(...)");
        jg.c.k(view);
    }

    public void onAnimationCancel(Animator animator2) {
        Intrinsics.h(animator2, "animation");
        this.b();
    }

    public void onAnimationEnd(Animator animator2) {
        Intrinsics.h(animator2, "animation");
        this.b();
    }

    public void onAnimationRepeat(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationStart(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }
}

