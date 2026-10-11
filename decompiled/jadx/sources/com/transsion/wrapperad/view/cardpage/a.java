package com.transsion.wrapperad.view.cardpage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: source */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f70441a;

    public /* synthetic */ a(FrameLayout frameLayout) {
        this.f70441a = frameLayout;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NativeCardPageAdHelper.J(this.f70441a, valueAnimator);
    }
}
