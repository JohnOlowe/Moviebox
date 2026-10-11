package com.transsion.photoview;

import android.animation.ValueAnimator;
import android.widget.ImageView;

/* compiled from: source */
public final /* synthetic */ class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f56790a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageView f56791b;

    public /* synthetic */ l(n nVar, ImageView imageView) {
        this.f56790a = nVar;
        this.f56791b = imageView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f56790a.i(this.f56791b, valueAnimator);
    }
}
