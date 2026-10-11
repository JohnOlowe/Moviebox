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

/* compiled from: source */
public class PhotoView extends AppCompatImageView {

    /* renamed from: d  reason: collision with root package name */
    private PhotoViewAttachment f56742d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView.ScaleType f56743e;

    public PhotoView(Context context) {
        this(context, (AttributeSet) null);
    }

    private void a() {
        this.f56742d = new PhotoViewAttachment(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f56743e;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f56743e = null;
        }
    }

    public PhotoViewAttachment getAttachment() {
        return this.f56742d;
    }

    public void getDisplayMatrix(Matrix matrix) {
        this.f56742d.C(matrix);
    }

    public RectF getDisplayRect() {
        return this.f56742d.D();
    }

    public Matrix getImageMatrix() {
        return this.f56742d.G();
    }

    public float getMaximumScale() {
        return this.f56742d.J();
    }

    public float getMediumScale() {
        return this.f56742d.K();
    }

    public float getMinimumScale() {
        return this.f56742d.L();
    }

    public float getScale() {
        return this.f56742d.M();
    }

    public ImageView.ScaleType getScaleType() {
        return this.f56742d.N();
    }

    public void getSuppMatrix(Matrix matrix) {
        this.f56742d.O(matrix);
    }

    public boolean isZoomable() {
        return this.f56742d.R();
    }

    public void setAllowParentInterceptOnEdge(boolean z10) {
        this.f56742d.T(z10);
    }

    public boolean setDisplayMatrix(Matrix matrix) {
        return this.f56742d.U(matrix);
    }

    /* access modifiers changed from: protected */
    public boolean setFrame(int i11, int i12, int i13, int i14) {
        boolean frame = super.setFrame(i11, i12, i13, i14);
        if (frame) {
            this.f56742d.t0();
        }
        return frame;
    }

    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        PhotoViewAttachment photoViewAttachment = this.f56742d;
        if (photoViewAttachment != null) {
            photoViewAttachment.t0();
        }
    }

    public void setImageResource(int i11) {
        super.setImageResource(i11);
        PhotoViewAttachment photoViewAttachment = this.f56742d;
        if (photoViewAttachment != null) {
            photoViewAttachment.t0();
        }
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        PhotoViewAttachment photoViewAttachment = this.f56742d;
        if (photoViewAttachment != null) {
            photoViewAttachment.t0();
        }
    }

    public void setMaximumScale(float f11) {
        this.f56742d.W(f11);
    }

    public void setMediumScale(float f11) {
        this.f56742d.X(f11);
    }

    public void setMinimumScale(float f11) {
        this.f56742d.Y(f11);
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f56742d.Z(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f56742d.a0(onDoubleTapListener);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f56742d.b0(onLongClickListener);
    }

    public void setOnMatrixChangeListener(d dVar) {
        this.f56742d.c0(dVar);
    }

    public void setOnOutsidePhotoTapListener(e eVar) {
        this.f56742d.d0(eVar);
    }

    public void setOnPhotoTapListener(f fVar) {
        this.f56742d.e0(fVar);
    }

    public void setOnScaleChangeListener(g gVar) {
        this.f56742d.f0(gVar);
    }

    public void setOnSingleFlingListener(h hVar) {
        this.f56742d.g0(hVar);
    }

    public void setOnViewDragListener(j jVar) {
        this.f56742d.h0(jVar);
    }

    public void setOnViewTapListener(k kVar) {
        this.f56742d.i0(kVar);
    }

    public void setRotationBy(float f11) {
        this.f56742d.j0(f11);
    }

    public void setRotationTo(float f11) {
        this.f56742d.k0(f11);
    }

    public void setScale(float f11) {
        this.f56742d.l0(f11);
    }

    public void setScaleLevels(float f11, float f12, float f13) {
        this.f56742d.o0(f11, f12, f13);
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        PhotoViewAttachment photoViewAttachment = this.f56742d;
        if (photoViewAttachment == null) {
            this.f56743e = scaleType;
        } else {
            photoViewAttachment.p0(scaleType);
        }
    }

    public void setSlideUpAndDownListener(i iVar) {
        this.f56742d.q0(iVar);
    }

    public boolean setSuppMatrix(Matrix matrix) {
        return this.f56742d.U(matrix);
    }

    public void setZoomTransitionDuration(int i11) {
        this.f56742d.r0(i11);
    }

    public void setZoomable(boolean z10) {
        this.f56742d.s0(z10);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setScale(float f11, boolean z10) {
        this.f56742d.n0(f11, z10);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a();
    }

    public void setScale(float f11, float f12, float f13, boolean z10) {
        this.f56742d.m0(f11, f12, f13, z10);
    }
}
