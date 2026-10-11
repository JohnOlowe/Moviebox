/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.animation.Animator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import kotlin.jvm.internal.Intrinsics;

public final class NativeCardPageAdHelper$d
implements Animator.AnimatorListener {
    final /* synthetic */ AppCompatImageView a;
    final /* synthetic */ float b;
    final /* synthetic */ NativeCardPageAdHelper c;
    final /* synthetic */ FrameLayout d;

    NativeCardPageAdHelper$d(AppCompatImageView appCompatImageView, float f9, NativeCardPageAdHelper nativeCardPageAdHelper, FrameLayout frameLayout) {
        this.a = appCompatImageView;
        this.b = f9;
        this.c = nativeCardPageAdHelper;
        this.d = frameLayout;
    }

    public void onAnimationCancel(Animator animator2) {
        String string2 = "animation";
        Intrinsics.h(animator2, string2);
        animator2 = NativeCardPageAdHelper.f(this.c);
        if (animator2 != null) {
            animator2.removeAllListeners();
        }
    }

    public void onAnimationEnd(Animator object) {
        Object object2 = "animation";
        Intrinsics.h(object, (String)object2);
        object = NativeCardPageAdHelper.f(this.c);
        if (object != null) {
            ((Animator)object).removeAllListeners();
        }
        object = this.c;
        object2 = this.a;
        FrameLayout frameLayout = this.d;
        float f9 = this.b;
        NativeCardPageAdHelper.r((NativeCardPageAdHelper)object, (AppCompatImageView)object2, frameLayout, f9);
    }

    public void onAnimationRepeat(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationStart(Animator object) {
        Intrinsics.h(object, "animation");
        object = this.a;
        float f9 = this.b;
        ((View)object).setTranslationX(f9);
        this.a.setAlpha(0.1f);
    }
}

