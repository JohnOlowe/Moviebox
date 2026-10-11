package com.transsion.commercialization.task.wheel;

import android.animation.ValueAnimator;

/* compiled from: source */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LuckyWheelView f53170a;

    public /* synthetic */ d(LuckyWheelView luckyWheelView) {
        this.f53170a = luckyWheelView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LuckyWheelView.k(this.f53170a, valueAnimator);
    }
}
