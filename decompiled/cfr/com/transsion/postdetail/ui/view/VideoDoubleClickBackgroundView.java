/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.b;
import com.transsion.postdetail.R$color;
import kotlin.jvm.internal.Intrinsics;

public final class VideoDoubleClickBackgroundView
extends View {
    private final Paint a;
    private RectF b;
    private boolean c;

    public VideoDoubleClickBackgroundView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        this.a = object = new Paint();
        this.c = true;
        this.a(null, 0, 0);
    }

    public VideoDoubleClickBackgroundView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        this.a = object = new Paint();
        this.c = true;
        this.a(attributeSet, 0, 0);
    }

    public VideoDoubleClickBackgroundView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.a = object = new Paint();
        this.c = true;
        this.a(attributeSet, n8, 0);
    }

    public VideoDoubleClickBackgroundView(Context object, AttributeSet attributeSet, int n8, int n9) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8, n9);
        this.a = object = new Paint();
        this.c = true;
        this.a(attributeSet, n8, n9);
    }

    private final void a(AttributeSet object, int n8, int n9) {
        this.a.setAntiAlias(true);
        object = this.a;
        Context context = this.getContext();
        n9 = R$color.video_double_click_bg;
        n8 = androidx.core.content.b.getColor(context, n9);
        ((Paint)object).setColor(n8);
    }

    protected void onDraw(Canvas canvas) {
        Object object = "canvas";
        Intrinsics.h(canvas, (String)object);
        super.onDraw(canvas);
        int n8 = this.getWidth();
        float f9 = n8;
        float f10 = this.getHeight();
        float f11 = 2.0f;
        float f12 = f9 / f11;
        double d9 = f10;
        int n9 = 2;
        float f13 = 2.8E-45f;
        double d10 = n9;
        d9 /= d10;
        double d11 = f12;
        d9 = Math.toDegrees(Math.asin(d9 / d11)) * d10;
        float f14 = (float)d9;
        boolean bl = this.c;
        int n10 = 4;
        if (bl) {
            float f15;
            object = this.b;
            if (object == null) {
                f15 = -f12;
                f13 = n9;
                f13 = f10 / f13;
                float f16 = f15 + f13;
                f13 = f12 - f13 + f10;
                this.b = object = new RectF(f15, f16, f12, f13);
            }
            RectF rectF = this.b;
            Intrinsics.e(rectF);
            f15 = -f14 / f11;
            n9 = 0;
            Paint paint = this.a;
            canvas.drawArc(rectF, f15, f14, false, paint);
            d11 *= d11;
            f9 = f10 * f10;
            f11 = n10;
            double d12 = f9 /= f11;
            d11 -= d12;
            d12 = Math.sqrt(d11);
            f14 = (float)d12;
            paint = this.a;
            f12 = 0.0f;
            rectF = null;
            bl = false;
            f15 = 0.0f;
            Object var25_25 = null;
            f13 = f10;
            canvas.drawRect(0.0f, 0.0f, f14, f10, paint);
        } else {
            RectF rectF = this.b;
            if (rectF == null) {
                float f17 = -f12;
                f13 = n9;
                f13 = f10 / f13;
                f17 += f13;
                float f18 = f9 + f12;
                f13 = f12 - f13 + f10;
                this.b = rectF = new RectF(f12, f17, f18, f13);
            }
            RectF rectF2 = this.b;
            Intrinsics.e(rectF2);
            float f19 = 180;
            f11 = f14 / f11;
            n9 = 0;
            Paint paint = this.a;
            canvas.drawArc(rectF2, f19 -= f11, f14, false, paint);
            d11 *= d11;
            f11 = f10 * f10;
            f12 = n10;
            double d13 = f11 / f12;
            d11 -= d13;
            d13 = Math.sqrt(d11);
            f11 = (float)d13;
            f12 = f9 - f11;
            bl = false;
            f19 = 0.0f;
            rectF = null;
            paint = this.a;
            f14 = f9;
            f13 = f10;
            canvas.drawRect(f12, 0.0f, f9, f10, paint);
        }
    }

    public final void setLeftStyle(boolean bl) {
        boolean bl2 = this.c;
        if (bl2 == bl) {
            return;
        }
        this.c = bl;
        this.b = null;
        this.invalidate();
    }
}

