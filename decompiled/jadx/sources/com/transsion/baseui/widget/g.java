package com.transsion.baseui.widget;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;

/* compiled from: source */
public final /* synthetic */ class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GradientDrawable f52832a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f52833b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f52834c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f52835d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f52836e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f52837f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f52838g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f52839h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ NewcomerGuideView f52840i;

    public /* synthetic */ g(GradientDrawable gradientDrawable, int i11, int i12, ViewGroup.LayoutParams layoutParams, int i13, int i14, int i15, int i16, NewcomerGuideView newcomerGuideView) {
        this.f52832a = gradientDrawable;
        this.f52833b = i11;
        this.f52834c = i12;
        this.f52835d = layoutParams;
        this.f52836e = i13;
        this.f52837f = i14;
        this.f52838g = i15;
        this.f52839h = i16;
        this.f52840i = newcomerGuideView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NewcomerGuideView.k(this.f52832a, this.f52833b, this.f52834c, this.f52835d, this.f52836e, this.f52837f, this.f52838g, this.f52839h, this.f52840i, valueAnimator);
    }
}
