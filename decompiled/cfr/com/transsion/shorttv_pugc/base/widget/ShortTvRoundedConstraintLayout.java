/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.shorttv.R$styleable;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvRoundedConstraintLayout
extends ConstraintLayout {
    private final Path a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;

    public ShortTvRoundedConstraintLayout(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "attrs");
        super((Context)object, (AttributeSet)object2);
        Object object3 = new Path();
        this.a = object3;
        object = ((Context)object).getTheme();
        object3 = R$styleable.ShortTvRoundedConstraintLayout;
        object = ((Resources.Theme)object).obtainStyledAttributes((AttributeSet)object2, (int[])object3, 0, 0);
        object2 = "obtainStyledAttributes(...)";
        Intrinsics.g(object, (String)object2);
        try {
            float f9;
            int n8 = R$styleable.ShortTvRoundedConstraintLayout_cornerRadius;
            object3 = null;
            this.b = f9 = ((TypedArray)object).getDimension(n8, 0.0f);
            n8 = R$styleable.ShortTvRoundedConstraintLayout_topLeftRadius;
            this.c = f9 = ((TypedArray)object).getDimension(n8, 0.0f);
            n8 = R$styleable.ShortTvRoundedConstraintLayout_topRightRadius;
            this.d = f9 = ((TypedArray)object).getDimension(n8, 0.0f);
            n8 = R$styleable.ShortTvRoundedConstraintLayout_bottomLeftRadius;
            this.e = f9 = ((TypedArray)object).getDimension(n8, 0.0f);
            n8 = R$styleable.ShortTvRoundedConstraintLayout_bottomRightRadius;
            this.f = f9 = ((TypedArray)object).getDimension(n8, 0.0f);
            return;
        }
        finally {
            ((TypedArray)object).recycle();
        }
    }

    protected void dispatchDraw(Canvas canvas) {
        Object object = "canvas";
        Intrinsics.h(canvas, (String)object);
        float f9 = this.b;
        float f10 = 0.0f;
        Path path = null;
        float f11 = f9 - 0.0f;
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 > 0) {
            path = this.a;
            float f13 = this.getWidth();
            f12 = this.getHeight();
            float f14 = f12;
            float f15 = this.b;
            Path.Direction direction = Path.Direction.CW;
            float f16 = 0.0f;
            float f17 = 0.0f;
            path.addRoundRect(0.0f, 0.0f, f13, f14, f15, f15, direction);
            object = this.a;
            canvas.clipPath((Path)object);
        } else {
            f9 = this.c;
            f10 = this.d;
            float f18 = this.f;
            float f19 = this.e;
            float[] fArray = new float[8];
            fArray[0] = f9;
            int n8 = 1;
            float f20 = Float.MIN_VALUE;
            fArray[n8] = f9;
            fArray[2] = f10;
            fArray[3] = f10;
            fArray[4] = f18;
            fArray[5] = f18;
            fArray[6] = f19;
            f9 = 9.8E-45f;
            fArray[7] = f19;
            Path path2 = this.a;
            float f21 = this.getWidth();
            f12 = this.getHeight();
            float f22 = f12;
            Path.Direction direction = Path.Direction.CW;
            float f23 = 0.0f;
            path2.addRoundRect(0.0f, 0.0f, f21, f22, fArray, direction);
            object = this.a;
            canvas.clipPath((Path)object);
        }
        try {
            super.dispatchDraw(canvas);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

