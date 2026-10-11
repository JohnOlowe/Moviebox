package com.transsion.commercialization.task.wheel;

import android.animation.ValueAnimator;

/* compiled from: source */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LuckyWheelView f53169a;

    public /* synthetic */ c(LuckyWheelView luckyWheelView) {
        this.f53169a = luckyWheelView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LuckyWheelView.l(this.f53169a, valueAnimator);
    }
}
