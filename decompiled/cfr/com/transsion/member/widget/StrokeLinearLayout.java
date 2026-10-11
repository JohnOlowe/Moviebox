/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.transsion.member.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class StrokeLinearLayout
extends LinearLayout {
    public static final int $stable = 8;
    private final Paint a;
    private final Path b;
    private final RectF c;
    private final float[] d;
    private float e;
    private float f;
    private float g;

    public StrokeLinearLayout(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public StrokeLinearLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public StrokeLinearLayout(Context object, AttributeSet attributeSet, int n8) {
        float f9;
        float f10;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        Paint paint = new Paint(1);
        Object object2 = Paint.Style.STROKE;
        paint.setStyle((Paint.Style)((Object)object2));
        this.a = paint;
        super();
        this.b = object2;
        super();
        this.c = object2;
        object2 = new float[8];
        this.d = (float[])object2;
        object2 = R$styleable.StrokeLinearLayout;
        object = ((Context)object).obtainStyledAttributes(attributeSet, (int[])object2);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n9 = R$styleable.StrokeLinearLayout_sll_cornerRadius;
        float f11 = ((TypedArray)object).getDimension(n9, 0.0f);
        int n10 = R$styleable.StrokeLinearLayout_sll_cornerTLRadius;
        float f12 = ((TypedArray)object).getDimension(n10, f11);
        int n11 = R$styleable.StrokeLinearLayout_sll_cornerTRRadius;
        float f13 = ((TypedArray)object).getDimension(n11, f11);
        int n12 = R$styleable.StrokeLinearLayout_sll_cornerBLRadius;
        float f14 = ((TypedArray)object).getDimension(n12, f11);
        int n13 = R$styleable.StrokeLinearLayout_sll_cornerBRRadius;
        f11 = ((TypedArray)object).getDimension(n13, f11);
        n13 = R$styleable.StrokeLinearLayout_sll_strokeWidth;
        this.e = f10 = ((TypedArray)object).getDimension(n13, 0.0f);
        n13 = R$styleable.StrokeLinearLayout_sll_strokeColor;
        n13 = ((TypedArray)object).getColor(n13, 0);
        paint.setColor(n13);
        n8 = R$styleable.StrokeLinearLayout_sll_dashWidth;
        this.f = f9 = ((TypedArray)object).getDimension(n8, 0.0f);
        n8 = R$styleable.StrokeLinearLayout_sll_dashGap;
        this.g = f9 = ((TypedArray)object).getDimension(n8, 0.0f);
        ((TypedArray)object).recycle();
        this.b(f12, f13, f14, f11);
        this.a();
        this.setWillNotDraw(false);
    }

    public /* synthetic */ StrokeLinearLayout(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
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
        DashPathEffect dashPathEffect;
        float f9;
        Paint paint = this.a;
        float f10 = this.e;
        paint.setStrokeWidth(f10);
        paint = this.a;
        f10 = this.f;
        float f11 = f10 - 0.0f;
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 > 0 && (f12 = (f9 = (f10 = this.g) - 0.0f) == 0.0f ? 0 : (f9 > 0.0f ? 1 : -1)) > 0) {
            float f13 = this.f;
            float f14 = this.g;
            int n8 = 2;
            float[] fArray = new float[n8];
            fArray[0] = f13;
            int n9 = 1;
            f13 = Float.MIN_VALUE;
            fArray[n9] = f14;
            dashPathEffect = new DashPathEffect(fArray, 0.0f);
        } else {
            f12 = 0.0f;
            f10 = 0.0f;
            dashPathEffect = null;
        }
        paint.setPathEffect(dashPathEffect);
    }

    private final void b(float f9, float f10, float f11, float f12) {
        float[] fArray = this.d;
        fArray[0] = f9;
        fArray[1] = f9;
        fArray[2] = f10;
        fArray[3] = f10;
        fArray[4] = f12;
        fArray[5] = f12;
        fArray[6] = f11;
        fArray[7] = f11;
    }

    private final void c(float f9, float f10) {
        float f11 = this.e;
        Path.Direction direction = null;
        float f12 = f11 - 0.0f;
        float f13 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
        if (f13 <= 0) {
            return;
        }
        RectF rectF = this.c;
        rectF.set(f11, f11, f9 -= (f11 /= 2.0f), f10 -= f11);
        int n8 = 8;
        f9 = 1.1E-44f;
        float[] fArray = new float[n8];
        rectF = null;
        for (f13 = 0.0f; f13 < n8; ++f13) {
            float f14;
            float[] fArray2 = this.d;
            fArray[f13] = f14 = Math.max(fArray2[f13] - f11, 0.0f);
        }
        this.b.reset();
        Path path = this.b;
        RectF rectF2 = this.c;
        direction = Path.Direction.CW;
        path.addRoundRect(rectF2, fArray, direction);
    }

    public void draw(Canvas canvas) {
        Object object = "canvas";
        Intrinsics.h(canvas, (String)object);
        super.draw(canvas);
        float f9 = this.e;
        Paint paint = null;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
        if (f11 > 0 && (f11 = (float)(((Paint)(object = this.a)).getColor() >>> 24)) != false) {
            object = this.b;
            paint = this.a;
            canvas.drawPath((Path)object, paint);
        }
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        super.onSizeChanged(n8, n9, n10, n11);
        float f9 = n8;
        float f10 = n9;
        this.c(f9, f10);
    }

    public final void setCornerRadii(float f9, float f10, float f11, float f12) {
        this.b(f9, f10, f11, f12);
        f9 = this.getWidth();
        f10 = this.getHeight();
        this.c(f9, f10);
        this.invalidate();
    }

    public final void setCornerRadius(float f9) {
        this.b(f9, f9, f9, f9);
        f9 = this.getWidth();
        float f10 = this.getHeight();
        this.c(f9, f10);
        this.invalidate();
    }

    public final void setDash(float f9, float f10) {
        this.f = f9;
        this.g = f10;
        this.a();
        this.invalidate();
    }

    public final void setStroke(float f9, int n8) {
        this.e = f9;
        this.a.setStrokeWidth(f9);
        this.a.setColor(n8);
        this.a();
        f9 = this.getWidth();
        float f10 = this.getHeight();
        this.c(f9, f10);
        this.invalidate();
    }

    public final void setStrokeWidth(float f9) {
        this.e = f9;
        this.a.setStrokeWidth(f9);
        this.a();
        f9 = this.getWidth();
        float f10 = this.getHeight();
        this.c(f9, f10);
        this.invalidate();
    }
}

