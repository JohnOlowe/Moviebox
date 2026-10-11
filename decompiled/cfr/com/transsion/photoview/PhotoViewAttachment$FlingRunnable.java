/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.widget.OverScroller;
import com.transsion.photoview.PhotoViewAttachment;
import com.transsion.photoview.a;

class PhotoViewAttachment$FlingRunnable
implements Runnable {
    private int mCurrentX;
    private int mCurrentY;
    private final OverScroller mScroller;
    final /* synthetic */ PhotoViewAttachment this$0;

    public PhotoViewAttachment$FlingRunnable(PhotoViewAttachment object, Context context) {
        this.this$0 = object;
        this.mScroller = object = new OverScroller(context);
    }

    public void cancelFling() {
        this.mScroller.forceFinished(true);
    }

    public void fling(int n8, int n9, int n10, int n11) {
        int n12;
        int n13;
        int n14;
        int n15;
        PhotoViewAttachment$FlingRunnable photoViewAttachment$FlingRunnable = this;
        RectF rectF = this.this$0.D();
        if (rectF == null) {
            return;
        }
        int n16 = Math.round(-rectF.left);
        int n17 = n8;
        float f9 = n8;
        float f10 = rectF.width();
        float f11 = f9 - f10;
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 < 0) {
            f10 = rectF.width() - f9;
            n15 = n17 = Math.round(f10);
            n14 = 0;
        } else {
            n14 = n16;
            n15 = n16;
        }
        f9 = -rectF.top;
        n17 = Math.round(f9);
        f12 = n9;
        f10 = n9;
        float f13 = rectF.height();
        float f14 = f10 == f13 ? 0 : (f10 < f13 ? -1 : 1);
        if (f14 < 0) {
            int n18;
            float f15 = rectF.height() - f10;
            n13 = n18 = Math.round(f15);
            n12 = 0;
        } else {
            n12 = n17;
            n13 = n17;
        }
        photoViewAttachment$FlingRunnable.mCurrentX = n16;
        photoViewAttachment$FlingRunnable.mCurrentY = n17;
        if (n16 != n15 || n17 != n13) {
            OverScroller overScroller = photoViewAttachment$FlingRunnable.mScroller;
            f14 = n10;
            overScroller.fling(n16, n17, n10, n11, n14, n15, n12, n13, 0, 0);
        }
    }

    public void run() {
        Object object = this.mScroller;
        boolean n8 = ((OverScroller)object).isFinished();
        if (n8) {
            return;
        }
        object = this.mScroller;
        boolean bl = ((OverScroller)object).computeScrollOffset();
        if (bl) {
            int n9 = this.mScroller.getCurrX();
            OverScroller overScroller = this.mScroller;
            int n10 = overScroller.getCurrY();
            Object object2 = PhotoViewAttachment.p(this.this$0);
            int n11 = this.mCurrentX - n9;
            float f9 = n11;
            int n12 = this.mCurrentY - n10;
            float f10 = n12;
            ((Matrix)object2).postTranslate(f9, f10);
            object2 = this.this$0;
            PhotoViewAttachment.w((PhotoViewAttachment)object2);
            this.mCurrentX = n9;
            this.mCurrentY = n10;
            object = PhotoViewAttachment.e(this.this$0);
            a.a((View)object, this);
        }
    }
}

