package com.transsion.shorttv_pugc.base.widget.shimmer;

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
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv_pugc.base.widget.shimmer.a;

/* compiled from: source */
public class ShimmerConstraintLayout extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Paint f66113a = new Paint();

    /* renamed from: b  reason: collision with root package name */
    private final b f66114b = new b();

    /* renamed from: c  reason: collision with root package name */
    private boolean f66115c = true;

    public ShimmerConstraintLayout(Context context) {
        super(context);
        init(context, (AttributeSet) null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        a.b bVar;
        setLayerType(1, (Paint) null);
        setWillNotDraw(false);
        this.f66114b.setCallback(this);
        if (attributeSet == null) {
            setShimmer(new a.C0754a().a());
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ShortTvShimmerConstraintLayout, 0, 0);
        try {
            if (!obtainStyledAttributes.hasValue(R$styleable.ShortTvShimmerConstraintLayout_short_tv_shimmer_colored) || !obtainStyledAttributes.getBoolean(R$styleable.ShortTvShimmerConstraintLayout_short_tv_shimmer_colored, false)) {
                bVar = new a.C0754a();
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
        if (this.f66115c) {
            this.f66114b.draw(canvas);
        }
    }

    public void hideShimmer() {
        stopShimmer();
        this.f66115c = false;
        invalidate();
    }

    public boolean isShimmerStarted() {
        return this.f66114b.a();
    }

    public boolean isShimmerVisible() {
        return this.f66115c;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f66115c && getVisibility() == 0) {
            this.f66114b.b();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopShimmer();
    }

    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        super.onLayout(z10, i11, i12, i13, i14);
        this.f66114b.setBounds(0, 0, getWidth(), getHeight());
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
        if (i11 != 0) {
            stopShimmer();
        } else if (this.f66115c && isAttachedToWindow()) {
            this.f66114b.b();
        }
    }

    public ShimmerConstraintLayout setShimmer(@Nullable a aVar) {
        this.f66114b.d(aVar);
        if (aVar == null || !aVar.f66136o) {
            setLayerType(0, (Paint) null);
        } else {
            setLayerType(2, this.f66113a);
        }
        return this;
    }

    public void setShimmerListener(Animator.AnimatorListener animatorListener) {
        this.f66114b.e(animatorListener);
    }

    public void showShimmer(boolean z10) {
        this.f66115c = true;
        if (z10) {
            startShimmer();
        }
        invalidate();
    }

    public void startShimmer() {
        this.f66114b.f();
    }

    public void stopShimmer() {
        this.f66114b.h();
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f66114b) {
            return true;
        }
        return false;
    }

    public void startShimmer(int i11, AnimatorListenerAdapter animatorListenerAdapter) {
        this.f66114b.g(i11, animatorListenerAdapter);
    }

    public ShimmerConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public ShimmerConstraintLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        init(context, attributeSet);
    }

    @TargetApi(21)
    public ShimmerConstraintLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        init(context, attributeSet);
    }
}
