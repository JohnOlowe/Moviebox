package com.transsion.rewardscenter.task.ad;

import android.animation.ValueAnimator;

/* compiled from: source */
public final /* synthetic */ class f0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StageTaskProgressLayout f59942a;

    public /* synthetic */ f0(StageTaskProgressLayout stageTaskProgressLayout) {
        this.f59942a = stageTaskProgressLayout;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        StageTaskProgressLayout.k(this.f59942a, valueAnimator);
    }
}
