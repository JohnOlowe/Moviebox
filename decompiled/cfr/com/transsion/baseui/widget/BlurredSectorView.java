/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.MaskFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

public final class BlurredSectorView
extends View {
    public static final int $stable = 8;
    private Paint a;
    private RectF b;
    private final float c;
    private final float d;

    public BlurredSectorView(Context context) {
        super(context);
        float f9 = 100;
        float f10 = this.getResources().getDisplayMetrics().density;
        this.c = f9 *= f10;
        f9 = 60;
        f10 = this.getResources().getDisplayMetrics().density;
        this.d = f9 *= f10;
        this.a();
    }

    public BlurredSectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float f9 = 100;
        float f10 = this.getResources().getDisplayMetrics().density;
        this.c = f9 *= f10;
        f9 = 60;
        f10 = this.getResources().getDisplayMetrics().density;
        this.d = f9 *= f10;
        this.a();
    }

    private final void a() {
        int n8 = 1;
        Object object = new Paint(n8);
        this.a = object;
        int n9 = Color.parseColor("#9900512F");
        ((Paint)object).setColor(n9);
        object = this.a;
        Object object2 = "mPaint";
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        Paint.Style style2 = Paint.Style.FILL;
        ((Paint)object).setStyle(style2);
        object = this.a;
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        float f9 = this.d;
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        object2 = new BlurMaskFilter(f9, blur);
        ((Paint)object).setMaskFilter((MaskFilter)object2);
        this.b = object = new RectF();
        this.setLayerType(n8, null);
    }

    protected void onDraw(Canvas canvas) {
        Object object;
        Object object2;
        Object object3 = "canvas";
        Intrinsics.h(canvas, (String)object3);
        super.onDraw(canvas);
        float f9 = this.c;
        int n8 = this.getHeight();
        float f10 = this.c;
        RectF rectF = this.b;
        String string2 = "mRectF";
        if (rectF == null) {
            Intrinsics.z(string2);
            rectF = null;
        }
        float f11 = f9 - f10;
        float f12 = n8;
        float f13 = f12 - f10;
        rectF.set(f11, f13, f9 += f10, f12 += f10);
        object3 = this.b;
        if (object3 == null) {
            Intrinsics.z(string2);
            object2 = null;
            f13 = 0.0f;
        } else {
            object2 = object3;
        }
        object3 = this.a;
        if (object3 == null) {
            object3 = "mPaint";
            Intrinsics.z((String)object3);
            object = null;
        } else {
            object = object3;
        }
        canvas.drawArc((RectF)object2, 180.0f, 180.0f, true, (Paint)object);
    }
}

