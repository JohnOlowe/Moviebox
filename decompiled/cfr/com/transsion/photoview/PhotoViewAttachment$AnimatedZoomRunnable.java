/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.widget.ImageView;
import com.transsion.photoview.PhotoViewAttachment;
import com.transsion.photoview.a;
import com.transsion.photoview.c;

class PhotoViewAttachment$AnimatedZoomRunnable
implements Runnable {
    private final float mFocalX;
    private final float mFocalY;
    private final long mStartTime;
    private final float mZoomEnd;
    private final float mZoomStart;
    final /* synthetic */ PhotoViewAttachment this$0;

    public PhotoViewAttachment$AnimatedZoomRunnable(PhotoViewAttachment photoViewAttachment, float f9, float f10, float f11, float f12) {
        long l8;
        this.this$0 = photoViewAttachment;
        this.mFocalX = f11;
        this.mFocalY = f12;
        this.mStartTime = l8 = System.currentTimeMillis();
        this.mZoomStart = f9;
        this.mZoomEnd = f10;
    }

    private float interpolate() {
        long l8 = System.currentTimeMillis();
        long l9 = this.mStartTime;
        float f9 = l8 - l9;
        float f10 = 1.0f;
        f9 *= f10;
        float f11 = PhotoViewAttachment.s(this.this$0);
        f9 /= f11;
        f9 = Math.min(f10, f9);
        return PhotoViewAttachment.f(this.this$0).getInterpolation(f9);
    }

    public void run() {
        float f9 = this.interpolate();
        float f10 = this.mZoomStart;
        float f11 = (this.mZoomEnd - f10) * f9;
        f10 += f11;
        f11 = this.this$0.M();
        c c9 = PhotoViewAttachment.t(this.this$0);
        float f12 = this.mFocalX;
        float f13 = this.mFocalY;
        c9.d(f10 /= f11, f12, f13);
        f10 = 1.0f;
        float f14 = f9 == f10 ? 0 : (f9 < f10 ? -1 : 1);
        if (f14 < 0) {
            ImageView imageView = PhotoViewAttachment.e(this.this$0);
            a.a(imageView, this);
        }
    }
}

