/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.transsion.home.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class VerticalRoundedRectView
extends View {
    public static final int $stable = 8;
    private float a;
    private float b;
    private int c;
    private float d;
    private int e;
    private float f;
    private final Paint g;

    public VerticalRoundedRectView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public VerticalRoundedRectView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public VerticalRoundedRectView(Context object, AttributeSet object2, int n8) {
        float f9;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = 100.0f;
        this.b = 50.0f;
        this.c = 5;
        this.d = 20.0f;
        this.e = -16776961;
        n8 = 0x40800000;
        this.f = f9 = 4.0f;
        Paint paint = new Paint();
        int n9 = 1;
        float f10 = Float.MIN_VALUE;
        paint.setAntiAlias(n9 != 0);
        Object object3 = Paint.Style.FILL;
        paint.setStyle((Paint.Style)((Object)object3));
        this.g = paint;
        if (object2 != null) {
            float f11;
            object3 = R$styleable.VerticalRoundedRectView;
            object = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object3);
            object2 = "obtainStyledAttributes(...)";
            Intrinsics.g(object, (String)object2);
            int n10 = R$styleable.VerticalRoundedRectView_rectWidth;
            f10 = this.a;
            this.a = f11 = ((TypedArray)object).getDimension(n10, f10);
            n10 = R$styleable.VerticalRoundedRectView_rectHeight;
            f10 = this.b;
            this.b = f11 = ((TypedArray)object).getDimension(n10, f10);
            n10 = R$styleable.VerticalRoundedRectView_rectCount;
            n9 = this.c;
            this.c = n10 = ((TypedArray)object).getInt(n10, n9);
            n10 = R$styleable.VerticalRoundedRectView_rectSpacing;
            f10 = this.d;
            this.d = f11 = ((TypedArray)object).getDimension(n10, f10);
            n10 = R$styleable.VerticalRoundedRectView_rectColor;
            n9 = this.e;
            this.e = n10 = ((TypedArray)object).getColor(n10, n9);
            n10 = R$styleable.VerticalRoundedRectView_rectCorner;
            f10 = this.f;
            this.f = f11 = ((TypedArray)object).getDimension(n10, f10);
            ((TypedArray)object).recycle();
        }
        int n11 = this.e;
        paint.setColor(n11);
    }

    public /* synthetic */ VerticalRoundedRectView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    protected void onDraw(Canvas canvas) {
        String string2 = "canvas";
        Intrinsics.h(canvas, string2);
        super.onDraw(canvas);
        int n8 = this.c;
        for (int i8 = 0; i8 < n8; ++i8) {
            float f9 = i8;
            float f10 = this.b;
            float f11 = this.d;
            f9 *= (f10 += f11);
            f11 = this.a;
            float f12 = this.b + f9;
            RectF rectF = new RectF(0.0f, f9, f11, f12);
            f9 = this.f;
            Paint paint = this.g;
            canvas.drawRoundRect(rectF, f9, f9, paint);
        }
    }

    public final void setCornerRadius(float f9) {
        this.f = f9;
        this.invalidate();
    }

    public final void setRectColor(int n8) {
        this.e = n8;
        this.g.setColor(n8);
        this.invalidate();
    }

    public final void setRectCount(int n8) {
        this.c = n8;
        this.invalidate();
    }

    public final void setRectHeight(float f9) {
        this.b = f9;
        this.invalidate();
    }

    public final void setRectSpacing(float f9) {
        this.d = f9;
        this.invalidate();
    }

    public final void setRectWidth(float f9) {
        this.a = f9;
        this.invalidate();
    }
}

