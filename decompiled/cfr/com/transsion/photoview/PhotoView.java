/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.photoview.PhotoViewAttachment;
import com.transsion.photoview.d;
import com.transsion.photoview.e;
import com.transsion.photoview.f;
import com.transsion.photoview.g;
import com.transsion.photoview.h;
import com.transsion.photoview.i;
import com.transsion.photoview.j;
import com.transsion.photoview.k;

public class PhotoView
extends AppCompatImageView {
    private PhotoViewAttachment d;
    private ImageView.ScaleType e;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int n8) {
        super(context, attributeSet, n8);
        this.a();
    }

    private void a() {
        Object object;
        this.d = object = new PhotoViewAttachment(this);
        object = ImageView.ScaleType.MATRIX;
        super.setScaleType((ImageView.ScaleType)((Object)object));
        object = this.e;
        if (object != null) {
            this.setScaleType((ImageView.ScaleType)((Object)object));
            object = null;
            this.e = null;
        }
    }

    public PhotoViewAttachment getAttachment() {
        return this.d;
    }

    public void getDisplayMatrix(Matrix matrix) {
        this.d.C(matrix);
    }

    public RectF getDisplayRect() {
        return this.d.D();
    }

    public Matrix getImageMatrix() {
        return this.d.G();
    }

    public float getMaximumScale() {
        return this.d.J();
    }

    public float getMediumScale() {
        return this.d.K();
    }

    public float getMinimumScale() {
        return this.d.L();
    }

    public float getScale() {
        return this.d.M();
    }

    public ImageView.ScaleType getScaleType() {
        return this.d.N();
    }

    public void getSuppMatrix(Matrix matrix) {
        this.d.O(matrix);
    }

    public boolean isZoomable() {
        return this.d.R();
    }

    public void setAllowParentInterceptOnEdge(boolean bl) {
        this.d.T(bl);
    }

    public boolean setDisplayMatrix(Matrix matrix) {
        return this.d.U(matrix);
    }

    protected boolean setFrame(int n8, int n9, int n10, int n11) {
        if ((n8 = (int)(super.setFrame(n8, n9, n10, n11) ? 1 : 0)) != 0) {
            PhotoViewAttachment photoViewAttachment = this.d;
            photoViewAttachment.t0();
        }
        return n8 != 0;
    }

    public void setImageDrawable(Drawable object) {
        super.setImageDrawable((Drawable)object);
        object = this.d;
        if (object != null) {
            ((PhotoViewAttachment)object).t0();
        }
    }

    public void setImageResource(int n8) {
        super.setImageResource(n8);
        PhotoViewAttachment photoViewAttachment = this.d;
        if (photoViewAttachment != null) {
            photoViewAttachment.t0();
        }
    }

    public void setImageURI(Uri object) {
        super.setImageURI((Uri)object);
        object = this.d;
        if (object != null) {
            ((PhotoViewAttachment)object).t0();
        }
    }

    public void setMaximumScale(float f9) {
        this.d.W(f9);
    }

    public void setMediumScale(float f9) {
        this.d.X(f9);
    }

    public void setMinimumScale(float f9) {
        this.d.Y(f9);
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.d.Z(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.d.a0(onDoubleTapListener);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.d.b0(onLongClickListener);
    }

    public void setOnMatrixChangeListener(d d9) {
        this.d.c0(d9);
    }

    public void setOnOutsidePhotoTapListener(e e9) {
        this.d.d0(e9);
    }

    public void setOnPhotoTapListener(f f9) {
        this.d.e0(f9);
    }

    public void setOnScaleChangeListener(g g9) {
        this.d.f0(g9);
    }

    public void setOnSingleFlingListener(h h9) {
        this.d.g0(h9);
    }

    public void setOnViewDragListener(j j8) {
        this.d.h0(j8);
    }

    public void setOnViewTapListener(k k8) {
        this.d.i0(k8);
    }

    public void setRotationBy(float f9) {
        this.d.j0(f9);
    }

    public void setRotationTo(float f9) {
        this.d.k0(f9);
    }

    public void setScale(float f9) {
        this.d.l0(f9);
    }

    public void setScale(float f9, float f10, float f11, boolean bl) {
        this.d.m0(f9, f10, f11, bl);
    }

    public void setScale(float f9, boolean bl) {
        this.d.n0(f9, bl);
    }

    public void setScaleLevels(float f9, float f10, float f11) {
        this.d.o0(f9, f10, f11);
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        PhotoViewAttachment photoViewAttachment = this.d;
        if (photoViewAttachment == null) {
            this.e = scaleType;
        } else {
            photoViewAttachment.p0(scaleType);
        }
    }

    public void setSlideUpAndDownListener(i i8) {
        this.d.q0(i8);
    }

    public boolean setSuppMatrix(Matrix matrix) {
        return this.d.U(matrix);
    }

    public void setZoomTransitionDuration(int n8) {
        this.d.r0(n8);
    }

    public void setZoomable(boolean bl) {
        this.d.s0(bl);
    }
}

