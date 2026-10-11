/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class BottomRightCropImageView
extends AppCompatImageView {
    private final Matrix d;

    public BottomRightCropImageView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public BottomRightCropImageView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public BottomRightCropImageView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.d = object = new Matrix();
        object = ImageView.ScaleType.MATRIX;
        super.setScaleType((ImageView.ScaleType)((Object)object));
    }

    public /* synthetic */ BottomRightCropImageView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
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
        Object object = this.getDrawable();
        if (object == null) {
            return;
        }
        int n8 = ((Drawable)object).getIntrinsicWidth();
        int n9 = ((Drawable)object).getIntrinsicHeight();
        int n10 = this.getWidth();
        int n11 = this.getPaddingLeft();
        n10 -= n11;
        n11 = this.getPaddingRight();
        n10 -= n11;
        n11 = this.getHeight();
        int n12 = this.getPaddingTop();
        n11 -= n12;
        n12 = this.getPaddingBottom();
        if (n8 > 0 && n9 > 0 && n10 > 0 && (n11 -= n12) > 0) {
            float f9 = n10;
            float f10 = n8;
            float f11 = f9 / f10;
            float f12 = n11;
            float f13 = n9;
            float f14 = f12 / f13;
            f11 = Math.max(f11, f14);
            Matrix matrix = this.d;
            matrix.setScale(f11, f11);
            Matrix matrix2 = this.d;
            matrix2.postTranslate(f9 -= (f10 *= f11), f12 -= (f13 *= f11));
            object = this.d;
            this.setImageMatrix((Matrix)object);
        }
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        super.onSizeChanged(n8, n9, n10, n11);
        this.a();
    }

    public void setImageDrawable(Drawable drawable2) {
        super.setImageDrawable(drawable2);
        this.a();
    }

    public void setPadding(int n8, int n9, int n10, int n11) {
        super.setPadding(n8, n9, n10, n11);
        this.a();
    }
}

