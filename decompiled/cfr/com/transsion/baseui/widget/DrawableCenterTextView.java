/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.jvm.internal.Intrinsics;

public final class DrawableCenterTextView
extends AppCompatTextView {
    public static final int $stable = 8;

    public DrawableCenterTextView(Context context) {
        Intrinsics.h(context, "context");
        super(context);
    }

    public DrawableCenterTextView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
    }

    public DrawableCenterTextView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    protected void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        Object object = this.getCompoundDrawables();
        Intrinsics.g(object, "getCompoundDrawables(...)");
        TextPaint textPaint = this.getPaint();
        String string2 = ((Object)this.getText()).toString();
        float f9 = textPaint.measureText(string2);
        int n8 = this.getCompoundDrawablePadding();
        int n9 = 0;
        float f10 = 0.0f;
        Drawable drawable2 = object[0];
        int n10 = 2;
        if (drawable2 != null) {
            n9 = drawable2.getIntrinsicWidth() * n10;
            f10 = (float)n9 + f9;
            float f11 = n8;
            f10 += f11;
            int n11 = this.getWidth();
            f11 = (float)n11 - f10;
            f10 = n10;
            canvas.translate(f11 /= f10, 0.0f);
        }
        if ((object = object[n10]) != null) {
            float f12 = ((Drawable)object).getIntrinsicWidth() * n10;
            f9 += f12;
            f12 = n8;
            f9 += f12;
            int n12 = this.getWidth();
            f12 = -((float)n12 - f9);
            f9 = n10;
            canvas.translate(f12 /= f9, 0.0f);
        }
        super.onDraw(canvas);
    }
}

