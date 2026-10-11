/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.transsion.commercialization.task.wheel.LuckyWheelView;
import kotlin.jvm.internal.Intrinsics;

public final class LuckyWheelView$d
extends AnimatorListenerAdapter {
    final /* synthetic */ LuckyWheelView a;

    LuckyWheelView$d(LuckyWheelView luckyWheelView) {
        this.a = luckyWheelView;
    }

    public void onAnimationEnd(Animator animator2) {
        Intrinsics.h(animator2, "animation");
        LuckyWheelView.access$startStableSpin(this.a);
    }
}

