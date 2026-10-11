/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.upgradesdk.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UpgradeRoundedImageView
extends AppCompatImageView {
    public final float a;
    public final float b;
    public final Paint c;

    public UpgradeRoundedImageView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public UpgradeRoundedImageView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public UpgradeRoundedImageView(Context object, AttributeSet attributeSet, int n8) {
        float f9;
        Paint paint;
        float f10;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.b = f10 = 1.5f;
        this.c = paint = new Paint(1);
        int[] nArray = R$styleable.UpgradeSdkRoundedImageView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, nArray);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n9 = R$styleable.UpgradeSdkRoundedImageView_cornerRadius;
        this.a = f9 = ((TypedArray)object).getDimension(n9, 10.0f);
        ((TypedArray)object).recycle();
        object = Paint.Style.STROKE;
        paint.setStyle((Paint.Style)((Object)object));
        paint.setColor(0x14000000);
        paint.setStrokeWidth(f10);
    }

    public /* synthetic */ UpgradeRoundedImageView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public final void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        Path path = new Path();
        int n8 = this.getWidth();
        float f9 = n8;
        int n9 = this.getHeight();
        float f10 = n9;
        RectF rectF = new RectF(0.0f, 0.0f, f9, f10);
        f9 = this.a;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f9, f9, direction);
        canvas.clipPath(path);
        super.onDraw(canvas);
        float f11 = this.b;
        float f12 = f11 - 0.0f;
        float f13 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
        if (f13 > 0) {
            f13 = 0x40000000;
            float f14 = 2.0f;
            n8 = this.getWidth();
            f9 = (float)n8 - (f11 /= f14);
            n9 = this.getHeight();
            f10 = (float)n9 - f11;
            rectF = new RectF(f11, f11, f9, f10);
            f11 = this.a;
            Paint paint = this.c;
            canvas.drawRoundRect(rectF, f11, f11, paint);
        }
    }
}

