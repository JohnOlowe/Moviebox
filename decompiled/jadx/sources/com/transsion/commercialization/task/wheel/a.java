package com.transsion.commercialization.task.wheel;

import android.animation.ValueAnimator;

/* compiled from: source */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LuckyWheelView f53167a;

    public /* synthetic */ a(LuckyWheelView luckyWheelView) {
        this.f53167a = luckyWheelView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LuckyWheelView.n(this.f53167a, valueAnimator);
    }
}
