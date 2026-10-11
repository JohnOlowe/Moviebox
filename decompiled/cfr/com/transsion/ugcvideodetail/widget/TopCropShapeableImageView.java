/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.ugcvideodetail.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TopCropShapeableImageView
extends ShapeableImageView {
    private int w;

    public TopCropShapeableImageView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public TopCropShapeableImageView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public TopCropShapeableImageView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        Object object2 = ImageView.ScaleType.MATRIX;
        this.setScaleType((ImageView.ScaleType)((Object)object2));
        object2 = R$styleable.TopCropImageView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, (int[])object2);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n9 = R$styleable.TopCropImageView_maxHeightDp;
        n8 = this.j(200);
        this.w = n9 = ((TypedArray)object).getDimensionPixelSize(n9, n8);
        ((TypedArray)object).recycle();
    }

    public /* synthetic */ TopCropShapeableImageView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final void i() {
        Drawable drawable2 = this.getDrawable();
        if (drawable2 == null) {
            return;
        }
        float f9 = drawable2.getIntrinsicWidth();
        drawable2.getIntrinsicHeight();
        float f10 = (float)this.getWidth() / f9;
        Matrix matrix = new Matrix();
        matrix.postScale(f10, f10);
        matrix.postTranslate(0.0f, 0.0f);
        this.setImageMatrix(matrix);
    }

    private final int j(int n8) {
        float f9 = n8;
        DisplayMetrics displayMetrics = this.getResources().getDisplayMetrics();
        return (int)TypedValue.applyDimension(1, f9, displayMetrics);
    }

    protected void onMeasure(int n8, int n9) {
        Drawable drawable2 = this.getDrawable();
        if (drawable2 == null) {
            super.onMeasure(n8, n9);
            return;
        }
        n8 = View.MeasureSpec.getSize(n8);
        float f9 = n8;
        float f10 = drawable2.getIntrinsicWidth();
        float f11 = drawable2.getIntrinsicHeight();
        n9 = (int)(f11 *= (f10 = f9 / f10));
        int n10 = this.w;
        if (n9 > n10) {
            n9 = n10;
        }
        n8 = (int)f9;
        this.setMeasuredDimension(n8, n9);
    }

    protected boolean setFrame(int n8, int n9, int n10, int n11) {
        this.i();
        return super.setFrame(n8, n9, n10, n11);
    }

    public final void setMaxHeightDp(int n8) {
        this.w = n8 = this.j(n8);
        this.requestLayout();
    }
}

