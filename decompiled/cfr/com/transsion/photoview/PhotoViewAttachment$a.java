/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.view.View;
import android.widget.ImageView;
import com.transsion.photoview.PhotoViewAttachment;
import com.transsion.photoview.PhotoViewAttachment$FlingRunnable;
import com.transsion.photoview.b;
import com.transsion.photoview.c;
import com.transsion.photoview.n;

class PhotoViewAttachment$a
implements c {
    final /* synthetic */ PhotoViewAttachment a;

    PhotoViewAttachment$a(PhotoViewAttachment photoViewAttachment) {
        this.a = photoViewAttachment;
    }

    public void b(float f9, float f10) {
        block7: {
            int n8;
            Object object;
            block5: {
                Object object2;
                int n9;
                Object object3;
                block6: {
                    object = PhotoViewAttachment.n(this.a);
                    boolean bl = ((b)object).g();
                    if (bl) {
                        return;
                    }
                    PhotoViewAttachment.j(this.a);
                    PhotoViewAttachment.p(this.a).postTranslate(f9, f10);
                    PhotoViewAttachment.w(this.a);
                    object = PhotoViewAttachment.e(this.a).getParent();
                    object3 = this.a;
                    int n10 = PhotoViewAttachment.a((PhotoViewAttachment)object3);
                    n8 = 1;
                    if (n10 == 0 || (n10 = ((b)(object3 = PhotoViewAttachment.n(this.a))).g()) != 0 || (n10 = PhotoViewAttachment.b((PhotoViewAttachment)(object3 = this.a))) != 0) break block5;
                    object3 = this.a;
                    n10 = PhotoViewAttachment.d((PhotoViewAttachment)object3);
                    int n11 = 2;
                    float f11 = 2.8E-45f;
                    if (n10 == n11) break block6;
                    object3 = this.a;
                    n10 = PhotoViewAttachment.d((PhotoViewAttachment)object3);
                    n11 = 1065353216;
                    f11 = 1.0f;
                    if (n10 == 0 && (n10 = (int)(f9 == f11 ? 0 : (f9 > f11 ? 1 : -1))) >= 0) break block6;
                    object3 = this.a;
                    n10 = PhotoViewAttachment.d((PhotoViewAttachment)object3);
                    float f12 = -1.0f;
                    if (!(n10 == n8 && (n9 = f9 == f12 ? 0 : (f9 < f12 ? -1 : 1)) <= 0 || (n9 = PhotoViewAttachment.q((PhotoViewAttachment)(object2 = this.a))) == 0 && (n9 = (int)(f10 == f11 ? 0 : (f10 > f11 ? 1 : -1))) >= 0) && ((n9 = PhotoViewAttachment.q((PhotoViewAttachment)(object2 = this.a))) != n8 || (n9 = (int)(f10 == f12 ? 0 : (f10 < f12 ? -1 : 1))) > 0)) break block7;
                }
                if (object == null) {
                    return;
                }
                n9 = 0;
                f9 = 0.0f;
                object.requestDisallowInterceptTouchEvent(false);
                object2 = PhotoViewAttachment.u(this.a);
                PhotoViewAttachment photoViewAttachment = this.a;
                f10 = photoViewAttachment.M();
                object = PhotoViewAttachment.n(this.a);
                float f13 = ((b)object).d();
                object3 = PhotoViewAttachment.n(this.a);
                float f14 = ((b)object3).e();
                ((n)object2).e(f10, f13, f14);
                break block7;
            }
            if (object != null) {
                object.requestDisallowInterceptTouchEvent(n8 != 0);
            }
        }
    }

    public void c(float f9, float f10, float f11, float f12, float f13) {
        float f14;
        float f15;
        PhotoViewAttachment photoViewAttachment;
        float f16;
        Object object = PhotoViewAttachment.u(this.a);
        boolean n8 = ((n)object).h();
        if (n8) {
            return;
        }
        object = this.a;
        float f17 = ((PhotoViewAttachment)object).M();
        float f18 = f17 - (f16 = PhotoViewAttachment.h(photoViewAttachment = this.a));
        float f19 = f18 == 0.0f ? 0 : (f18 < 0.0f ? -1 : 1);
        if (f19 < 0 || (f15 = (f14 = f9 - (f17 = 1.0f)) == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1)) < 0) {
            PhotoViewAttachment.m(this.a);
            object = PhotoViewAttachment.p(this.a);
            ((Matrix)object).postScale(f9, f9, f10, f11);
            PhotoViewAttachment.p(this.a).postTranslate(f12, f13);
            PhotoViewAttachment photoViewAttachment2 = this.a;
            PhotoViewAttachment.w(photoViewAttachment2);
        }
    }

    public void d(float f9, float f10, float f11) {
        this.c(f9, f10, f11, 0.0f, 0.0f);
    }

    public void e(float f9, float f10, float f11, float f12) {
        Object object = this.a;
        Object object2 = PhotoViewAttachment.e((PhotoViewAttachment)object).getContext();
        Object object3 = new PhotoViewAttachment$FlingRunnable((PhotoViewAttachment)object, (Context)object2);
        PhotoViewAttachment.v((PhotoViewAttachment)object, (PhotoViewAttachment$FlingRunnable)object3);
        object = PhotoViewAttachment.c(this.a);
        object3 = this.a;
        object2 = PhotoViewAttachment.e((PhotoViewAttachment)object3);
        int n8 = PhotoViewAttachment.y((PhotoViewAttachment)object3, (ImageView)object2);
        object2 = this.a;
        ImageView imageView = PhotoViewAttachment.e((PhotoViewAttachment)object2);
        int n9 = PhotoViewAttachment.x((PhotoViewAttachment)object2, imageView);
        int n10 = (int)f11;
        int n11 = (int)f12;
        ((PhotoViewAttachment$FlingRunnable)object).fling(n8, n9, n10, n11);
        object = PhotoViewAttachment.e(this.a);
        object3 = PhotoViewAttachment.c(this.a);
        ((View)object).post((Runnable)object3);
    }
}

