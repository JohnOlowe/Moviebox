/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.baseui.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class GradientBorderView
extends ConstraintLayout {
    public static final int $stable = 8;
    private int a;
    private int b;
    private float[] c;
    private float d;
    private int e;

    public GradientBorderView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public GradientBorderView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public GradientBorderView(Context object, AttributeSet attributeSet, int n8) {
        float f9;
        Object[] objectArray;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.a = n8 = -16777216;
        this.b = n8;
        int n9 = 8;
        float[] fArray = objectArray = new float[n9];
        float[] fArray2 = objectArray;
        fArray[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray[4] = 0.0f;
        fArray2[5] = 0.0f;
        fArray[6] = 0.0f;
        fArray2[7] = 0.0f;
        this.c = objectArray;
        objectArray = R$styleable.GradientBorderView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, (int[])objectArray);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n10 = R$styleable.GradientBorderView_borderViewStartColor;
        this.a = n10 = ((TypedArray)object).getColor(n10, n8);
        n10 = R$styleable.GradientBorderView_borderViewEndColor;
        this.b = n10 = ((TypedArray)object).getColor(n10, n8);
        n10 = R$styleable.GradientBorderView_borderWidth;
        this.d = f9 = ((TypedArray)object).getDimension(n10, 0.0f);
        n10 = R$styleable.GradientBorderView_gradientOrientation;
        this.e = n10 = ((TypedArray)object).getInt(n10, 0);
        n10 = R$styleable.GradientBorderView_topLeftCornerRadius;
        f9 = ((TypedArray)object).getDimension(n10, 0.0f);
        int n11 = R$styleable.GradientBorderView_topLeftCornerRadius;
        float f10 = ((TypedArray)object).getDimension(n11, 0.0f);
        int n12 = R$styleable.GradientBorderView_topRightCornerRadius;
        float f11 = ((TypedArray)object).getDimension(n12, 0.0f);
        int n13 = R$styleable.GradientBorderView_topRightCornerRadius;
        float f12 = ((TypedArray)object).getDimension(n13, 0.0f);
        int n14 = R$styleable.GradientBorderView_bottomRightCornerRadius;
        float f13 = ((TypedArray)object).getDimension(n14, 0.0f);
        int n15 = R$styleable.GradientBorderView_bottomRightCornerRadius;
        float f14 = ((TypedArray)object).getDimension(n15, 0.0f);
        int n16 = R$styleable.GradientBorderView_bottomLeftCornerRadius;
        float f15 = ((TypedArray)object).getDimension(n16, 0.0f);
        int n17 = R$styleable.GradientBorderView_bottomLeftCornerRadius;
        float f16 = ((TypedArray)object).getDimension(n17, 0.0f);
        float[] fArray3 = new float[n9];
        fArray3[0] = f9;
        fArray3[1] = f10;
        fArray3[2] = f11;
        fArray3[3] = f12;
        fArray3[4] = f13;
        fArray3[5] = f14;
        fArray3[6] = f15;
        fArray3[7] = f16;
        this.c = fArray3;
        ((TypedArray)object).recycle();
        this.setWillNotDraw(false);
    }

    public /* synthetic */ GradientBorderView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void dispatchDraw(Canvas canvas) {
        GradientBorderView gradientBorderView = this;
        Canvas canvas2 = canvas;
        Object object = "canvas";
        Intrinsics.h(canvas, (String)object);
        int n8 = this.getWidth();
        if (n8 > 0 && (n8 = this.getHeight()) > 0) {
            float f9 = this.d;
            int n9 = 0;
            float f10 = 0.0f;
            Object var9_9 = null;
            float f11 = f9 - 0.0f;
            n8 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
            if (n8 > 0) {
                void var9_13;
                int n10;
                float f12;
                int n11;
                float f13;
                int n12;
                Path.Direction direction;
                float f14;
                float f15;
                object = new Paint();
                Paint.Style style2 = Paint.Style.STROKE;
                ((Paint)object).setStyle(style2);
                f10 = this.d;
                ((Paint)object).setStrokeWidth(f10);
                n9 = this.e;
                int n13 = 1;
                float f16 = Float.MIN_VALUE;
                if (n9 == n13) {
                    LinearGradient linearGradient;
                    n13 = this.getHeight();
                    f15 = n13;
                    int n14 = this.a;
                    int n15 = this.b;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    boolean bl = false;
                    f14 = 0.0f;
                    direction = null;
                    n12 = 0;
                    f13 = 0.0f;
                    n11 = 0;
                    f12 = 0.0f;
                    LinearGradient linearGradient2 = linearGradient;
                    linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, f15, n14, n15, tileMode);
                } else {
                    n13 = this.getWidth();
                    f16 = n13;
                    n10 = this.a;
                    int n16 = this.b;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f16, 0.0f, n10, n16, tileMode);
                }
                ((Paint)object).setShader((Shader)var9_13);
                f16 = gradientBorderView.d;
                n10 = 2;
                float f17 = n10;
                f14 = f16 / f17;
                f16 /= f17;
                n12 = this.getWidth();
                f13 = n12;
                f12 = gradientBorderView.d / f17;
                f13 -= f12;
                n11 = this.getHeight();
                f12 = n11;
                f15 = gradientBorderView.d / f17;
                RectF rectF = new RectF(f14, f16, f13, f12 -= f15);
                Path path = new Path();
                float[] fArray = gradientBorderView.c;
                direction = Path.Direction.CW;
                path.addRoundRect(rectF, fArray, direction);
                canvas2.drawPath(path, (Paint)object);
                try {
                    super.dispatchDraw(canvas);
                    return;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    return;
                }
            }
        }
        super.dispatchDraw(canvas);
    }
}

