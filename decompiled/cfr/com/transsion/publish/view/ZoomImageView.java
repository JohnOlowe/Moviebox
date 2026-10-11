/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.publish.view.ZoomImageView$a;
import com.transsion.publish.view.ZoomImageView$b;
import com.transsion.publish.view.ZoomImageView$c;

public class ZoomImageView
extends AppCompatImageView
implements ViewTreeObserver.OnGlobalLayoutListener {
    private boolean d = true;
    private float e;
    private float f;
    private float g;
    private Matrix h;
    private ScaleGestureDetector i;
    private GestureDetector j;
    private boolean k = false;
    private ValueAnimator l;
    private OverScroller m;
    private int n;
    private int o;
    private ValueAnimator p;
    private View.OnClickListener q;

    public ZoomImageView(Context context) {
        this(context, null);
    }

    public ZoomImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZoomImageView(Context context, AttributeSet object, int n8) {
        super(context, (AttributeSet)object, n8);
        object = ImageView.ScaleType.MATRIX;
        this.setScaleType((ImageView.ScaleType)((Object)object));
        super(context);
        this.m = object;
        super();
        this.h = object;
        Object object2 = new ZoomImageView$a(this);
        super(context, (ScaleGestureDetector.OnScaleGestureListener)object2);
        this.i = object;
        object2 = new ZoomImageView$b(this);
        super(context, (GestureDetector.OnGestureListener)object2);
        this.j = object;
    }

    static /* bridge */ /* synthetic */ int a(ZoomImageView zoomImageView) {
        return zoomImageView.n;
    }

    static /* bridge */ /* synthetic */ int b(ZoomImageView zoomImageView) {
        return zoomImageView.o;
    }

    static /* bridge */ /* synthetic */ Matrix c(ZoomImageView zoomImageView) {
        return zoomImageView.h;
    }

    static /* bridge */ /* synthetic */ View.OnClickListener d(ZoomImageView zoomImageView) {
        return zoomImageView.q;
    }

    static /* bridge */ /* synthetic */ OverScroller e(ZoomImageView zoomImageView) {
        return zoomImageView.m;
    }

    static /* bridge */ /* synthetic */ ValueAnimator f(ZoomImageView zoomImageView) {
        return zoomImageView.p;
    }

    static /* bridge */ /* synthetic */ void g(ZoomImageView zoomImageView, int n8) {
        zoomImageView.n = n8;
    }

    private float getDoubleDrowScale() {
        float f9;
        float f10;
        float f11;
        float f12 = this.getScale();
        float f13 = Math.abs(this.e - f12);
        int n8 = 1028443341;
        float f14 = 0.05f;
        float f15 = f13 - f14;
        float f16 = f15 == 0.0f ? 0 : (f15 < 0.0f ? -1 : 1);
        if (f16 < 0) {
            f12 = this.e;
        }
        if ((f16 = (f11 = (f13 = Math.abs(this.g - f12)) - f14) == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1)) < 0) {
            f12 = this.g;
        }
        if ((f16 = (f10 = (f13 = Math.abs(this.f - f12)) - f14) == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1)) < 0) {
            f12 = this.f;
        }
        if ((n8 = (int)((f9 = f12 - (f13 = this.g)) == 0.0f ? 0 : (f9 > 0.0f ? 1 : -1))) != 0) {
            float f17 = f12 == f13 ? 0 : (f12 < f13 ? -1 : 1);
            if (f17 < 0) {
                f17 = 1.0f;
                f12 = Float.MIN_VALUE;
            } else {
                f17 = 0.0f;
                f12 = 0.0f;
            }
            this.k = f17;
        } else {
            boolean bl = this.k;
            f13 = bl ? this.f : this.e;
        }
        return f13;
    }

    private RectF getMatrixRectF() {
        Drawable drawable2 = this.getDrawable();
        if (drawable2 == null) {
            return null;
        }
        float f9 = drawable2.getMinimumWidth();
        float f10 = drawable2.getMinimumHeight();
        RectF rectF = new RectF(0.0f, 0.0f, f9, f10);
        this.getImageMatrix().mapRect(rectF);
        return rectF;
    }

    private float getScale() {
        float[] fArray = new float[9];
        this.h.getValues(fArray);
        return fArray[0];
    }

    static /* bridge */ /* synthetic */ void h(ZoomImageView zoomImageView, int n8) {
        zoomImageView.o = n8;
    }

    static /* bridge */ /* synthetic */ void i(ZoomImageView zoomImageView, ValueAnimator valueAnimator) {
        zoomImageView.p = valueAnimator;
    }

    static /* bridge */ /* synthetic */ RectF j(ZoomImageView zoomImageView) {
        return zoomImageView.getMatrixRectF();
    }

    static /* bridge */ /* synthetic */ float k(ZoomImageView zoomImageView) {
        return zoomImageView.getScale();
    }

    static /* bridge */ /* synthetic */ void l(ZoomImageView zoomImageView, float f9, float f10) {
        zoomImageView.o(f9, f10);
    }

    static /* bridge */ /* synthetic */ void m(ZoomImageView zoomImageView, float f9, float f10) {
        zoomImageView.p(f9, f10);
    }

    static /* bridge */ /* synthetic */ void n(ZoomImageView zoomImageView) {
        zoomImageView.q();
    }

    private void o(float f9, float f10) {
        boolean bl;
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null && (bl = valueAnimator.isRunning())) {
            return;
        }
        float f11 = this.getDoubleDrowScale();
        this.r(f11, f9, f10);
    }

    private void p(float f9, float f10) {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        Matrix matrix;
        Object object = this.getDrawable();
        if (object == null) {
            return;
        }
        object = this.getMatrixRectF();
        float f16 = ((RectF)object).width();
        float f17 = this.getWidth();
        float f18 = f16 == f17 ? 0 : (f16 < f17 ? -1 : 1);
        f17 = 0.0f;
        if (f18 <= 0) {
            matrix = null;
            f9 = 0.0f;
        }
        if ((f15 = (f14 = (f13 = ((RectF)object).height()) - (f16 = (float)(f18 = (float)this.getHeight()))) == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1)) <= 0) {
            f10 = 0.0f;
        }
        if ((f15 = (f12 = f9 - 0.0f) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1)) == false && (f15 = (f11 = f10 - 0.0f) == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1)) == false) {
            return;
        }
        this.h.postTranslate(f9, f10);
        matrix = this.h;
        this.setImageMatrix(matrix);
        this.q();
    }

    /*
     * Unable to fully structure code
     */
    private void q() {
        block13: {
            var1_1 = this.getMatrixRectF();
            if (var1_1 == null) {
                return;
            }
            var2_2 = this.getWidth();
            var3_3 = this.getHeight();
            var4_4 = var1_1.width();
            var5_5 = var1_1.height();
            var6_6 = var1_1.left;
            var7_7 = var1_1.right;
            var8_8 = var1_1.top;
            var9_9 = var1_1.bottom;
            var10_10 = 0.0f;
            cfr_temp_0 = var6_6 - 0.0f;
            var11_11 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
            var12_12 = 2.0f;
            var13_13 = 1.0f;
            if (var11_11 <= 0) ** GOTO lbl29
            var14_14 = var2_2;
            cfr_temp_1 = var4_4 - var14_14;
            var15_15 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
            if (var15_15 > 0) {
                var14_14 = -var6_6;
            } else {
                while (true) {
                    var14_14 = var14_14 * var13_13 / var12_12;
                    var4_4 = var4_4 * var13_13 / var12_12 + var6_6;
                    var14_14 -= var4_4;
                    break block13;
                    break;
                }
lbl29:
                // 1 sources

                var14_14 = var2_2;
                cfr_temp_2 = var7_7 - var14_14;
                var11_11 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                if (var11_11 < 0) {
                    if ((var11_11 = var4_4 == var14_14 ? 0 : (var4_4 > var14_14 ? 1 : -1)) <= 0) ** continue;
                    var14_14 -= var7_7;
                } else {
                    var2_2 = 0;
                    var14_14 = 0.0f;
                }
            }
        }
        var16_16 = (cfr_temp_3 = var8_8 - 0.0f) == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
        if (var16_16 > 0) {
            var9_9 = var3_3;
            cfr_temp_4 = var5_5 - var9_9;
            if ((var3_3 = (int)(cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 > 0.0f ? 1 : -1))) > 0) {
                var10_10 = -var8_8;
            } else {
                var9_9 = var9_9 * var13_13 / var12_12;
                var5_5 = var5_5 * var13_13 / var12_12;
                var10_10 = var9_9 - (var8_8 += var5_5);
            }
        } else {
            var17_17 = var3_3;
            cfr_temp_5 = var9_9 - var17_17;
            var16_16 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 < 0.0f ? -1 : 1);
            if (var16_16 < 0) {
                var16_16 = var5_5 == var17_17 ? 0 : (var5_5 > var17_17 ? 1 : -1);
                if (var16_16 > 0) {
                    var10_10 = var17_17 - var9_9;
                } else {
                    var17_17 = var17_17 * var13_13 / var12_12;
                    var5_5 = var5_5 * var13_13 / var12_12;
                    var10_10 = var17_17 - (var8_8 += var5_5);
                }
            }
        }
        this.h.postTranslate(var14_14, var10_10);
        var1_1 = this.h;
        this.setImageMatrix((Matrix)var1_1);
    }

    private void r(float f9, float f10, float f11) {
        ValueAnimator valueAnimator;
        boolean bl;
        Object object = this.l;
        if (object != null && (bl = ((ValueAnimator)object).isRunning())) {
            return;
        }
        float f12 = this.getScale();
        float[] fArray = new float[]{f12, f9};
        this.l = valueAnimator = ValueAnimator.ofFloat(fArray);
        valueAnimator.setDuration(300L);
        valueAnimator = this.l;
        object = new AccelerateInterpolator();
        valueAnimator.setInterpolator((TimeInterpolator)object);
        valueAnimator = this.l;
        object = new ZoomImageView$c(this, f10, f11);
        valueAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener)object);
        this.l.start();
    }

    public boolean canScrollHorizontally(int n8) {
        int n9;
        RectF rectF = this.getMatrixRectF();
        int n10 = 0;
        if (rectF != null && (n9 = rectF.isEmpty()) == 0) {
            n9 = 1;
            if (n8 > 0) {
                float f9 = rectF.right;
                int n11 = this.getWidth() + n9;
                float f10 = n11;
                float f11 = f9 - f10;
                n8 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                if (n8 >= 0) {
                    n10 = n9;
                }
                return n10 != 0;
            }
            float f12 = rectF.left;
            int n12 = -1082130432;
            float f13 = -1.0f;
            float f14 = f12 - f13;
            n8 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
            if (n8 <= 0) {
                n10 = n9;
            }
        }
        return n10 != 0;
    }

    public boolean canScrollVertically(int n8) {
        int n9;
        RectF rectF = this.getMatrixRectF();
        int n10 = 0;
        if (rectF != null && (n9 = rectF.isEmpty()) == 0) {
            n9 = 1;
            if (n8 > 0) {
                float f9 = rectF.bottom;
                int n11 = this.getHeight() + n9;
                float f10 = n11;
                float f11 = f9 - f10;
                n8 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                if (n8 >= 0) {
                    n10 = n9;
                }
                return n10 != 0;
            }
            float f12 = rectF.top;
            int n12 = -1082130432;
            float f13 = -1.0f;
            float f14 = f12 - f13;
            n8 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
            if (n8 <= 0) {
                n10 = n9;
            }
        }
        return n10 != 0;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    public void onGlobalLayout() {
        int n8 = this.d;
        if (n8 != 0) {
            float f9;
            float f10;
            float f11;
            n8 = this.getWidth();
            int n9 = this.getHeight();
            Object object = this.getDrawable();
            if (object == null) {
                return;
            }
            int n10 = ((Drawable)object).getIntrinsicWidth();
            int n11 = ((Drawable)object).getIntrinsicHeight();
            float f12 = 1.0f;
            if (n10 > n8 && n11 <= n9) {
                f11 = (float)n8 * f12;
                f10 = n10;
                f11 /= f10;
            } else {
                f11 = f12;
            }
            if (n10 <= n8 && n11 > n9) {
                f11 = (float)n9 * f12;
                f10 = n11;
                f11 /= f10;
            }
            if (n10 <= n8 && n11 <= n9 || n10 >= n8 && n11 >= n9) {
                f11 = (float)n8 * f12;
                f10 = n10;
                f11 /= f10;
                f10 = (float)n9 * f12;
                f9 = n11;
                f11 = Math.min(f11, f10 /= f9);
            }
            this.e = f11;
            f10 = 2.0f;
            this.g = f9 = f11 * f10;
            f9 = 4.0f;
            this.f = f11 *= f9;
            float f13 = (float)n8 * f12 / f10;
            float f14 = n10 /= 2;
            f14 = f13 - f14;
            float f15 = (float)n9 * f12 / f10;
            float f16 = n11 /= 2;
            f16 = f15 - f16;
            Matrix matrix = this.h;
            matrix.postTranslate(f14, f16);
            object = this.h;
            f14 = this.e;
            ((Matrix)object).postScale(f14, f14, f13, f15);
            Matrix matrix2 = this.h;
            this.setImageMatrix(matrix2);
            n8 = 0;
            f13 = 0.0f;
            matrix2 = null;
            this.d = false;
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean bl = this.i.onTouchEvent(motionEvent);
        return this.j.onTouchEvent(motionEvent) | bl;
    }

    public void scale(ScaleGestureDetector object) {
        Drawable drawable2 = this.getDrawable();
        if (drawable2 == null) {
            return;
        }
        this.getScale();
        float f9 = ((ScaleGestureDetector)object).getScaleFactor();
        Matrix matrix = this.h;
        float f10 = ((ScaleGestureDetector)object).getFocusX();
        float f11 = ((ScaleGestureDetector)object).getFocusY();
        matrix.postScale(f9, f9, f10, f11);
        object = this.h;
        this.setImageMatrix((Matrix)object);
        this.q();
    }

    public void scaleEnd(ScaleGestureDetector scaleGestureDetector) {
        float f9 = this.getScale();
        float f10 = scaleGestureDetector.getScaleFactor() * f9;
        float f11 = f10 - (f9 = this.e);
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 < 0) {
            int n8 = this.getWidth() / 2;
            f10 = n8;
            f12 = this.getHeight() / 2;
            float f13 = f12;
            this.r(f9, f10, f13);
        } else {
            f9 = this.f;
            float f14 = f10 - f9;
            float f15 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
            if (f15 > 0) {
                f15 = this.getWidth() / 2;
                f10 = f15;
                f12 = this.getHeight() / 2;
                float f16 = f12;
                this.r(f9, f10, f16);
            }
        }
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.q = onClickListener;
    }
}

