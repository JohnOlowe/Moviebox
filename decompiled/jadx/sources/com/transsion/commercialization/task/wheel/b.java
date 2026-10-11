package com.transsion.commercialization.task.wheel;

import android.animation.ValueAnimator;

/* compiled from: source */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LuckyWheelView f53168a;

    public /* synthetic */ b(LuckyWheelView luckyWheelView) {
        this.f53168a = luckyWheelView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LuckyWheelView.h(this.f53168a, valueAnimator);
    }
}
