package com.transsion.shorttv.base.widget.shimmer;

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
import com.transsion.shorttv.base.widget.shimmer.a;

/* compiled from: source */
public class ShimmerConstraintLayout extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Paint f65132a = new Paint();

    /* renamed from: b  reason: collision with root package name */
    private final b f65133b = new b();

    /* renamed from: c  reason: collision with root package name */
    private boolean f65134c = true;

    public ShimmerConstraintLayout(Context context) {
        super(context);
        init(context, (AttributeSet) null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        a.b bVar;
        setLayerType(1, (Paint) null);
        setWillNotDraw(false);
        this.f65133b.setCallback(this);
        if (attributeSet == null) {
            setShimmer(new a.C0745a().a());
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ShortTvShimmerConstraintLayout, 0, 0);
        try {
            if (!obtainStyledAttributes.hasValue(R$styleable.ShortTvShimmerConstraintLayout_short_tv_shimmer_colored) || !obtainStyledAttributes.getBoolean(R$styleable.ShortTvShimmerConstraintLayout_short_tv_shimmer_colored, false)) {
                bVar = new a.C0745a();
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
        if (this.f65134c) {
            this.f65133b.draw(canvas);
        }
    }

    public void hideShimmer() {
        stopShimmer();
        this.f65134c = false;
        invalidate();
    }

    public boolean isShimmerStarted() {
        return this.f65133b.a();
    }

    public boolean isShimmerVisible() {
        return this.f65134c;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f65134c && getVisibility() == 0) {
            this.f65133b.b();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopShimmer();
    }

    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        super.onLayout(z10, i11, i12, i13, i14);
        this.f65133b.setBounds(0, 0, getWidth(), getHeight());
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
        if (i11 != 0) {
            stopShimmer();
        } else if (this.f65134c && isAttachedToWindow()) {
            this.f65133b.b();
        }
    }

    public ShimmerConstraintLayout setShimmer(@Nullable a aVar) {
        this.f65133b.d(aVar);
        if (aVar == null || !aVar.f65155o) {
            setLayerType(0, (Paint) null);
        } else {
            setLayerType(2, this.f65132a);
        }
        return this;
    }

    public void setShimmerListener(Animator.AnimatorListener animatorListener) {
        this.f65133b.e(animatorListener);
    }

    public void showShimmer(boolean z10) {
        this.f65134c = true;
        if (z10) {
            startShimmer();
        }
        invalidate();
    }

    public void startShimmer() {
        this.f65133b.f();
    }

    public void stopShimmer() {
        this.f65133b.h();
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f65133b) {
            return true;
        }
        return false;
    }

    public void startShimmer(int i11, AnimatorListenerAdapter animatorListenerAdapter) {
        this.f65133b.g(i11, animatorListenerAdapter);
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
