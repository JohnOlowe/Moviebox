/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.clip;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.transsion.publish.view.clip.ClipImageView;
import com.transsion.publish.view.clip.ClipImageView$AutoScaleRunnable;

class ClipImageView$a
extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ ClipImageView a;

    ClipImageView$a(ClipImageView clipImageView) {
        this.a = clipImageView;
    }

    public boolean onDoubleTap(MotionEvent object) {
        boolean bl;
        ClipImageView clipImageView = this.a;
        boolean bl2 = ClipImageView.b(clipImageView);
        if (bl2 == (bl = true)) {
            return bl;
        }
        float f9 = ((MotionEvent)object).getX();
        float f10 = ((MotionEvent)object).getY();
        ClipImageView clipImageView2 = this.a;
        float f11 = clipImageView2.getScale();
        float f12 = ClipImageView.f();
        float f13 = f11 == f12 ? 0 : (f11 < f12 ? -1 : 1);
        long l8 = 16;
        if (f13 < 0) {
            clipImageView2 = this.a;
            float f14 = ClipImageView.f();
            ClipImageView$AutoScaleRunnable clipImageView$AutoScaleRunnable = new ClipImageView$AutoScaleRunnable(clipImageView2, f14, f9, f10);
            clipImageView2.postDelayed(clipImageView$AutoScaleRunnable, l8);
            object = this.a;
            ClipImageView.d((ClipImageView)object, bl);
        } else {
            clipImageView2 = this.a;
            float f15 = ClipImageView.a(clipImageView2);
            ClipImageView$AutoScaleRunnable clipImageView$AutoScaleRunnable = new ClipImageView$AutoScaleRunnable(clipImageView2, f15, f9, f10);
            clipImageView2.postDelayed(clipImageView$AutoScaleRunnable, l8);
            object = this.a;
            ClipImageView.d((ClipImageView)object, bl);
        }
        return bl;
    }
}

