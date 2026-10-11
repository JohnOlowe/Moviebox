/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import android.animation.ValueAnimator;
import com.transsion.commercialization.task.wheel.LuckyWheelView;

public final class b
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ LuckyWheelView a;

    public /* synthetic */ b(LuckyWheelView luckyWheelView) {
        this.a = luckyWheelView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LuckyWheelView.b(this.a, valueAnimator);
    }
}

