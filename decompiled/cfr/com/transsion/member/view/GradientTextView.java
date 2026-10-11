/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.member.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class GradientTextView
extends AppCompatTextView {
    public static final int $stable = 8;
    private int a;
    private int b;

    public GradientTextView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public GradientTextView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public GradientTextView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.a = n8 = -16777216;
        this.b = n8;
        int[] nArray = R$styleable.GradientTextView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, nArray);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n9 = R$styleable.GradientTextView_startColor;
        this.a = n9 = ((TypedArray)object).getColor(n9, n8);
        n9 = R$styleable.GradientTextView_endColor;
        this.b = n9 = ((TypedArray)object).getColor(n9, n8);
        ((TypedArray)object).recycle();
    }

    public /* synthetic */ GradientTextView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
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
        Intrinsics.h(canvas, "canvas");
        TextPaint textPaint = this.getPaint();
        float f9 = this.getMeasuredWidth();
        int n8 = this.a;
        int n9 = this.b;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f9, 0.0f, n8, n9, tileMode);
        textPaint.setShader(linearGradient);
        super.onDraw(canvas);
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        super.onSizeChanged(n8, n9, n10, n11);
        TextPaint textPaint = this.getPaint();
        float f9 = n8;
        int n12 = this.a;
        int n13 = this.b;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f9, 0.0f, n12, n13, tileMode);
        textPaint.setShader(linearGradient);
    }
}

