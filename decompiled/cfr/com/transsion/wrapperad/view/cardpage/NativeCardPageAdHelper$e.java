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

public final class NativeCardPageAdHelper$e
implements Animator.AnimatorListener {
    final /* synthetic */ AppCompatImageView a;
    final /* synthetic */ float b;
    final /* synthetic */ FrameLayout c;
    final /* synthetic */ NativeCardPageAdHelper d;

    NativeCardPageAdHelper$e(AppCompatImageView appCompatImageView, float f9, FrameLayout frameLayout, NativeCardPageAdHelper nativeCardPageAdHelper) {
        this.a = appCompatImageView;
        this.b = f9;
        this.c = frameLayout;
        this.d = nativeCardPageAdHelper;
    }

    public void onAnimationCancel(Animator animator2) {
        String string2 = "animation";
        Intrinsics.h(animator2, string2);
        animator2 = NativeCardPageAdHelper.h(this.d);
        if (animator2 != null) {
            animator2.removeAllListeners();
        }
        if ((animator2 = NativeCardPageAdHelper.n(this.d)) != null) {
            animator2.removeAllListeners();
        }
        if ((animator2 = NativeCardPageAdHelper.g(this.d)) != null) {
            animator2.removeAllListeners();
        }
    }

    public void onAnimationEnd(Animator object) {
        String string2 = "animation";
        Intrinsics.h(object, string2);
        object = this.c;
        int n8 = 8;
        ((View)object).setVisibility(n8);
        object = NativeCardPageAdHelper.h(this.d);
        if (object != null) {
            ((Animator)object).removeAllListeners();
        }
        NativeCardPageAdHelper.e(this.d);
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

