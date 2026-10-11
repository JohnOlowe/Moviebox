/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.transsion.publish.R$styleable;

public class CircleProgressBar
extends View {
    private Paint a;
    private Paint b;
    private int c;
    private int d;
    private float e;
    private float f;
    private int g = 100;
    private int h;
    private int i = 0;

    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a(context, attributeSet);
        this.b();
    }

    private void a(Context object, AttributeSet attributeSet) {
        int n8;
        float f9;
        object = ((Context)object).getTheme();
        int[] nArray = R$styleable.CircleProgressbar;
        object = ((Resources.Theme)object).obtainStyledAttributes(attributeSet, nArray, 0, 0);
        int n9 = R$styleable.CircleProgressbar_ra;
        this.e = f9 = ((TypedArray)object).getDimension(n9, 80.0f);
        n9 = R$styleable.CircleProgressbar_strokesWidth;
        this.f = f9 = ((TypedArray)object).getDimension(n9, 10.0f);
        n9 = R$styleable.CircleProgressbar_ringsColor;
        this.c = n9 = ((TypedArray)object).getColor(n9, 0xFF0000);
        n9 = R$styleable.CircleProgressbar_textsColor;
        this.d = n8 = ((TypedArray)object).getColor(n9, 0xFFFFFF);
    }

    private void b() {
        Paint paint;
        this.a = paint = new Paint();
        int n8 = 1;
        paint.setAntiAlias(n8 != 0);
        this.a.setDither(n8 != 0);
        paint = this.a;
        int n9 = this.c;
        paint.setColor(n9);
        paint = this.a;
        Enum enum_ = Paint.Style.STROKE;
        paint.setStyle((Paint.Style)enum_);
        paint = this.a;
        enum_ = Paint.Cap.ROUND;
        paint.setStrokeCap((Paint.Cap)enum_);
        paint = this.a;
        float f9 = this.f;
        paint.setStrokeWidth(f9);
        this.b = paint = new Paint();
        paint.setAntiAlias(n8 != 0);
        paint = this.b;
        Paint.Style style2 = Paint.Style.FILL;
        paint.setStyle(style2);
        paint = this.b;
        n8 = this.d;
        paint.setColor(n8);
        paint = this.b;
        float f10 = this.e / 2.0f;
        paint.setTextSize(f10);
        this.b.getFontMetrics();
    }

    protected void onDraw(Canvas canvas) {
        int n8 = this.h;
        if (n8 >= 0) {
            float f9 = this.getWidth() / 2;
            float f10 = this.e;
            f9 -= f10;
            f10 = this.getHeight() / 2;
            float f11 = this.e;
            f10 -= f11;
            f11 = this.getWidth() / 2;
            float f12 = this.e;
            f11 += f12;
            f12 = this.getHeight() / 2;
            float f13 = this.e;
            RectF rectF = new RectF(f9, f10, f11, f12 += f13);
            f13 = 0.0f;
            Paint paint = this.a;
            canvas.drawArc(rectF, 0.0f, 0.0f, false, paint);
            int n9 = this.h;
            f9 = n9;
            f10 = this.g;
            f9 /= f10;
            f10 = 360.0f;
            f12 = f9 * f10;
            paint = this.a;
            f11 = -90.0f;
            canvas.drawArc(rectF, f11, f12, false, paint);
        }
    }

    public void setProgress(int n8) {
        this.h = n8;
        this.postInvalidate();
    }

    public void setRingColor(int n8) {
        this.c = n8;
        this.a.setColor(n8);
        this.postInvalidate();
    }
}

