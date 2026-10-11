/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.view.ScaleGestureDetector;
import com.transsion.publish.view.ZoomImageView;

class ZoomImageView$a
extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    final /* synthetic */ ZoomImageView a;

    ZoomImageView$a(ZoomImageView zoomImageView) {
        this.a = zoomImageView;
    }

    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        this.a.scale(scaleGestureDetector);
        return true;
    }

    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.a.scaleEnd(scaleGestureDetector);
    }
}

