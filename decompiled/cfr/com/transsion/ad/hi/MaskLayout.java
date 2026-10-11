/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.hi;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.transsion.ad.R$styleable;

public class MaskLayout
extends FrameLayout {
    Drawable a;
    Paint b;

    public MaskLayout(Context context) {
        this(context, null);
    }

    public MaskLayout(Context object, AttributeSet object2) {
        super((Context)object, (AttributeSet)object2);
        Object object3 = R$styleable.MaskLayout;
        object = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object3);
        int bl = R$styleable.MaskLayout_xhg_mask_drawable;
        this.a = object2 = ((TypedArray)object).getDrawable(bl);
        ((TypedArray)object).recycle();
        boolean bl2 = true;
        this.b = object = new Paint(bl2 ? 1 : 0);
        ((Paint)object).setFilterBitmap(bl2);
        object = this.b;
        object3 = (Object)PorterDuff.Mode.SRC_IN;
        object2 = new PorterDuffXfermode((PorterDuff.Mode)((Object)object3));
        ((Paint)object).setXfermode((Xfermode)object2);
        this.setWillNotDraw(false);
    }

    public void draw(Canvas canvas) {
        MaskLayout maskLayout = this;
        Drawable drawable2 = this.a;
        if (drawable2 != null) {
            Object object;
            int n8;
            Object object2;
            int n9;
            int n10;
            float f9;
            float f10;
            float f11;
            int n11 = this.getMeasuredWidth();
            int n12 = this.getMeasuredHeight();
            int n13 = Build.VERSION.SDK_INT;
            int n14 = 26;
            if (n13 >= n14) {
                f11 = n11;
                f10 = n12;
                f9 = 0.0f;
                n10 = 0;
                n9 = 0;
                object2 = canvas;
                canvas.saveLayer(0.0f, 0.0f, f11, f10, null);
            } else {
                float f12 = n11;
                float f13 = n12;
                int n15 = 31;
                n8 = 0;
                object = canvas;
                canvas.saveLayer(0.0f, 0.0f, f12, f13, null, n15);
            }
            object2 = maskLayout.a;
            n10 = this.getPaddingLeft();
            n9 = this.getPaddingTop();
            int n16 = this.getPaddingRight();
            n16 = n11 - n16;
            int n17 = this.getPaddingBottom();
            n17 = n12 - n17;
            ((Drawable)object2).setBounds(n10, n9, n16, n17);
            object2 = maskLayout.a;
            ((Drawable)object2).draw(canvas);
            if (n13 >= n14) {
                f10 = n11;
                f9 = n12;
                object = maskLayout.b;
                n9 = 0;
                n16 = 0;
                f11 = 0.0f;
                canvas.saveLayer(0.0f, 0.0f, f10, f9, (Paint)object);
            } else {
                f10 = n11;
                f9 = n12;
                object = maskLayout.b;
                n8 = 31;
                n9 = 0;
                n16 = 0;
                f11 = 0.0f;
                canvas.saveLayer(0.0f, 0.0f, f10, f9, (Paint)object, n8);
            }
            super.draw(canvas);
            canvas.restore();
            canvas.restore();
        } else {
            super.draw(canvas);
        }
    }
}

