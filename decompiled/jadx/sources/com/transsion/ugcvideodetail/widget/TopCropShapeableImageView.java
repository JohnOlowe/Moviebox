package com.transsion.ugcvideodetail.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.ugcvideodetail.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/transsion/ugcvideodetail/widget/TopCropShapeableImageView;", "Lcom/google/android/material/imageview/ShapeableImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "i", "()V", "dp", "j", "(I)I", "setMaxHeightDp", "(I)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "l", "t", "r", "b", "", "setFrame", "(IIII)Z", "w", "I", "maxHeightPx", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TopCropShapeableImageView extends ShapeableImageView {

    /* renamed from: w  reason: collision with root package name */
    private int f68615w;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopCropShapeableImageView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void i() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.getIntrinsicHeight();
            float width = ((float) getWidth()) / ((float) drawable.getIntrinsicWidth());
            Matrix matrix = new Matrix();
            matrix.postScale(width, width);
            matrix.postTranslate(0.0f, 0.0f);
            setImageMatrix(matrix);
        }
    }

    private final int j(int i11) {
        return (int) TypedValue.applyDimension(1, (float) i11, getResources().getDisplayMetrics());
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i11, int i12) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onMeasure(i11, i12);
            return;
        }
        float size = (float) View.MeasureSpec.getSize(i11);
        int intrinsicHeight = (int) (((float) drawable.getIntrinsicHeight()) * (size / ((float) drawable.getIntrinsicWidth())));
        int i13 = this.f68615w;
        if (intrinsicHeight > i13) {
            intrinsicHeight = i13;
        }
        setMeasuredDimension((int) size, intrinsicHeight);
    }

    /* access modifiers changed from: protected */
    public boolean setFrame(int i11, int i12, int i13, int i14) {
        i();
        return super.setFrame(i11, i12, i13, i14);
    }

    public final void setMaxHeightDp(int i11) {
        this.f68615w = j(i11);
        requestLayout();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopCropShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TopCropShapeableImageView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopCropShapeableImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        setScaleType(ImageView.ScaleType.MATRIX);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TopCropImageView);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f68615w = obtainStyledAttributes.getDimensionPixelSize(R$styleable.TopCropImageView_maxHeightDp, j(200));
        obtainStyledAttributes.recycle();
    }
}
