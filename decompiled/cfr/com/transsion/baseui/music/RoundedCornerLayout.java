/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.baseui.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoundedCornerLayout
extends ConstraintLayout {
    public static final int $stable = 8;
    private float a;
    private float b;
    private float c;
    private float d;
    private final Path e;

    public RoundedCornerLayout(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public RoundedCornerLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public RoundedCornerLayout(Context object, AttributeSet attributeSet, int n8) {
        float f9;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        Object object2 = new Path();
        this.e = object2;
        object2 = R$styleable.RoundedCornerLayout;
        object = ((Context)object).obtainStyledAttributes(attributeSet, (int[])object2);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n9 = R$styleable.RoundedCornerLayout_cornerRadiusTopLeft;
        this.a = f9 = ((TypedArray)object).getDimension(n9, 0.0f);
        n9 = R$styleable.RoundedCornerLayout_cornerRadiusTopRight;
        this.b = f9 = ((TypedArray)object).getDimension(n9, 0.0f);
        n9 = R$styleable.RoundedCornerLayout_cornerRadiusBottomLeft;
        this.c = f9 = ((TypedArray)object).getDimension(n9, 0.0f);
        n9 = R$styleable.RoundedCornerLayout_cornerRadiusBottomRight;
        this.d = f9 = ((TypedArray)object).getDimension(n9, 0.0f);
        ((TypedArray)object).recycle();
    }

    public /* synthetic */ RoundedCornerLayout(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        int n8 = canvas.save();
        Path path = this.e;
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(n8);
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        super.onSizeChanged(n8, n9, n10, n11);
        this.e.reset();
        Path path = this.e;
        float f9 = n8;
        float f10 = n9;
        RectF rectF = new RectF(0.0f, 0.0f, f9, f10);
        f9 = this.a;
        f10 = this.b;
        float f11 = this.d;
        float f12 = this.c;
        float[] fArray = new float[]{f9, f9, f10, f10, f11, f11, f12, f12};
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, fArray, direction);
    }
}

