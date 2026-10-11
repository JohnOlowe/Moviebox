/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import com.noober.background.BackgroundFactory;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class AlphaTextView
extends TnTextView {
    public static final int $stable = 8;
    private float b;
    private int c;
    private float d;

    public AlphaTextView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public AlphaTextView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public AlphaTextView(Context object, AttributeSet attributeSet, int n8) {
        float f9;
        float f10;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.b = f10 = 1.0f;
        BackgroundFactory.setViewBackground((Context)object, attributeSet, this);
        int[] nArray = R$styleable.AlphaTextView;
        Intrinsics.g(nArray, "AlphaTextView");
        object = ((Context)object).obtainStyledAttributes(attributeSet, nArray, 0, 0);
        int n9 = R$styleable.AlphaTextView_textAlpha;
        this.b = f9 = RangesKt.l(((TypedArray)object).getFloat(n9, f10), 0.0f, f10);
        n9 = R$styleable.AlphaTextView_strokeColor;
        this.c = n9 = ((TypedArray)object).getColor(n9, 0);
        n9 = R$styleable.AlphaTextView_strokeWidth;
        this.d = f9 = ((TypedArray)object).getDimension(n9, 0.0f);
        ((TypedArray)object).recycle();
    }

    public /* synthetic */ AlphaTextView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public final int getStrokeColor() {
        return this.c;
    }

    public final float getStrokeWidth() {
        return this.d;
    }

    public final float getTextAlpha() {
        return this.b;
    }

    protected void onDraw(Canvas object) {
        Object object2 = "canvas";
        Intrinsics.h(object, (String)object2);
        float f9 = this.d;
        TextPaint textPaint = null;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
        if (f11 > 0 && (f11 = (float)this.c) != false) {
            f11 = 1.0f;
            f9 = Float.MIN_VALUE;
        } else {
            f11 = 0.0f;
            f9 = 0.0f;
            object2 = null;
        }
        float f12 = this.b;
        int n8 = 255;
        float f13 = n8;
        int n9 = (int)(f12 *= f13);
        if (f11 != false) {
            object2 = this.getPaint();
            Object object3 = Paint.Style.STROKE;
            ((Paint)object2).setStyle((Paint.Style)((Object)object3));
            object2 = this.getPaint();
            f13 = this.d;
            ((Paint)object2).setStrokeWidth(f13);
            f11 = this.getPaint().getColor();
            object3 = this.getPaint();
            n8 = ((Paint)object3).getAlpha();
            TextPaint textPaint2 = this.getPaint();
            int n10 = this.c;
            textPaint2.setColor(n10);
            this.getPaint().setAlpha(n9);
            super.onDraw((Canvas)object);
            textPaint2 = this.getPaint();
            Paint.Style style2 = Paint.Style.FILL;
            textPaint2.setStyle(style2);
            textPaint2 = this.getPaint();
            textPaint2.setStrokeWidth(0.0f);
            textPaint = this.getPaint();
            textPaint.setColor((int)f11);
            object2 = this.getPaint();
            ((Paint)object2).setAlpha(n9);
            super.onDraw((Canvas)object);
            object = this.getPaint();
            ((Paint)object).setAlpha(n8);
        } else {
            object2 = this.getPaint();
            f11 = ((Paint)object2).getAlpha();
            textPaint = this.getPaint();
            textPaint.setAlpha(n9);
            super.onDraw((Canvas)object);
            object = this.getPaint();
            ((Paint)object).setAlpha((int)f11);
        }
    }

    public final void setStroke(int n8, float f9) {
        float f10;
        this.c = n8;
        this.d = f10 = RangesKt.e(f9, 0.0f);
        this.invalidate();
    }

    public final void setStrokeColor(int n8) {
        int n9 = this.c;
        if (n9 == n8) {
            return;
        }
        this.c = n8;
        this.invalidate();
    }

    public final void setStrokeWidth(float f9) {
        float f10 = this.d;
        float f11 = f10 - (f9 = RangesKt.e(f9, 0.0f));
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 == false) {
            return;
        }
        this.d = f9;
        this.invalidate();
    }

    public final void setTextAlpha(float f9) {
        float f10 = this.b;
        float f11 = 1.0f;
        float f12 = f10 - (f9 = RangesKt.l(f9, 0.0f, f11));
        float f13 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
        if (f13 == false) {
            return;
        }
        this.b = f9;
        this.invalidate();
    }
}

