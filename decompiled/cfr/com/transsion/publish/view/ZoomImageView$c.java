/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.widget.ImageView;
import com.transsion.publish.view.ZoomImageView;

class ZoomImageView$c
implements ValueAnimator.AnimatorUpdateListener {
    final /* synthetic */ float a;
    final /* synthetic */ float b;
    final /* synthetic */ ZoomImageView c;

    ZoomImageView$c(ZoomImageView zoomImageView, float f9, float f10) {
        this.c = zoomImageView;
        this.a = f9;
        this.b = f10;
    }

    public void onAnimationUpdate(ValueAnimator object) {
        float f9 = ((Float)((ValueAnimator)object).getAnimatedValue()).floatValue();
        float f10 = ZoomImageView.k(this.c);
        Matrix matrix = ZoomImageView.c(this.c);
        float f11 = this.a;
        float f12 = this.b;
        matrix.postScale(f9 /= f10, f9, f11, f12);
        object = this.c;
        matrix = ZoomImageView.c((ZoomImageView)object);
        ((ImageView)object).setImageMatrix(matrix);
        ZoomImageView.n(this.c);
    }
}

