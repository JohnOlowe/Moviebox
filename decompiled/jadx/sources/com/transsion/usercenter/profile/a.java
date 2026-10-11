package com.transsion.usercenter.profile;

import android.animation.ValueAnimator;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: source */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FixAppBarLayoutBehavior f69218a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f69219b;

    public /* synthetic */ a(FixAppBarLayoutBehavior fixAppBarLayoutBehavior, AppBarLayout appBarLayout) {
        this.f69218a = fixAppBarLayoutBehavior;
        this.f69219b = appBarLayout;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f69218a.I0(this.f69219b, valueAnimator);
    }
}
