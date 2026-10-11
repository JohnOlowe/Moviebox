package com.transsion.baseui.widget.shimmer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.transsion.baseui.R$styleable;
import com.transsion.baseui.widget.shimmer.a;

/* compiled from: source */
public class ShimmerFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Paint f52877a = new Paint();

    /* renamed from: b  reason: collision with root package name */
    private final b f52878b = new b();

    /* renamed from: c  reason: collision with root package name */
    private boolean f52879c = true;

    public ShimmerFrameLayout(Context context) {
        super(context);
        a(context, (AttributeSet) null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        a.b bVar;
        setLayerType(1, (Paint) null);
        setWillNotDraw(false);
        this.f52878b.setCallback(this);
        if (attributeSet == null) {
            setShimmer(new a.C0670a().a());
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ShimmerFrameLayout, 0, 0);
        try {
            if (!obtainStyledAttributes.hasValue(R$styleable.ShimmerFrameLayout_shimmer_colored) || !obtainStyledAttributes.getBoolean(R$styleable.ShimmerFrameLayout_shimmer_colored, false)) {
                bVar = new a.C0670a();
            } else {
                bVar = new a.c();
            }
            setShimmer(bVar.c(obtainStyledAttributes).a());
            obtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f52879c) {
            this.f52878b.draw(canvas);
        }
    }

    public void hideShimmer() {
        stopShimmer();
        this.f52879c = false;
        invalidate();
    }

    public boolean isShimmerStarted() {
        return this.f52878b.a();
    }

    public boolean isShimmerVisible() {
        return this.f52879c;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f52879c && getVisibility() == 0) {
            this.f52878b.b();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopShimmer();
    }

    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        super.onLayout(z10, i11, i12, i13, i14);
        this.f52878b.setBounds(0, 0, getWidth(), getHeight());
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
        if (i11 != 0) {
            stopShimmer();
        } else if (this.f52879c && isAttachedToWindow()) {
            this.f52878b.b();
        }
    }

    public ShimmerFrameLayout setShimmer(@Nullable a aVar) {
        this.f52878b.d(aVar);
        if (aVar == null || !aVar.f52897o) {
            setLayerType(0, (Paint) null);
        } else {
            setLayerType(2, this.f52877a);
        }
        return this;
    }

    public void setShimmerListener(Animator.AnimatorListener animatorListener) {
        this.f52878b.e(animatorListener);
    }

    public void showShimmer(boolean z10) {
        this.f52879c = true;
        if (z10) {
            startShimmer();
        }
        invalidate();
    }

    public void startShimmer() {
        this.f52878b.f();
    }

    public void stopShimmer() {
        this.f52878b.h();
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f52878b) {
            return true;
        }
        return false;
    }

    public void startShimmer(int i11, AnimatorListenerAdapter animatorListenerAdapter) {
        this.f52878b.g(i11, animatorListenerAdapter);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a(context, attributeSet);
    }

    @TargetApi(21)
    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        a(context, attributeSet);
    }
}
