/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.view.ScaleGestureDetector;
import com.transsion.photoview.b;
import com.transsion.photoview.c;

class b$a
implements ScaleGestureDetector.OnScaleGestureListener {
    private float a;
    private float b = 0.0f;
    final /* synthetic */ b c;

    b$a(b b9) {
        this.c = b9;
    }

    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float f9 = scaleGestureDetector.getScaleFactor();
        int n8 = Float.isNaN(f9);
        if (n8 == 0 && (n8 = Float.isInfinite(f9)) == 0) {
            float f10 = 0.0f;
            c c9 = null;
            float f11 = f9 - 0.0f;
            n8 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
            if (n8 >= 0) {
                float f12;
                c9 = com.transsion.photoview.b.a(this.c);
                float f13 = scaleGestureDetector.getFocusX();
                float f14 = scaleGestureDetector.getFocusY();
                float f15 = scaleGestureDetector.getFocusX();
                float f16 = this.a;
                f15 -= f16;
                f16 = scaleGestureDetector.getFocusY();
                float f17 = this.b;
                c9.c(f9, f13, f14, f15, f16 -= f17);
                this.a = f10 = scaleGestureDetector.getFocusX();
                this.b = f12 = scaleGestureDetector.getFocusY();
            }
            return true;
        }
        return false;
    }

    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        float f9;
        float f10;
        this.a = f10 = scaleGestureDetector.getFocusX();
        this.b = f9 = scaleGestureDetector.getFocusY();
        return true;
    }

    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }
}

