/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.transsion.ugcvideodetail.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class UGCImmRingLoadingView
extends View {
    private boolean a;
    private final Paint b;
    private float c;
    private int d;
    private float e;
    private float f;
    private float g;
    private float h;

    public UGCImmRingLoadingView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public UGCImmRingLoadingView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public UGCImmRingLoadingView(Context object, AttributeSet attributeSet, int n8) {
        float f9;
        float f10;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        Paint paint = new Paint(1);
        Object object2 = Paint.Style.STROKE;
        paint.setStyle((Paint.Style)((Object)object2));
        object2 = Paint.Cap.ROUND;
        paint.setStrokeCap((Paint.Cap)((Object)object2));
        this.b = paint;
        this.c = f10 = this.a(3.0f);
        this.d = -1;
        this.e = 270.0f;
        this.f = 6.0f;
        object2 = R$styleable.UGCImmRingLoadingView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, (int[])object2);
        int n9 = R$styleable.UGCImmRingLoadingView_rlv_strokeWidth;
        f10 = this.c;
        this.c = f9 = ((TypedArray)object).getDimension(n9, f10);
        n9 = R$styleable.UGCImmRingLoadingView_rlv_color;
        int n10 = this.d;
        this.d = n9 = ((TypedArray)object).getColor(n9, n10);
        n9 = R$styleable.UGCImmRingLoadingView_rlv_sweepAngle;
        f10 = this.e;
        this.e = f9 = ((TypedArray)object).getFloat(n9, f10);
        n9 = R$styleable.UGCImmRingLoadingView_rlv_speed;
        f10 = this.f;
        this.f = f9 = ((TypedArray)object).getFloat(n9, f10);
        n9 = R$styleable.UGCImmRingLoadingView_rlv_circlePadding;
        this.h = f9 = ((TypedArray)object).getDimension(n9, 0.0f);
        ((TypedArray)object).recycle();
        float f11 = this.c;
        paint.setStrokeWidth(f11);
        int n11 = this.d;
        paint.setColor(n11);
    }

    public /* synthetic */ UGCImmRingLoadingView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final float a(float f9) {
        float f10 = this.getResources().getDisplayMetrics().density;
        return f9 * f10;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int n8 = this.getVisibility();
        if (n8 == 0) {
            this.start();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.stop();
    }

    protected void onDraw(Canvas canvas) {
        String string2 = "canvas";
        Intrinsics.h(canvas, string2);
        super.onDraw(canvas);
        int n8 = this.getWidth();
        int n9 = this.getHeight();
        float f9 = RangesKt.i(n8, n9);
        n9 = 0x40000000;
        float f10 = 2.0f;
        f9 /= f10;
        float f11 = this.c;
        f9 -= f11;
        f11 = this.h;
        f9 -= f11;
        int n10 = this.getWidth();
        f11 = (float)n10 / f10 - f9;
        int n11 = this.getHeight();
        float f12 = (float)n11 / f10 - f9;
        int n12 = this.getWidth();
        float f13 = (float)n12 / f10 + f9;
        float f14 = (float)this.getHeight() / f10 + f9;
        RectF rectF = new RectF(f11, f12, f13, f14);
        f12 = this.g;
        f13 = this.e;
        f14 = 0.0f;
        Paint paint = this.b;
        canvas.drawArc(rectF, f12, f13, false, paint);
        float f15 = this.g;
        f9 = this.f;
        this.g = f15 += f9;
        n8 = 1135869952;
        f9 = 360.0f;
        float f16 = f15 == f9 ? 0 : (f15 > f9 ? 1 : -1);
        if (f16 >= 0) {
            f16 = 0.0f;
            f15 = 0.0f;
            canvas = null;
            this.g = 0.0f;
        }
        this.postInvalidateOnAnimation();
    }

    public final void setCirclePaddingPx(float f9) {
        this.h = f9;
        this.invalidate();
    }

    public final void setColor(int n8) {
        this.b.setColor(n8);
        this.invalidate();
    }

    public final void setStrokeWidthPx(float f9) {
        this.c = f9;
        this.b.setStrokeWidth(f9);
        this.invalidate();
    }

    public final void start() {
        boolean bl = this.a;
        if (bl) {
            return;
        }
        this.a = true;
        this.invalidate();
    }

    public final void stop() {
        this.a = false;
    }
}

