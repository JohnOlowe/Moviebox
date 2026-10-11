/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.animation.ValueAnimator;
import com.google.android.material.appbar.AppBarLayout;
import com.transsion.usercenter.profile.FixAppBarLayoutBehavior;

public final class a
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ FixAppBarLayoutBehavior a;
    public final /* synthetic */ AppBarLayout b;

    public /* synthetic */ a(FixAppBarLayoutBehavior fixAppBarLayoutBehavior, AppBarLayout appBarLayout) {
        this.a = fixAppBarLayoutBehavior;
        this.b = appBarLayout;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        FixAppBarLayoutBehavior fixAppBarLayoutBehavior = this.a;
        AppBarLayout appBarLayout = this.b;
        FixAppBarLayoutBehavior.z0(fixAppBarLayoutBehavior, appBarLayout, valueAnimator);
    }
}

