package com.transsion.search_pugc.fragment.result.provider;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: source */
public final /* synthetic */ class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f64684a;

    public /* synthetic */ r(View view) {
        this.f64684a = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        s.F(this.f64684a, valueAnimator);
    }
}
