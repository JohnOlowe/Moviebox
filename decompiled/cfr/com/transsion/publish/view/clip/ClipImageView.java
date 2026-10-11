/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.clip;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.transsion.publish.view.clip.BaseClipImageView;
import com.transsion.publish.view.clip.ClipImageView$a;

public class ClipImageView
extends BaseClipImageView
implements ScaleGestureDetector.OnScaleGestureListener,
View.OnTouchListener,
ViewTreeObserver.OnGlobalLayoutListener {
    public static float SCALE_MAX = 4.0f;
    private static float t = 2.0f;
    private float d = 1.0f;
    private boolean e = true;
    private final float[] f;
    private ScaleGestureDetector g;
    private final Matrix h;
    private GestureDetector i;
    private boolean j;
    private int k;
    private float l;
    private float m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;

    public ClipImageView(Context context) {
        this(context, null);
    }

    public ClipImageView(Context context, AttributeSet object) {
        super(context, (AttributeSet)object);
        object = new float[9];
        this.f = (float[])object;
        this.g = null;
        this.h = object = new Matrix();
        this.p = 16;
        object = ImageView.ScaleType.MATRIX;
        this.setScaleType((ImageView.ScaleType)((Object)object));
        ClipImageView$a clipImageView$a = new ClipImageView$a(this);
        object = new GestureDetector(context, clipImageView$a);
        this.i = object;
        object = new ScaleGestureDetector(context, this);
        this.g = object;
        this.setOnTouchListener(this);
    }

    static /* bridge */ /* synthetic */ float a(ClipImageView clipImageView) {
        return clipImageView.d;
    }

    static /* bridge */ /* synthetic */ boolean b(ClipImageView clipImageView) {
        return clipImageView.j;
    }

    static /* bridge */ /* synthetic */ Matrix c(ClipImageView clipImageView) {
        return clipImageView.h;
    }

    static /* bridge */ /* synthetic */ void d(ClipImageView clipImageView, boolean bl) {
        clipImageView.j = bl;
    }

    static /* bridge */ /* synthetic */ void e(ClipImageView clipImageView) {
        clipImageView.g();
    }

    static /* bridge */ /* synthetic */ float f() {
        return t;
    }

    private void g() {
        float f9;
        RectF rectF = this.getMatrixRectF();
        int n8 = this.getWidth();
        int n9 = this.getHeight();
        float f10 = rectF.width();
        double d9 = f10;
        double d10 = 0.01;
        int n10 = this.p;
        int n11 = n10 * 2;
        n11 = n8 - n11;
        double d11 = n11;
        double d12 = (d9 += d10) - d11;
        double d13 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
        float f11 = 0.0f;
        if (d13 >= 0) {
            f10 = rectF.left;
            float f12 = n10;
            float f13 = f10 - f12;
            n11 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
            if (n11 > 0) {
                f10 = -f10;
                f12 = n10;
                f10 += f12;
            } else {
                d13 = 0.0;
                f10 = 0.0f;
            }
            f12 = rectF.right;
            float f14 = n8 - n10;
            float f15 = f12 == f14 ? 0 : (f12 < f14 ? -1 : 1);
            if (f15 < 0) {
                f9 = n8 -= n10;
                f10 = f9 - f12;
            }
        } else {
            d13 = 0.0;
            f10 = 0.0f;
        }
        f9 = rectF.height();
        double d14 = (double)f9 + d10;
        n8 = this.s;
        int n12 = n8 * 2;
        d10 = n9 - n12;
        double d15 = d14 - d10;
        if ((n12 = (int)(d15 == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1))) >= 0) {
            float f16;
            float f17;
            float f18 = rectF.top;
            float f19 = n8;
            float f20 = f18 - f19;
            float f21 = f20 == 0.0f ? 0 : (f20 > 0.0f ? 1 : -1);
            if (f21 > 0) {
                f11 = -f18;
                f18 = n8;
                f11 += f18;
            }
            if ((n12 = (int)((f17 = (f16 = rectF.bottom) - (f18 = (float)(n9 - n8))) == 0.0f ? 0 : (f17 < 0.0f ? -1 : 1))) < 0) {
                f9 = n9 -= n8;
                f11 = f9 - f16;
            }
        }
        this.h.postTranslate(f10, f11);
    }

    private RectF getMatrixRectF() {
        Matrix matrix = this.h;
        RectF rectF = new RectF();
        Drawable drawable2 = this.getDrawable();
        if (drawable2 != null) {
            int n8 = drawable2.getIntrinsicWidth();
            float f9 = n8;
            int n9 = drawable2.getIntrinsicHeight();
            float f10 = n9;
            rectF.set(0.0f, 0.0f, f9, f10);
            matrix.mapRect(rectF);
        }
        return rectF;
    }

    private boolean h(float f9, float f10) {
        int n8;
        double d9;
        double d10;
        double d11;
        double d12;
        f9 *= f9;
        if ((d12 = (d11 = (d10 = Math.sqrt(f9 += (f10 *= f10))) - (d9 = (double)(n8 = this.k))) == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1)) >= 0) {
            d12 = 1.0;
            f9 = Float.MIN_VALUE;
        } else {
            d12 = 0.0;
            f9 = 0.0f;
        }
        return (boolean)d12;
    }

    public Bitmap clip() {
        return this.clip(null);
    }

    public Bitmap clip(Rect rect) {
        int n8 = this.getWidth();
        int n9 = this.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmap2 = Bitmap.createBitmap(n8, n9, config);
        Canvas canvas = new Canvas(bitmap2);
        this.draw(canvas);
        if (rect == null) {
            int n10 = this.p;
            n9 = this.s;
            int n11 = this.getWidth();
            int n12 = this.p * 2;
            n11 -= n12;
            n12 = this.getWidth();
            int n13 = this.p * 2;
            return Bitmap.createBitmap(bitmap2, n10, n9, n11, n12 -= n13);
        }
        n9 = rect.width();
        if (n9 > 0 && (n9 = rect.height()) > 0) {
            n9 = rect.left;
            int n14 = rect.top;
            int n15 = rect.width();
            int n16 = rect.height();
            return Bitmap.createBitmap(bitmap2, n9, n14, n15, n16);
        }
        return bitmap2;
    }

    public final float getScale() {
        Matrix matrix = this.h;
        float[] fArray = this.f;
        matrix.getValues(fArray);
        return this.f[0];
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
    }

    public void onGlobalLayout() {
        boolean bl = this.e;
        if (bl) {
            int n8;
            int n9;
            Object object = this.getDrawable();
            if (object == null) {
                return;
            }
            int n10 = this.q;
            if (n10 == 0) {
                n10 = this.getHeight();
                n9 = this.getWidth();
                n8 = this.p * 2;
                this.s = n10 = (n10 - (n9 -= n8)) / 2;
            } else {
                n10 = this.getWidth();
                n9 = this.q;
                this.p = n10 = (n10 - n9) / 2;
                n10 = this.getHeight();
                n9 = this.r;
                this.s = n10 = (n10 - n9) / 2;
            }
            float f9 = this.getWidth();
            float f10 = this.getHeight();
            n8 = ((Drawable)object).getIntrinsicWidth();
            float f11 = n8;
            float f12 = ((Drawable)object).getIntrinsicHeight();
            int n11 = this.getWidth();
            float f13 = n11;
            float f14 = this.p * 2;
            f13 = (f13 - f14) / f11;
            f14 = this.getHeight();
            float f15 = this.s * 2;
            f14 = (f14 - f15) / f12;
            this.d = f13 = Math.max(f13, f14);
            f14 = 2.0f;
            t = f13 * f14;
            SCALE_MAX = f15 = 4.0f * f13;
            Matrix matrix = this.h;
            f9 = (f9 - f11) / f14;
            f10 = (f10 - f12) / f14;
            matrix.postTranslate(f9, f10);
            object = this.h;
            n10 = this.getWidth() / 2;
            f9 = n10;
            n9 = this.getHeight() / 2;
            f10 = n9;
            ((Matrix)object).postScale(f13, f13, f9, f10);
            object = this.h;
            this.setImageMatrix((Matrix)object);
            bl = false;
            f12 = 0.0f;
            object = null;
            this.e = false;
        }
    }

    public boolean onScale(ScaleGestureDetector object) {
        float f9;
        float f10;
        float f11 = this.getScale();
        float f12 = ((ScaleGestureDetector)object).getScaleFactor();
        Drawable drawable2 = this.getDrawable();
        boolean bl = true;
        if (drawable2 == null) {
            return bl;
        }
        float f13 = SCALE_MAX;
        float f14 = f11 == f13 ? 0 : (f11 < f13 ? -1 : 1);
        float f15 = 1.0f;
        if (f14 < 0 && (f14 = f12 == f15 ? 0 : (f12 > f15 ? 1 : -1)) > 0 || (f14 = (f10 = f11 - (f9 = this.d)) == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1)) > 0 && (f14 = f12 == f15 ? 0 : (f12 < f15 ? -1 : 1)) < 0) {
            float f16;
            f9 = f12 * f11;
            f15 = this.d;
            float f17 = f9 - f15;
            f14 = f17 == 0.0f ? 0 : (f17 < 0.0f ? -1 : 1);
            if (f14 < 0) {
                f12 = f15 / f11;
            }
            if ((f14 = (f16 = (f9 = f12 * f11) - f13) == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1)) > 0) {
                f12 = f13 / f11;
            }
            Matrix matrix = this.h;
            f13 = ((ScaleGestureDetector)object).getFocusX();
            float f18 = ((ScaleGestureDetector)object).getFocusY();
            matrix.postScale(f12, f12, f13, f18);
            this.g();
            object = this.h;
            this.setImageMatrix((Matrix)object);
        }
        return bl;
    }

    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    public boolean onTouch(View object, MotionEvent object2) {
        int n8;
        block9: {
            block7: {
                float f9;
                int n9;
                float f10;
                int n10;
                float f11;
                float f12;
                float f13;
                Object object3;
                float f14;
                float f15;
                block8: {
                    object = this.i;
                    boolean n11 = ((GestureDetector)object).onTouchEvent((MotionEvent)object2);
                    n8 = 1;
                    if (n11) {
                        return n8 != 0;
                    }
                    object = this.g;
                    ((ScaleGestureDetector)object).onTouchEvent((MotionEvent)object2);
                    int n12 = ((MotionEvent)object2).getPointerCount();
                    f15 = 0.0f;
                    f14 = 0.0f;
                    object3 = null;
                    f13 = 0.0f;
                    f12 = 0.0f;
                    f11 = 0.0f;
                    for (n10 = 0; n10 < n12; ++n10) {
                        f10 = ((MotionEvent)object2).getX(n10);
                        f12 += f10;
                        f10 = ((MotionEvent)object2).getY(n10);
                        f11 += f10;
                    }
                    f13 = n12;
                    f12 /= f13;
                    f11 /= f13;
                    n10 = this.o;
                    if (n12 != n10) {
                        this.n = false;
                        this.l = f12;
                        this.m = f11;
                    }
                    this.o = n12;
                    int n13 = ((MotionEvent)object2).getAction();
                    if (n13 == n8) break block7;
                    n9 = 2;
                    f9 = 2.8E-45f;
                    if (n13 == n9) break block8;
                    n9 = 3;
                    f9 = 4.2E-45f;
                    if (n13 == n9) break block7;
                    break block9;
                }
                float f16 = this.l;
                f16 = f12 - f16;
                f15 = this.m;
                f15 = f11 - f15;
                n10 = this.n ? 1 : 0;
                if (n10 == 0) {
                    n10 = this.h(f16, f15) ? 1 : 0;
                    this.n = n10;
                }
                if ((n10 = (int)(this.n ? 1 : 0)) != 0 && (object3 = this.getDrawable()) != null) {
                    object3 = this.getMatrixRectF();
                    f10 = ((RectF)object3).width();
                    int n14 = this.getWidth();
                    int n15 = this.p * n9;
                    float f17 = n14 -= n15;
                    float f18 = f10 - f17;
                    float f19 = f18 == 0.0f ? 0 : (f18 < 0.0f ? -1 : 1);
                    if (f19 <= 0) {
                        boolean bl = false;
                        object = null;
                        f16 = 0.0f;
                    }
                    f13 = ((RectF)object3).height();
                    f19 = this.getHeight();
                    n14 = this.s * n9;
                    f9 = f19 -= n14;
                    float f20 = f13 - f9;
                    if ((n9 = (int)(f20 == 0.0f ? 0 : (f20 < 0.0f ? -1 : 1))) > 0) {
                        f14 = f15;
                    }
                    object2 = this.h;
                    ((Matrix)object2).postTranslate(f16, f14);
                    this.g();
                    object = this.h;
                    this.setImageMatrix((Matrix)object);
                }
                this.l = f12;
                this.m = f11;
                break block9;
            }
            this.o = 0;
        }
        return n8 != 0;
    }

    public void setCropWH(int n8, int n9) {
        this.q = n8;
        this.r = n9;
    }
}

