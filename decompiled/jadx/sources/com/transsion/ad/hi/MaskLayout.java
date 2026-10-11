package com.transsion.ad.hi;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.transsion.ad.R$styleable;

/* compiled from: source */
public class MaskLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    Drawable f51479a;

    /* renamed from: b  reason: collision with root package name */
    Paint f51480b;

    public MaskLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public void draw(Canvas canvas) {
        if (this.f51479a != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 26) {
                canvas.saveLayer(0.0f, 0.0f, (float) measuredWidth, (float) measuredHeight, (Paint) null);
            } else {
                canvas.saveLayer(0.0f, 0.0f, (float) measuredWidth, (float) measuredHeight, (Paint) null, 31);
            }
            this.f51479a.setBounds(getPaddingLeft(), getPaddingTop(), measuredWidth - getPaddingRight(), measuredHeight - getPaddingBottom());
            this.f51479a.draw(canvas);
            if (i11 >= 26) {
                canvas.saveLayer(0.0f, 0.0f, (float) measuredWidth, (float) measuredHeight, this.f51480b);
            } else {
                canvas.saveLayer(0.0f, 0.0f, (float) measuredWidth, (float) measuredHeight, this.f51480b, 31);
            }
            super.draw(canvas);
            canvas.restore();
            canvas.restore();
            return;
        }
        Canvas canvas2 = canvas;
        super.draw(canvas);
    }

    public MaskLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaskLayout);
        this.f51479a = obtainStyledAttributes.getDrawable(R$styleable.MaskLayout_xhg_mask_drawable);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f51480b = paint;
        paint.setFilterBitmap(true);
        this.f51480b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        setWillNotDraw(false);
    }
}
