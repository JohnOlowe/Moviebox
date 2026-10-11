/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import cz.a;
import cz.b;
import kotlin.jvm.internal.Intrinsics;

public final class LoginProgressBar
extends ProgressBar {
    private int a;
    private int b;
    private ValueAnimator c;
    private long d = 400L;

    public LoginProgressBar(Context context) {
        super(context);
    }

    public LoginProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LoginProgressBar(Context context, AttributeSet attributeSet, int n8) {
        super(context, attributeSet, n8);
    }

    public LoginProgressBar(Context context, AttributeSet attributeSet, int n8, int n9) {
        super(context, attributeSet, n8, n9);
    }

    public static /* synthetic */ void a(LoginProgressBar loginProgressBar, ValueAnimator valueAnimator) {
        LoginProgressBar.c(loginProgressBar, valueAnimator);
    }

    public static /* synthetic */ void b(LoginProgressBar loginProgressBar, ValueAnimator valueAnimator) {
        LoginProgressBar.d(loginProgressBar, valueAnimator);
    }

    private static final void c(LoginProgressBar loginProgressBar, ValueAnimator object) {
        Intrinsics.h(object, "it");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Int");
        int n8 = (Integer)object;
        loginProgressBar.setProgress(n8);
    }

    private static final void d(LoginProgressBar loginProgressBar, ValueAnimator object) {
        Intrinsics.h(object, "it");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Int");
        int n8 = (Integer)object;
        loginProgressBar.setProgress(n8);
    }

    public final int getEndProgress() {
        return this.b;
    }

    public final int getStartProgress() {
        return this.a;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void setEndProgress(int n8) {
        this.b = n8;
    }

    public final void setProgress(int n8, int n9) {
        this.a = n8;
        this.b = n9;
        this.setProgress(n8);
    }

    public final void setStartProgress(int n8) {
        this.a = n8;
    }

    public final void startProgressIncrease() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int n8 = this.a;
        this.setProgress(n8);
        n8 = this.a;
        int n9 = this.b;
        valueAnimator = ValueAnimator.ofInt(n8, n9);
        long l8 = this.d;
        valueAnimator.setDuration(l8);
        l8 = this.d;
        valueAnimator.setStartDelay(l8);
        b b9 = new b(this);
        valueAnimator.addUpdateListener(b9);
        this.c = valueAnimator;
        valueAnimator.start();
    }

    public final void startProgressReduce() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int n8 = this.b;
        this.setProgress(n8);
        n8 = this.b;
        int n9 = this.a;
        valueAnimator = ValueAnimator.ofInt(n8, n9);
        long l8 = this.d;
        valueAnimator.setDuration(l8);
        l8 = this.d;
        valueAnimator.setStartDelay(l8);
        a a9 = new a(this);
        valueAnimator.addUpdateListener(a9);
        this.c = valueAnimator;
        valueAnimator.start();
    }
}

