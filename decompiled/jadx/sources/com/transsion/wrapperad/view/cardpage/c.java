package com.transsion.wrapperad.view.cardpage;

import android.animation.ValueAnimator;
import androidx.appcompat.widget.AppCompatImageView;

/* compiled from: source */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f70445a;

    public /* synthetic */ c(AppCompatImageView appCompatImageView) {
        this.f70445a = appCompatImageView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NativeCardPageAdHelper.L(this.f70445a, valueAnimator);
    }
}
