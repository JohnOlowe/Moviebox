/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.transsion.ad.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CustomRoundCornerLayout
extends FrameLayout {
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private final Path f;
    private final RectF g;
    private final float[] h;

    public CustomRoundCornerLayout(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public CustomRoundCornerLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public CustomRoundCornerLayout(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        Object object2 = new Path();
        this.f = object2;
        this.g = object2 = new RectF();
        object2 = new float[8];
        this.h = (float[])object2;
        object2 = R$styleable.CustomRoundCornerLayout;
        Intrinsics.g(object2, "CustomRoundCornerLayout");
        object = ((Context)object).obtainStyledAttributes(attributeSet, (int[])object2, 0, 0);
        int n9 = R$styleable.CustomRoundCornerLayout_allCornerRadius;
        float f9 = ((TypedArray)object).getDimension(n9, 0.0f);
        this.setAllCornerRadius(f9);
        n9 = R$styleable.CustomRoundCornerLayout_topLeftRadius;
        float f10 = this.a;
        f9 = ((TypedArray)object).getDimension(n9, f10);
        this.setTopLeftRadius(f9);
        n9 = R$styleable.CustomRoundCornerLayout_topRightRadius;
        f10 = this.a;
        f9 = ((TypedArray)object).getDimension(n9, f10);
        this.setTopRightRadius(f9);
        n9 = R$styleable.CustomRoundCornerLayout_bottomLeftRadius;
        f10 = this.a;
        f9 = ((TypedArray)object).getDimension(n9, f10);
        this.setBottomLeftRadius(f9);
        n9 = R$styleable.CustomRoundCornerLayout_bottomRightRadius;
        f10 = this.a;
        f9 = ((TypedArray)object).getDimension(n9, f10);
        this.setBottomRightRadius(f9);
        ((TypedArray)object).recycle();
        this.a();
        this.setWillNotDraw(false);
    }

    public /* synthetic */ CustomRoundCornerLayout(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final void a() {
        float[] fArray = this.h;
        float f9 = this.b;
        int n8 = 0;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
        if (f11 <= 0) {
            f9 = this.a;
        }
        fArray[0] = f9;
        fArray[1] = f9;
        f9 = this.c;
        float f12 = f9 - 0.0f;
        f11 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
        if (f11 <= 0) {
            f9 = this.a;
        }
        fArray[2] = f9;
        fArray[3] = f9;
        f9 = this.e;
        float f13 = f9 - 0.0f;
        f11 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
        if (f11 <= 0) {
            f9 = this.a;
        }
        fArray[4] = f9;
        f11 = 5;
        fArray[f11] = f9;
        f9 = this.d;
        float f14 = f9 - 0.0f;
        n8 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
        if (n8 <= 0) {
            f9 = this.a;
        }
        fArray[6] = f9;
        fArray[7] = f9;
    }

    private final void setAllCornerRadius(float f9) {
        this.a = f9;
        this.a();
        this.invalidate();
    }

    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        int n8 = canvas.save();
        Path path = this.f;
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(n8);
    }

    public final float getBottomLeftRadius() {
        return this.d;
    }

    public final float getBottomRightRadius() {
        return this.e;
    }

    public final float getTopLeftRadius() {
        return this.b;
    }

    public final float getTopRightRadius() {
        return this.c;
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        super.onSizeChanged(n8, n9, n10, n11);
        Object object = this.g;
        float f9 = n8;
        float f10 = n9;
        ((RectF)object).set(0.0f, 0.0f, f9, f10);
        this.f.reset();
        Path path = this.f;
        RectF rectF = this.g;
        object = this.h;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, (float[])object, direction);
        this.f.close();
    }

    public final void setBottomLeftRadius(float f9) {
        this.d = f9;
        this.a();
        this.invalidate();
    }

    public final void setBottomRightRadius(float f9) {
        this.e = f9;
        this.a();
        this.invalidate();
    }

    public final void setTopLeftRadius(float f9) {
        this.b = f9;
        this.a();
        this.invalidate();
    }

    public final void setTopRightRadius(float f9) {
        this.c = f9;
        this.a();
        this.invalidate();
    }
}

