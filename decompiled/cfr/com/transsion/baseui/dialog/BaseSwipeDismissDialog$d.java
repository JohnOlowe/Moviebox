/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import android.animation.Animator;
import android.view.View;

public final class BaseSwipeDismissDialog$d
implements Animator.AnimatorListener {
    final /* synthetic */ View a;

    public BaseSwipeDismissDialog$d(View view) {
        this.a = view;
    }

    public void onAnimationCancel(Animator animator2) {
    }

    public void onAnimationEnd(Animator animator2) {
        this.a.setTranslationY(0.0f);
    }

    public void onAnimationRepeat(Animator animator2) {
    }

    public void onAnimationStart(Animator animator2) {
    }
}

