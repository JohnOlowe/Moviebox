package com.transsion.search_pugc.fragment.result.provider;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: source */
public final /* synthetic */ class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f64667a;

    public /* synthetic */ j(View view) {
        this.f64667a = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        k.F(this.f64667a, valueAnimator);
    }
}
