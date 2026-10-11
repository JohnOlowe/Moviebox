/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.MaskFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import vi.b;

public final class ShimmerTextView
extends AppCompatTextView {
    private final float a;
    private final float b;
    private final float c;
    private final Paint d;
    private final Paint e;
    private final RectF f;
    private float g;
    private float h;
    private float i;
    private final ValueAnimator j;

    public ShimmerTextView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public ShimmerTextView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public ShimmerTextView(Context object, AttributeSet object2, int n8) {
        float f9;
        float f10;
        float f11;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = f11 = ((Context)object).getResources().getDisplayMetrics().density;
        this.b = f10 = 10.0f * f11;
        this.c = f9 = 46.0f * f11;
        int n9 = 1;
        Paint paint = new Paint(n9);
        paint.setColor(0x4DFFFFFF);
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        Object object3 = new PorterDuffXfermode(mode);
        paint.setXfermode((Xfermode)object3);
        float f12 = 8.0f * f11;
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        object3 = new BlurMaskFilter(f12, blur);
        paint.setMaskFilter((MaskFilter)object3);
        this.d = paint;
        paint = new Paint(n9);
        paint.setColor(0x66FFFFFF);
        object3 = new PorterDuffXfermode(mode);
        paint.setXfermode((Xfermode)object3);
        object3 = new BlurMaskFilter(f11 *= 4.0f, blur);
        paint.setMaskFilter((MaskFilter)object3);
        this.e = paint;
        float f13 = -f10;
        float f14 = 2.0f;
        float f15 = -f9 / f14;
        this.f = object = new RectF(f13 /= f14, f15, f10 /= f14, f9 /= f14);
        Object object4 = object = (Object)new float[2];
        object4[0] = 0.0f;
        object4[1] = 1.0f;
        object = ValueAnimator.ofFloat((float[])object);
        ((ValueAnimator)object).setDuration(3000L);
        ((ValueAnimator)object).setRepeatCount(-1);
        object2 = new LinearInterpolator();
        ((ValueAnimator)object).setInterpolator((TimeInterpolator)object2);
        object2 = new b(this);
        ((ValueAnimator)object).addUpdateListener((ValueAnimator.AnimatorUpdateListener)object2);
        this.j = object;
        this.setLayerType(n9, null);
    }

    public /* synthetic */ ShimmerTextView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void b(ShimmerTextView shimmerTextView, ValueAnimator valueAnimator) {
        ShimmerTextView.d(shimmerTextView, valueAnimator);
    }

    private final void c() {
        ValueAnimator valueAnimator = this.j;
        boolean bl = valueAnimator.isPaused();
        if (bl) {
            valueAnimator = this.j;
            valueAnimator.resume();
        } else {
            valueAnimator = this.j;
            bl = valueAnimator.isRunning();
            if (!bl) {
                valueAnimator = this.j;
                valueAnimator.start();
            }
        }
    }

    private static final void d(ShimmerTextView shimmerTextView, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "va");
        float f9 = RangesKt.h(valueAnimator.getAnimatedFraction() * 3.0f, 1.0f);
        float f10 = shimmerTextView.h;
        float f11 = shimmerTextView.i - f10;
        shimmerTextView.g = f10 += (f9 *= f11);
        shimmerTextView.invalidate();
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean bl = this.isShown();
        if (bl) {
            ValueAnimator valueAnimator = this.j;
            valueAnimator.start();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j.cancel();
    }

    protected void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        float f9 = this.g;
        float f10 = (float)this.getHeight() / 2.0f;
        canvas.translate(f9, f10);
        canvas.rotate(30.0f);
        RectF rectF = this.f;
        Paint paint = this.e;
        canvas.drawRect(rectF, paint);
        rectF = this.f;
        paint = this.d;
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        float f9;
        super.onSizeChanged(n8, n9, n10, n11);
        float f10 = this.b;
        float f11 = 2.0f;
        f10 = f10 / f11 * 0.866f;
        float f12 = this.c / f11 * 0.5f;
        this.h = f11 = -(f10 += f12);
        this.i = f9 = (float)n8 + f10;
    }

    protected void onVisibilityChanged(View object, int n8) {
        String string2 = "changedView";
        Intrinsics.h(object, string2);
        super.onVisibilityChanged((View)object, n8);
        boolean bl = this.isAttachedToWindow();
        if (!bl) {
            return;
        }
        bl = this.isShown();
        if (bl) {
            this.c();
        } else {
            object = this.j;
            ((ValueAnimator)object).pause();
        }
    }

    protected void onWindowVisibilityChanged(int n8) {
        super.onWindowVisibilityChanged(n8);
        if (n8 == 0) {
            n8 = this.isShown() ? 1 : 0;
            if (n8 != 0) {
                this.c();
            }
        } else {
            ValueAnimator valueAnimator = this.j;
            valueAnimator.pause();
        }
    }
}

