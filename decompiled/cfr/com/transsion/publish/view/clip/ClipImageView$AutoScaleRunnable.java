/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.clip;

import android.graphics.Matrix;
import android.view.View;
import android.widget.ImageView;
import com.transsion.publish.view.clip.ClipImageView;

class ClipImageView$AutoScaleRunnable
implements Runnable {
    static final float BIGGER = 1.07f;
    static final float SMALLER = 0.93f;
    private float mTargetScale;
    final /* synthetic */ ClipImageView this$0;
    private float tmpScale;
    private float x;
    private float y;

    public ClipImageView$AutoScaleRunnable(ClipImageView clipImageView, float f9, float f10, float f11) {
        this.this$0 = clipImageView;
        this.mTargetScale = f9;
        this.x = f10;
        this.y = f11;
        float f12 = clipImageView.getScale();
        f9 = this.mTargetScale;
        float f13 = f12 == f9 ? 0 : (f12 < f9 ? -1 : 1);
        if (f13 < 0) {
            f13 = 1065940419;
            this.tmpScale = f12 = 1.07f;
        } else {
            f13 = 1064178811;
            this.tmpScale = f12 = 0.93f;
        }
    }

    public void run() {
        float f9;
        float f10;
        float f11;
        Object object = ClipImageView.c(this.this$0);
        float f12 = this.tmpScale;
        float f13 = this.x;
        float f14 = this.y;
        ((Matrix)object).postScale(f12, f12, f13, f14);
        ClipImageView.e(this.this$0);
        object = this.this$0;
        Matrix matrix = ClipImageView.c((ClipImageView)object);
        ((ImageView)object).setImageMatrix(matrix);
        object = this.this$0;
        float f15 = ((ClipImageView)object).getScale();
        f12 = this.tmpScale;
        f13 = 1.0f;
        float f16 = f12 == f13 ? 0 : (f12 > f13 ? 1 : -1);
        if (f16 > 0 && (f16 = (f11 = f15 - (f14 = this.mTargetScale)) == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1)) < 0 || (f10 = f12 == f13 ? 0 : (f12 < f13 ? -1 : 1)) < 0 && (f10 = (f9 = (f12 = this.mTargetScale) - f15) == 0.0f ? 0 : (f9 < 0.0f ? -1 : 1)) < 0) {
            object = this.this$0;
            long l8 = 16;
            ((View)object).postDelayed(this, l8);
        } else {
            f12 = this.mTargetScale / f15;
            object = ClipImageView.c(this.this$0);
            f13 = this.x;
            f14 = this.y;
            ((Matrix)object).postScale(f12, f12, f13, f14);
            ClipImageView.e(this.this$0);
            object = this.this$0;
            matrix = ClipImageView.c((ClipImageView)object);
            ((ImageView)object).setImageMatrix(matrix);
            object = this.this$0;
            f10 = 0.0f;
            f12 = 0.0f;
            matrix = null;
            ClipImageView.d((ClipImageView)object, false);
        }
    }
}

