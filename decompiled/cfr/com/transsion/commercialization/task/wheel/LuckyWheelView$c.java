/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.transsion.commercialization.task.wheel.LuckyWheelView;
import com.transsion.commercialization.task.wheel.LuckyWheelView$IndicatorState;
import kotlin.jvm.internal.Intrinsics;

public final class LuckyWheelView$c
extends AnimatorListenerAdapter {
    final /* synthetic */ LuckyWheelView a;

    LuckyWheelView$c(LuckyWheelView luckyWheelView) {
        this.a = luckyWheelView;
    }

    public void onAnimationEnd(Animator object) {
        Intrinsics.h(object, "animation");
        LuckyWheelView.access$setIndicatorWorldAngle$p(this.a, 0.0f);
        LuckyWheelView.access$setCurrentAngularSpeed$p(this.a, 0.0f);
        object = this.a;
        LuckyWheelView$IndicatorState luckyWheelView$IndicatorState = LuckyWheelView$IndicatorState.IDLE;
        LuckyWheelView.access$setIndicatorState$p((LuckyWheelView)object, luckyWheelView$IndicatorState);
        this.a.invalidate();
    }
}

