/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.google.zxing.k;
import com.journeyapps.barcodescanner.CameraPreview;
import com.journeyapps.barcodescanner.ViewfinderView;
import com.transsion.baseui.R$styleable;
import java.util.Iterator;
import xe.q;

public class ORQrCodeViewfinderView
extends ViewfinderView {
    public static final long INT_ANIMATION_DELAY = 12L;
    public Paint mBitmapPaint;
    public int mLineColor;
    public float mLineDepth;
    public float mLineRate = 0.1f;
    public LinearGradient mLinearGradient;
    public float[] mPositions;
    public float mScanFrameHeight;
    public float mScanFrameWidth;
    public int[] mScanLineColor;
    public float mScanLineDepth;
    public float mScanLineDy;
    public int mScanLinePosition;

    public ORQrCodeViewfinderView(Context object, AttributeSet object2) {
        super((Context)object, (AttributeSet)object2);
        float f9;
        float[] fArray;
        float f10;
        float f11;
        float f12;
        int n8 = 4;
        this.mLineDepth = f12 = (float)this.b(n8);
        this.mScanLinePosition = 0;
        this.mScanLineDepth = f11 = (float)this.b(n8);
        n8 = 3;
        this.mScanLineDy = f10 = (float)this.b(n8);
        float[] fArray2 = fArray = new float[n8];
        fArray[0] = 0.0f;
        fArray2[1] = 0.5f;
        fArray2[2] = 1.0f;
        this.mPositions = fArray;
        n8 = -256;
        int[] nArray = new int[]{0, n8, 0};
        this.mScanLineColor = nArray;
        nArray = R$styleable.ORQrCodeViewfinderView;
        object = ((Context)object).obtainStyledAttributes((AttributeSet)object2, nArray);
        int n9 = R$styleable.ORQrCodeViewfinderView_lineColor;
        this.mLineColor = n9 = ((TypedArray)object).getColor(n9, n8);
        object2 = this.mScanLineColor;
        int bl = R$styleable.ORQrCodeViewfinderView_cornerColor;
        n8 = ((TypedArray)object).getColor(bl, n8);
        boolean bl2 = true;
        object2[bl2] = n8;
        n9 = R$styleable.ORQrCodeViewfinderView_scanFrameWidth;
        n8 = 160;
        f10 = this.b(n8);
        this.mScanFrameWidth = f9 = ((TypedArray)object).getDimension(n9, f10);
        n9 = R$styleable.ORQrCodeViewfinderView_scanFrameHeight;
        f11 = this.b(n8);
        this.mScanFrameHeight = f9 = ((TypedArray)object).getDimension(n9, f11);
        ((TypedArray)object).recycle();
        this.mBitmapPaint = object = new Paint();
        ((Paint)object).setAntiAlias(bl2);
    }

    private int b(int n8) {
        float f9 = this.getContext().getResources().getDisplayMetrics().density;
        return (int)((float)n8 * f9 + 0.5f);
    }

    protected void a() {
        Object object = this.k;
        if (object == null) {
            return;
        }
        float f9 = this.mScanFrameWidth;
        int n8 = (int)f9;
        float f10 = this.mScanFrameHeight;
        int n9 = (int)f10;
        q q8 = new q(n8, n9);
        ((CameraPreview)object).setFramingRectSize(q8);
        object = this.k.getFramingRect();
        q8 = this.k.getPreviewSize();
        if (object != null && q8 != null) {
            this.l = object;
            this.m = q8;
        }
    }

    public void onDraw(Canvas object) {
        Object object2;
        this.a();
        Rect rect = this.l;
        if (rect != null && (object2 = this.m) != null) {
            int n8 = this.getWidth();
            int n9 = this.getHeight();
            Iterator iterator = this.a;
            Object object3 = this.b;
            int n10 = object3 != null ? this.d : this.c;
            ((Paint)((Object)iterator)).setColor(n10);
            float f9 = n8;
            float f10 = rect.top;
            Object object4 = this.a;
            int n11 = 0;
            Object object5 = object;
            float f11 = f9;
            ((Canvas)object).drawRect(0.0f, 0.0f, f9, f10, (Paint)object4);
            float f12 = rect.top;
            float f13 = rect.left;
            f11 = rect.bottom + 1;
            Object object6 = this.a;
            int n12 = 0;
            object3 = object;
            ((Canvas)object).drawRect(0.0f, f12, f13, f11, (Paint)object6);
            f12 = rect.right + 1;
            f13 = rect.top;
            f10 = rect.bottom + 1;
            object4 = this.a;
            f11 = f9;
            ((Canvas)object).drawRect(f12, f13, f9, f10, (Paint)object4);
            f13 = rect.bottom + 1;
            f10 = n9;
            object4 = this.a;
            int n13 = 0;
            ((Canvas)object).drawRect(0.0f, f13, f9, f10, (Paint)object4);
            object2 = this.a;
            n9 = this.mLineColor;
            ((Paint)object2).setColor(n9);
            n8 = rect.left;
            float f14 = n8;
            float f15 = rect.top;
            f9 = n8;
            float f16 = rect.width();
            float f17 = this.mLineRate;
            f16 *= f17;
            f17 = f9 + f16;
            f9 = rect.top;
            f16 = this.mLineDepth;
            f12 = f9 + f16;
            Paint paint = this.a;
            Object object7 = object;
            ((Canvas)object).drawRect(f14, f15, f17, f12, paint);
            n8 = rect.left;
            f14 = n8;
            n9 = rect.top;
            f15 = n9;
            f9 = n8;
            f17 = this.mLineDepth + f9;
            f9 = n9;
            f16 = rect.height();
            f12 = this.mLineRate;
            f16 *= f12;
            f12 = f9 + f16;
            paint = this.a;
            ((Canvas)object).drawRect(f14, f15, f17, f12, paint);
            f9 = rect.right;
            f16 = rect.width();
            f14 = this.mLineRate;
            f15 = f9 - (f16 *= f14);
            n8 = rect.top;
            f17 = n8;
            f12 = rect.right;
            f9 = n8;
            f16 = this.mLineDepth;
            f13 = f9 + f16;
            Paint paint2 = this.a;
            iterator = object;
            ((Canvas)object).drawRect(f15, f17, f12, f13, paint2);
            n8 = rect.right;
            f16 = n8;
            f14 = this.mLineDepth;
            f17 = f16 - f14;
            n9 = rect.top;
            f12 = n9;
            f13 = n8;
            f9 = n9;
            f16 = rect.height();
            f14 = this.mLineRate;
            f11 = f9 + (f16 *= f14);
            object6 = this.a;
            ((Canvas)object).drawRect(f17, f12, f13, f11, (Paint)object6);
            n8 = rect.left;
            f14 = n8;
            f16 = rect.bottom;
            f15 = this.mLineDepth;
            f15 = f16 - f15;
            f9 = n8;
            f16 = rect.width();
            f17 = this.mLineRate;
            f16 *= f17;
            f17 = f9 + f16;
            f12 = rect.bottom;
            paint = this.a;
            ((Canvas)object).drawRect(f14, f15, f17, f12, paint);
            f14 = rect.left;
            f9 = rect.bottom;
            f16 = rect.height();
            f15 = this.mLineRate;
            f16 *= f15;
            f15 = f9 - f16;
            f9 = rect.left;
            f16 = this.mLineDepth;
            f17 = f9 + f16;
            f12 = rect.bottom;
            paint = this.a;
            ((Canvas)object).drawRect(f14, f15, f17, f12, paint);
            f9 = rect.right;
            f16 = rect.width();
            f14 = this.mLineRate;
            f15 = f9 - (f16 *= f14);
            n8 = rect.bottom;
            f16 = n8;
            f14 = this.mLineDepth;
            f17 = f16 - f14;
            f12 = rect.right;
            f13 = n8;
            paint2 = this.a;
            ((Canvas)object).drawRect(f15, f17, f12, f13, paint2);
            f9 = rect.right;
            f16 = this.mLineDepth;
            f15 = f9 - f16;
            f9 = rect.bottom;
            f16 = rect.height();
            f14 = this.mLineRate;
            f17 = f9 - (f16 *= f14);
            f12 = rect.right;
            n8 = rect.bottom;
            f13 = n8;
            paint2 = this.a;
            ((Canvas)object).drawRect(f15, f17, f12, f13, paint2);
            object2 = this.b;
            n9 = 0;
            f16 = 0.0f;
            object7 = null;
            int n14 = 160;
            f14 = 2.24E-43f;
            if (object2 != null) {
                this.a.setAlpha(n14);
                object2 = this.b;
                iterator = this.a;
                ((Canvas)object).drawBitmap((Bitmap)object2, null, rect, (Paint)((Object)iterator));
            } else {
                f9 = this.mScanLinePosition;
                f15 = this.mScanLineDy;
                this.mScanLinePosition = n8 = (int)(f9 += f15);
                n10 = rect.height();
                if (n8 >= n10) {
                    n8 = 0;
                    f9 = 0.0f;
                    object2 = null;
                    this.mScanLinePosition = 0;
                }
                f17 = rect.left;
                n10 = rect.top;
                n13 = this.mScanLinePosition;
                f13 = n10 + n13;
                int n15 = rect.right;
                f11 = n15;
                f10 = n10 + n13;
                object4 = this.mScanLineColor;
                Object object8 = this.mPositions;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                object3 = object2;
                f12 = f13;
                f13 = f11;
                f11 = f10;
                object6 = object4;
                object4 = object8;
                object8 = (Object)tileMode;
                this.mLinearGradient = object2 = new LinearGradient(f17, f12, f13, f10, (int[])object6, (float[])object4, tileMode);
                this.a.setShader((Shader)object2);
                f17 = rect.left;
                n8 = rect.top;
                n10 = this.mScanLinePosition;
                n13 = n8 + n10;
                f12 = n13;
                n11 = rect.right;
                f13 = n11;
                f9 = n8 + n10;
                f15 = this.mScanLineDepth;
                f11 = f9 + f15;
                object6 = this.a;
                object3 = object;
                ((Canvas)object).drawRect(f17, f12, f13, f11, (Paint)object6);
                object2 = this.a;
                ((Paint)object2).setShader(null);
                n8 = this.getWidth();
                f9 = n8;
                object7 = this.m;
                f16 = ((q)object7).a;
                f9 /= f16;
                n9 = this.getHeight();
                f16 = n9;
                f15 = this.m.b;
                f16 /= f15;
                object3 = this.j;
                n10 = object3.isEmpty() ? 1 : 0;
                if (n10 == 0) {
                    object3 = this.a;
                    f17 = 1.12E-43f;
                    ((Paint)object3).setAlpha(80);
                    object3 = this.a;
                    n12 = this.f;
                    ((Paint)object3).setColor(n12);
                    object3 = this.j.iterator();
                    while ((n12 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                        object5 = (k)object3.next();
                        n13 = (int)(((k)object5).c() * f9);
                        f12 = n13;
                        n12 = (int)(((k)object5).d() * f16);
                        f17 = n12;
                        paint = this.a;
                        n15 = 0x40400000;
                        f11 = 3.0f;
                        ((Canvas)object).drawCircle(f12, f17, f11, paint);
                    }
                    object3 = this.j;
                    object3.clear();
                }
                if ((n10 = (int)((object3 = this.i).isEmpty() ? 1 : 0)) == 0) {
                    object3 = this.a;
                    ((Paint)object3).setAlpha(n14);
                    iterator = this.a;
                    n10 = this.f;
                    ((Paint)((Object)iterator)).setColor(n10);
                    iterator = this.i.iterator();
                    while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                        object3 = (k)iterator.next();
                        n12 = (int)(((k)object3).c() * f9);
                        f17 = n12;
                        n10 = (int)(((k)object3).d() * f16);
                        f15 = n10;
                        n13 = 0x40C00000;
                        f12 = 6.0f;
                        paint = this.a;
                        ((Canvas)object).drawCircle(f17, f15, f12, paint);
                    }
                    object = this.i;
                    this.i = object2 = this.j;
                    this.j = object;
                    object2.clear();
                }
            }
            n10 = rect.left + -6;
            n12 = rect.top + -6;
            n13 = rect.right + 6;
            int n16 = rect.bottom;
            n11 = n16 + 6;
            long l8 = 12;
            object2 = this;
            this.postInvalidateDelayed(l8, n10, n12, n13, n11);
        }
    }
}

