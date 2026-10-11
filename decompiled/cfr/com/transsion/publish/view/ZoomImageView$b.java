/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.OverScroller;
import com.transsion.publish.view.ZoomImageView;
import com.transsion.publish.view.ZoomImageView$b$a;

class ZoomImageView$b
extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ ZoomImageView a;

    ZoomImageView$b(ZoomImageView zoomImageView) {
        this.a = zoomImageView;
    }

    public boolean onDoubleTap(MotionEvent motionEvent) {
        ZoomImageView zoomImageView = this.a;
        float f9 = motionEvent.getX();
        float f10 = motionEvent.getY();
        ZoomImageView.l(zoomImageView, f9, f10);
        return true;
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
        boolean bl;
        ZoomImageView$b zoomImageView$b = this;
        Object object = this.a;
        int n8 = (int)motionEvent2.getX();
        ZoomImageView.g((ZoomImageView)object, n8);
        object = this.a;
        float f11 = motionEvent2.getY();
        n8 = (int)f11;
        ZoomImageView.h((ZoomImageView)object, n8);
        object = ZoomImageView.j(this.a);
        if (object == null) {
            return false;
        }
        int n9 = ZoomImageView.a(this.a);
        Object object2 = this.a;
        int n10 = ZoomImageView.b((ZoomImageView)object2);
        int n11 = Math.round(f9);
        int n12 = Math.round(f10);
        f11 = ((RectF)object).width();
        int n13 = Math.round(f11);
        float f12 = ((RectF)object).height();
        int n14 = Math.round(f12);
        if (n9 != n13 || n10 != n14) {
            object = zoomImageView$b.a;
            OverScroller overScroller = ZoomImageView.e((ZoomImageView)object);
            overScroller.fling(n9, n10, n11, n12, 0, n13, 0, n14, n13, n14);
        }
        if ((object = ZoomImageView.f(zoomImageView$b.a)) != null && (bl = ((ValueAnimator)(object = ZoomImageView.f(zoomImageView$b.a))).isStarted())) {
            object = ZoomImageView.f(zoomImageView$b.a);
            ((ValueAnimator)object).end();
        }
        object = zoomImageView$b.a;
        Object object3 = object2 = (Object)new float[2];
        object3[0] = 0.0f;
        object3[1] = 1.0f;
        object2 = ValueAnimator.ofFloat((float[])object2);
        ZoomImageView.i((ZoomImageView)object, (ValueAnimator)object2);
        ZoomImageView.f(zoomImageView$b.a).setDuration(500L);
        object = ZoomImageView.f(zoomImageView$b.a);
        object2 = new ZoomImageView$b$a(this);
        ((ValueAnimator)object).addUpdateListener((ValueAnimator.AnimatorUpdateListener)object2);
        ZoomImageView.f(zoomImageView$b.a).start();
        return super.onFling(motionEvent, motionEvent2, f9, f10);
    }

    public boolean onScroll(MotionEvent object, MotionEvent motionEvent, float f9, float f10) {
        object = this.a;
        float f11 = -f9;
        f9 = -f10;
        ZoomImageView.m((ZoomImageView)object, f11, f9);
        return true;
    }

    public boolean onSingleTapConfirmed(MotionEvent object) {
        object = ZoomImageView.d(this.a);
        if (object != null) {
            object = ZoomImageView.d(this.a);
            ZoomImageView zoomImageView = this.a;
            object.onClick(zoomImageView);
        }
        return true;
    }
}

