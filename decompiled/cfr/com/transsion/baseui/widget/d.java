/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import android.text.style.ImageSpan;
import com.transsion.baseui.widget.d$a;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends ImageSpan {
    public static final d$a a;
    public static final int b;

    static {
        d$a d$a;
        a = d$a = new d$a(null);
        b = 8;
    }

    public d(Drawable drawable2, int n8) {
        Intrinsics.e(drawable2);
        super(drawable2, n8);
    }

    public void draw(Canvas canvas, CharSequence object, int n8, int n9, float f9, int n10, int n11, int n12, Paint paint) {
        Intrinsics.h(canvas, "canvas");
        Intrinsics.h(object, "text");
        Intrinsics.h(paint, "paint");
        object = ((DynamicDrawableSpan)this).getDrawable();
        canvas.save();
        Object object2 = paint.getFontMetricsInt();
        Rect rect = ((Drawable)object).getBounds();
        n9 = rect.bottom;
        n12 -= n9;
        n9 = this.mVerticalAlignment;
        n10 = 1;
        if (n9 == n10) {
            n8 = ((Paint.FontMetricsInt)object2).descent;
            n12 -= n8;
        } else {
            n10 = 2;
            if (n9 == n10) {
                n9 = ((Paint.FontMetricsInt)object2).descent + n11;
                n8 = ((Paint.FontMetricsInt)object2).ascent;
                n9 = (n9 + (n11 += n8)) / n10;
                object2 = ((Drawable)object).getBounds();
                n8 = ((Rect)object2).bottom / n10;
                n12 = n9 - n8;
            }
        }
        float f10 = n12;
        canvas.translate(f9, f10);
        ((Drawable)object).draw(canvas);
        canvas.restore();
    }

    public int getSize(Paint object, CharSequence object2, int n8, int n9, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.h(object, "paint");
        Intrinsics.h(object2, "text");
        object2 = ((DynamicDrawableSpan)this).getDrawable().getBounds();
        String string2 = "getBounds(...)";
        Intrinsics.g(object2, string2);
        if (fontMetricsInt != null) {
            object = ((Paint)object).getFontMetricsInt();
            n8 = ((Paint.FontMetricsInt)object).bottom;
            int n10 = ((Paint.FontMetricsInt)object).top;
            n8 -= n10;
            n10 = ((Rect)object2).bottom;
            n9 = ((Rect)object2).top;
            n10 = (n10 - n9) / 2;
            n9 = n10 - (n8 /= 4);
            fontMetricsInt.ascent = n10 = -(n10 + n8);
            fontMetricsInt.top = n10;
            fontMetricsInt.bottom = n9;
            fontMetricsInt.descent = n9;
        }
        return ((Rect)object2).right;
    }
}

