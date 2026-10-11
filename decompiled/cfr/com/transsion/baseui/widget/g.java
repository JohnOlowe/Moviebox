/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import com.transsion.baseui.widget.NewcomerGuideView;

public final class g
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ GradientDrawable a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ViewGroup.LayoutParams d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ NewcomerGuideView i;

    public /* synthetic */ g(GradientDrawable gradientDrawable, int n8, int n9, ViewGroup.LayoutParams layoutParams, int n10, int n11, int n12, int n13, NewcomerGuideView newcomerGuideView) {
        this.a = gradientDrawable;
        this.b = n8;
        this.c = n9;
        this.d = layoutParams;
        this.e = n10;
        this.f = n11;
        this.g = n12;
        this.h = n13;
        this.i = newcomerGuideView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        GradientDrawable gradientDrawable = this.a;
        int n8 = this.b;
        int n9 = this.c;
        ViewGroup.LayoutParams layoutParams = this.d;
        int n10 = this.e;
        int n11 = this.f;
        int n12 = this.g;
        int n13 = this.h;
        NewcomerGuideView newcomerGuideView = this.i;
        NewcomerGuideView.h(gradientDrawable, n8, n9, layoutParams, n10, n11, n12, n13, newcomerGuideView, valueAnimator);
    }
}

