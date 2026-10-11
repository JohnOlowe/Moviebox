package com.transsion.shorttv.base.widget.shimmer;

import android.animation.Animator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv.base.widget.shimmer.a;

/* compiled from: source */
public class ShimmerLinearLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Paint f65138a = new Paint();

    /* renamed from: b  reason: collision with root package name */
    private final b f65139b = new b();

    /* renamed from: c  reason: collision with root package name */
    private boolean f65140c = true;

    public ShimmerLinearLayout(Context context) {
        super(context);
        a(context, (AttributeSet) null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        a.b bVar;
        setLayerType(1, (Paint) null);
        setWillNotDraw(false);
        this.f65139b.setCallback(this);
        if (attributeSet == null) {
            setShimmer(new a.C0745a().a());
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ShortTvShimmerFrameLayout, 0, 0);
        try {
            if (!obtainStyledAttributes.hasValue(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_colored) || !obtainStyledAttributes.getBoolean(R$styleable.ShortTvShimmerFrameLayout_short_tv_shimmer_colored, false)) {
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
        if (this.f65140c) {
            this.f65139b.draw(canvas);
        }
    }

    public void hideShimmer() {
        stopShimmer();
        this.f65140c = false;
        invalidate();
    }

    public boolean isShimmerStarted() {
        return this.f65139b.a();
    }

    public boolean isShimmerVisible() {
        return this.f65140c;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f65140c && getVisibility() == 0) {
            this.f65139b.b();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopShimmer();
    }

    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        super.onLayout(z10, i11, i12, i13, i14);
        this.f65139b.setBounds(0, 0, getWidth(), getHeight());
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
        if (i11 != 0) {
            stopShimmer();
        } else if (this.f65140c && isAttachedToWindow()) {
            this.f65139b.b();
        }
    }

    public ShimmerLinearLayout setShimmer(@Nullable a aVar) {
        this.f65139b.d(aVar);
        if (aVar == null || !aVar.f65155o) {
            setLayerType(0, (Paint) null);
        } else {
            setLayerType(2, this.f65138a);
        }
        return this;
    }

    public void setShimmerListener(Animator.AnimatorListener animatorListener) {
        this.f65139b.e(animatorListener);
    }

    public void showShimmer(boolean z10) {
        this.f65140c = true;
        if (z10) {
            startShimmer();
        }
        invalidate();
    }

    public void startShimmer() {
        this.f65139b.f();
    }

    public void stopShimmer() {
        this.f65139b.h();
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f65139b) {
            return true;
        }
        return false;
    }

    public ShimmerLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public ShimmerLinearLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a(context, attributeSet);
    }

    @TargetApi(21)
    public ShimmerLinearLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        a(context, attributeSet);
    }
}
