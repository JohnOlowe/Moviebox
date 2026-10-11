package com.transsnet.login.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import cz.a;
import cz.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB-\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0016\u0010\u0014R\"\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/transsnet/login/widget/LoginProgressBar;", "Landroid/widget/ProgressBar;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "startProgress", "endProgress", "", "setProgress", "(II)V", "startProgressReduce", "()V", "startProgressIncrease", "onDetachedFromWindow", "a", "I", "getStartProgress", "()I", "setStartProgress", "(I)V", "b", "getEndProgress", "setEndProgress", "Landroid/animation/ValueAnimator;", "c", "Landroid/animation/ValueAnimator;", "valueAnimator", "", "d", "J", "time", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LoginProgressBar extends ProgressBar {

    /* renamed from: a  reason: collision with root package name */
    private int f72511a;

    /* renamed from: b  reason: collision with root package name */
    private int f72512b;

    /* renamed from: c  reason: collision with root package name */
    private ValueAnimator f72513c;

    /* renamed from: d  reason: collision with root package name */
    private long f72514d = 400;

    public LoginProgressBar(Context context) {
        super(context);
    }

    /* access modifiers changed from: private */
    public static final void c(LoginProgressBar loginProgressBar, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        loginProgressBar.setProgress(((Integer) animatedValue).intValue());
    }

    /* access modifiers changed from: private */
    public static final void d(LoginProgressBar loginProgressBar, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        loginProgressBar.setProgress(((Integer) animatedValue).intValue());
    }

    public final int getEndProgress() {
        return this.f72512b;
    }

    public final int getStartProgress() {
        return this.f72511a;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f72513c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void setEndProgress(int i11) {
        this.f72512b = i11;
    }

    public final void setProgress(int i11, int i12) {
        this.f72511a = i11;
        this.f72512b = i12;
        setProgress(i11);
    }

    public final void setStartProgress(int i11) {
        this.f72511a = i11;
    }

    public final void startProgressIncrease() {
        ValueAnimator valueAnimator = this.f72513c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        setProgress(this.f72511a);
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{this.f72511a, this.f72512b});
        ofInt.setDuration(this.f72514d);
        ofInt.setStartDelay(this.f72514d);
        ofInt.addUpdateListener(new b(this));
        this.f72513c = ofInt;
        ofInt.start();
    }

    public final void startProgressReduce() {
        ValueAnimator valueAnimator = this.f72513c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        setProgress(this.f72512b);
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{this.f72512b, this.f72511a});
        ofInt.setDuration(this.f72514d);
        ofInt.setStartDelay(this.f72514d);
        ofInt.addUpdateListener(new a(this));
        this.f72513c = ofInt;
        ofInt.start();
    }

    public LoginProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LoginProgressBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    public LoginProgressBar(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
    }
}
