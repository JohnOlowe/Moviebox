/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.animation.ValueAnimator;
import android.widget.OverScroller;
import com.transsion.publish.view.ZoomImageView;
import com.transsion.publish.view.ZoomImageView$b;

class ZoomImageView$b$a
implements ValueAnimator.AnimatorUpdateListener {
    final /* synthetic */ ZoomImageView$b a;

    ZoomImageView$b$a(ZoomImageView$b b9) {
        this.a = b9;
    }

    public void onAnimationUpdate(ValueAnimator object) {
        object = ZoomImageView.e(this.a.a);
        boolean n8 = ((OverScroller)object).computeScrollOffset();
        if (n8) {
            int n9 = ZoomImageView.e(this.a.a).getCurrX();
            ZoomImageView zoomImageView = this.a.a;
            int n10 = ZoomImageView.a(zoomImageView);
            n10 = n9 - n10;
            ZoomImageView.g(this.a.a, n9);
            object = ZoomImageView.e(this.a.a);
            int n11 = ((OverScroller)object).getCurrY();
            ZoomImageView zoomImageView2 = this.a.a;
            int n12 = ZoomImageView.b(zoomImageView2);
            n12 = n11 - n12;
            ZoomImageView zoomImageView3 = this.a.a;
            ZoomImageView.h(zoomImageView3, n11);
            if (n10 != 0 && n12 != 0) {
                object = this.a.a;
                float f9 = n10;
                float f10 = n12;
                ZoomImageView.m((ZoomImageView)object, f9, f10);
            }
        }
    }
}

