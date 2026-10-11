/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$styleable;
import jg.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class GradientBorderTagView
extends AppCompatTextView {
    public static final int $stable = 8;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private float g;
    private float h;
    private final float i;
    private final float j;
    private final Paint k;
    private final Paint l;
    private final RectF m;

    public GradientBorderTagView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public GradientBorderTagView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public GradientBorderTagView(Context object, AttributeSet object2, int n8) {
        int n9;
        float f9;
        int n10;
        int n11;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        Object object3 = "#1cb7ff";
        this.a = n11 = Color.parseColor((String)object3);
        Object object4 = "#2ff58b";
        this.b = n10 = Color.parseColor(object4);
        this.c = n8 = Color.parseColor((String)object3);
        this.d = n8 = Color.parseColor(object4);
        this.e = n8 = Color.parseColor("#331cb7ff");
        this.f = n8 = Color.parseColor("#332ff58b");
        this.g = f9 = this.b(1.0f);
        this.h = f9 = this.b(2.0f);
        this.i = f9 = this.b(6.0f);
        n8 = 0x40400000;
        this.j = f9 = this.b(3.0f);
        n11 = 1;
        float f10 = Float.MIN_VALUE;
        object3 = new Paint(n11);
        Paint.Style style2 = Paint.Style.FILL;
        ((Paint)object3).setStyle(style2);
        this.k = object3;
        object3 = new Paint(n11);
        object4 = Paint.Style.STROKE;
        ((Paint)object3).setStyle((Paint.Style)((Object)object4));
        this.l = object3;
        this.m = object3 = new RectF();
        object3 = Result.Companion;
        n8 = R$color.brand_new_gradient_start;
        n8 = androidx.core.content.b.getColor((Context)object, n8);
        this.a = n8;
        n8 = R$color.brand_new_gradient_end;
        n8 = androidx.core.content.b.getColor((Context)object, n8);
        this.b = n8;
        n11 = this.a;
        this.c = n11;
        this.d = n8;
        n8 = R$color.brand_new_gradient_start_20;
        n8 = androidx.core.content.b.getColor((Context)object, n8);
        this.e = n8;
        n8 = R$color.brand_new_gradient_end_20;
        n8 = androidx.core.content.b.getColor((Context)object, n8);
        this.f = n8;
        object3 = Unit.a;
        try {
            Result.constructor-impl(object3);
        }
        catch (Throwable throwable) {
            object4 = Result.Companion;
            object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
        n8 = 0;
        f9 = 0.0f;
        object3 = null;
        if (object2 != null) {
            float f11;
            object4 = R$styleable.GradientBorderTagView;
            object2 = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object4);
            Intrinsics.g(object2, "obtainStyledAttributes(...)");
            n11 = R$styleable.GradientBorderTagView_tagBorderStartColor;
            n10 = this.a;
            this.a = n11 = ((TypedArray)object2).getColor(n11, n10);
            n11 = R$styleable.GradientBorderTagView_tagBorderEndColor;
            n10 = this.b;
            this.b = n11 = ((TypedArray)object2).getColor(n11, n10);
            n11 = R$styleable.GradientBorderTagView_tagTextStartColor;
            n10 = this.c;
            this.c = n11 = ((TypedArray)object2).getColor(n11, n10);
            n11 = R$styleable.GradientBorderTagView_tagTextEndColor;
            n10 = this.d;
            this.d = n11 = ((TypedArray)object2).getColor(n11, n10);
            n11 = R$styleable.GradientBorderTagView_tagFillStartColor;
            n10 = this.e;
            this.e = n11 = ((TypedArray)object2).getColor(n11, n10);
            n11 = R$styleable.GradientBorderTagView_tagFillEndColor;
            n10 = this.f;
            this.f = n11 = ((TypedArray)object2).getColor(n11, n10);
            n11 = R$styleable.GradientBorderTagView_tagBorderWidth;
            float f12 = this.g;
            this.g = f10 = ((TypedArray)object2).getDimension(n11, f12);
            n11 = R$styleable.GradientBorderTagView_tagCornerRadius;
            f12 = this.h;
            this.h = f10 = ((TypedArray)object2).getDimension(n11, f12);
            n11 = R$styleable.GradientBorderTagView_tagText;
            object4 = ((TypedArray)object2).getString(n11);
            n10 = R$styleable.GradientBorderTagView_tagTextSize;
            f12 = ((TypedArray)object2).getDimension(n10, 0.0f);
            ((TypedArray)object2).recycle();
            if (object4 != null) {
                super.setText((CharSequence)object4);
            }
            if ((n9 = (int)((f11 = f12 - 0.0f) == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1))) > 0) {
                this.setTextSize(0, f12);
            }
        }
        this.setIncludeFontPadding(false);
        object = jg.a.d((Context)object);
        this.setTypeface((Typeface)object);
        this.setGravity(17);
        float f13 = this.i;
        float f14 = this.g;
        int n12 = (int)(f13 + f14 + 0.5f);
        n9 = (int)this.j;
        ((View)this).setPadding(n12, n9, n12, n9);
        object = this.l;
        f14 = this.g;
        ((Paint)object).setStrokeWidth(f14);
        this.setBackground(null);
    }

    public /* synthetic */ GradientBorderTagView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final float b(float f9) {
        DisplayMetrics displayMetrics = this.getResources().getDisplayMetrics();
        return TypedValue.applyDimension(1, f9, displayMetrics);
    }

    private final void c(float f9) {
        LinearGradient linearGradient;
        GradientBorderTagView gradientBorderTagView = this;
        int n8 = 0;
        float f10 = 0.0f;
        TextPaint textPaint = null;
        float f11 = f9 - 0.0f;
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 <= 0) {
            return;
        }
        Object object = this.k;
        int n9 = this.e;
        int n10 = this.f;
        int[] nArray = new int[]{n9, n10};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        Object object2 = linearGradient;
        linearGradient = new LinearGradient(0.0f, 0.0f, f9, 0.0f, nArray, null, tileMode);
        ((Paint)object).setShader(linearGradient);
        object = this.l;
        n10 = this.a;
        int n11 = this.b;
        int[] nArray2 = new int[]{n10, n11};
        float f13 = f9;
        object2 = new LinearGradient(0.0f, 0.0f, f9, 0.0f, nArray2, null, tileMode);
        ((Paint)object).setShader((Shader)object2);
        object = this.getPaint();
        object2 = ((Object)this.getText()).toString();
        float f14 = ((Paint)object).measureText((String)object2);
        object = Float.valueOf(f14);
        float f15 = ((Number)object).floatValue();
        float f16 = f15 - 0.0f;
        n8 = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
        if (n8 <= 0) {
            f12 = 0.0f;
            f14 = 0.0f;
            object = null;
        }
        f13 = object != null ? (f10 = ((Float)object).floatValue()) : f9;
        textPaint = this.getPaint();
        n9 = gradientBorderTagView.c;
        n10 = gradientBorderTagView.d;
        nArray2 = new int[]{n9, n10};
        object = new LinearGradient(0.0f, 0.0f, f13, 0.0f, nArray2, null, tileMode);
        textPaint.setShader((Shader)object);
    }

    protected void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        RectF rectF = this.m;
        float f9 = this.h;
        Paint paint = this.k;
        canvas.drawRoundRect(rectF, f9, f9, paint);
        rectF = this.m;
        f9 = this.h;
        paint = this.l;
        canvas.drawRoundRect(rectF, f9, f9, paint);
        super.onDraw(canvas);
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        super.onSizeChanged(n8, n9, n10, n11);
        float f9 = this.g / 2.0f;
        RectF rectF = this.m;
        float f10 = n8;
        float f11 = f10 - f9;
        float f12 = (float)n9 - f9;
        rectF.set(f9, f9, f11, f12);
        this.c(f10);
    }

    public final void setText(String string2) {
        Intrinsics.h(string2, "value");
        String string3 = ((Object)this.getText()).toString();
        boolean bl = Intrinsics.c(string3, string2);
        if (bl) {
            return;
        }
        super.setText(string2);
        this.invalidate();
    }
}

