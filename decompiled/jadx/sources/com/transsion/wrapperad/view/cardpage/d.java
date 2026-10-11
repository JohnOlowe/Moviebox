package com.transsion.wrapperad.view.cardpage;

import android.animation.ValueAnimator;
import androidx.appcompat.widget.AppCompatImageView;

/* compiled from: source */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f70446a;

    public /* synthetic */ d(AppCompatImageView appCompatImageView) {
        this.f70446a = appCompatImageView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NativeCardPageAdHelper.M(this.f70446a, valueAnimator);
    }
}
