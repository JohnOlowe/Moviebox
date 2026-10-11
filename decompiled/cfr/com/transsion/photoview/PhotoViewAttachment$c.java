/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.transsion.photoview.PhotoViewAttachment;

class PhotoViewAttachment$c
implements GestureDetector.OnDoubleTapListener {
    final /* synthetic */ PhotoViewAttachment a;

    PhotoViewAttachment$c(PhotoViewAttachment photoViewAttachment) {
        this.a = photoViewAttachment;
    }

    /*
     * Unable to fully structure code
     */
    public boolean onDoubleTap(MotionEvent var1_1) {
        block19: {
            var2_2 = true;
            try {
                var3_3 = this.a;
            }
            catch (ArrayIndexOutOfBoundsException v0) {
                ** continue;
            }
            var4_4 = var3_3.M();
            var5_5 = var1_1.getX();
            var6_6 = var1_1.getY();
            var7_7 = this.a;
            var8_8 = var7_7.K();
            var9_9 = var4_4 == var8_8 ? 0 : (var4_4 < var8_8 ? -1 : 1);
            if (var9_9 >= 0) ** GOTO lbl25
            var3_3 = this.a;
            var8_8 = var3_3.K();
            var3_3.m0(var8_8, var5_5, var6_6, var2_2);
            break block19;
lbl25:
            // 1 sources

            var7_7 = this.a;
            var8_8 = var7_7.K();
            var9_9 = var4_4 == var8_8 ? 0 : (var4_4 > var8_8 ? 1 : -1);
            if (var9_9 < 0) ** GOTO lbl43
            var7_7 = this.a;
            var8_8 = var7_7.J();
            var10_10 = var4_4 == var8_8 ? 0 : (var4_4 < var8_8 ? -1 : 1);
            if (var10_10 >= 0) ** GOTO lbl43
            var3_3 = this.a;
            var8_8 = var3_3.J();
            var3_3.m0(var8_8, var5_5, var6_6, var2_2);
            break block19;
lbl43:
            // 2 sources

            var3_3 = this.a;
            var8_8 = var3_3.L();
            var3_3.m0(var8_8, var5_5, var6_6, var2_2);
        }
lbl49:
        // 2 sources

        return var2_2;
    }

    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    public boolean onSingleTapConfirmed(MotionEvent object) {
        Object object2 = PhotoViewAttachment.i(this.a);
        if (object2 != null) {
            object2 = PhotoViewAttachment.i(this.a);
            ImageView imageView = PhotoViewAttachment.e(this.a);
            object2.onClick(imageView);
        }
        object2 = this.a.D();
        float f9 = ((MotionEvent)object).getX();
        float f10 = ((MotionEvent)object).getY();
        PhotoViewAttachment photoViewAttachment = this.a;
        PhotoViewAttachment.r(photoViewAttachment);
        if (object2 != null) {
            boolean bl = ((RectF)object2).contains(f9, f10);
            if (bl) {
                ((RectF)object2).width();
                ((RectF)object2).height();
                PhotoViewAttachment.l(this.a);
                return true;
            }
            object = this.a;
            PhotoViewAttachment.k((PhotoViewAttachment)object);
        }
        return false;
    }
}

