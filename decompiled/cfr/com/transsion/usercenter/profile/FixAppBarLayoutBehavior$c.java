/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.animation.Animator;
import com.transsion.usercenter.profile.FixAppBarLayoutBehavior;

class FixAppBarLayoutBehavior$c
implements Animator.AnimatorListener {
    final /* synthetic */ FixAppBarLayoutBehavior a;

    FixAppBarLayoutBehavior$c(FixAppBarLayoutBehavior fixAppBarLayoutBehavior) {
        this.a = fixAppBarLayoutBehavior;
    }

    public void onAnimationCancel(Animator animator2) {
    }

    public void onAnimationEnd(Animator animator2) {
        FixAppBarLayoutBehavior.B0(this.a, false);
    }

    public void onAnimationRepeat(Animator animator2) {
    }

    public void onAnimationStart(Animator animator2) {
    }
}

