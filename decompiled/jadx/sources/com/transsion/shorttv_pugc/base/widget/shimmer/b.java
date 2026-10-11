package com.transsion.shorttv_pugc.base.widget.shimmer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: source */
public final class b extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f66144a = new a();

    /* renamed from: b  reason: collision with root package name */
    private final Paint f66145b;

    /* renamed from: c  reason: collision with root package name */
    private final Rect f66146c;

    /* renamed from: d  reason: collision with root package name */
    private final Matrix f66147d;

    /* renamed from: e  reason: collision with root package name */
    private ValueAnimator f66148e;

    /* renamed from: f  reason: collision with root package name */
    private a f66149f;

    /* compiled from: source */
    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.invalidateSelf();
        }
    }

    public b() {
        Paint paint = new Paint();
        this.f66145b = paint;
        this.f66146c = new Rect();
        this.f66147d = new Matrix();
        paint.setAntiAlias(true);
    }

    private float c(float f11, float f12, float f13) {
        return f11 + ((f12 - f11) * f13);
    }

    /* JADX WARNING: type inference failed for: r11v0, types: [android.graphics.Shader] */
    /* JADX WARNING: type inference failed for: r12v1, types: [android.graphics.RadialGradient] */
    /* JADX WARNING: type inference failed for: r3v9, types: [android.graphics.LinearGradient] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i() {
        /*
            r19 = this;
            r0 = r19
            android.graphics.Rect r1 = r19.getBounds()
            int r2 = r1.width()
            int r1 = r1.height()
            if (r2 == 0) goto L_0x0078
            if (r1 == 0) goto L_0x0078
            com.transsion.shorttv_pugc.base.widget.shimmer.a r3 = r0.f66149f
            if (r3 != 0) goto L_0x0017
            goto L_0x0078
        L_0x0017:
            int r2 = r3.d(r2)
            com.transsion.shorttv_pugc.base.widget.shimmer.a r3 = r0.f66149f
            int r1 = r3.a(r1)
            com.transsion.shorttv_pugc.base.widget.shimmer.a r3 = r0.f66149f
            int r4 = r3.f66128g
            r5 = 1
            if (r4 == r5) goto L_0x004c
            int r3 = r3.f66125d
            r4 = 0
            if (r3 == r5) goto L_0x0032
            r6 = 3
            if (r3 != r6) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r5 = r4
        L_0x0032:
            if (r5 == 0) goto L_0x0035
            r2 = r4
        L_0x0035:
            if (r5 == 0) goto L_0x0038
            goto L_0x0039
        L_0x0038:
            r1 = r4
        L_0x0039:
            android.graphics.LinearGradient r11 = new android.graphics.LinearGradient
            float r6 = (float) r2
            float r7 = (float) r1
            com.transsion.shorttv_pugc.base.widget.shimmer.a r1 = r0.f66149f
            int[] r8 = r1.f66123b
            float[] r9 = r1.f66122a
            android.graphics.Shader$TileMode r10 = android.graphics.Shader.TileMode.CLAMP
            r4 = 0
            r5 = 0
            r3 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            goto L_0x0073
        L_0x004c:
            android.graphics.RadialGradient r11 = new android.graphics.RadialGradient
            float r3 = (float) r2
            r4 = 1073741824(0x40000000, float:2.0)
            float r13 = r3 / r4
            float r3 = (float) r1
            float r14 = r3 / r4
            int r1 = java.lang.Math.max(r2, r1)
            double r1 = (double) r1
            r3 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r3 = java.lang.Math.sqrt(r3)
            double r1 = r1 / r3
            float r15 = (float) r1
            com.transsion.shorttv_pugc.base.widget.shimmer.a r1 = r0.f66149f
            int[] r2 = r1.f66123b
            float[] r1 = r1.f66122a
            android.graphics.Shader$TileMode r18 = android.graphics.Shader.TileMode.CLAMP
            r12 = r11
            r16 = r2
            r17 = r1
            r12.<init>(r13, r14, r15, r16, r17, r18)
        L_0x0073:
            android.graphics.Paint r1 = r0.f66145b
            r1.setShader(r11)
        L_0x0078:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.base.widget.shimmer.b.i():void");
    }

    private void j() {
        boolean z10;
        if (this.f66149f != null) {
            ValueAnimator valueAnimator = this.f66148e;
            if (valueAnimator != null) {
                z10 = valueAnimator.isStarted();
                this.f66148e.cancel();
                this.f66148e.removeAllUpdateListeners();
            } else {
                z10 = false;
            }
            a aVar = this.f66149f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, ((float) (aVar.f66142u / aVar.f66141t)) + 1.0f});
            this.f66148e = ofFloat;
            ofFloat.setRepeatMode(this.f66149f.f66140s);
            this.f66148e.setRepeatCount(this.f66149f.f66139r);
            ValueAnimator valueAnimator2 = this.f66148e;
            a aVar2 = this.f66149f;
            valueAnimator2.setDuration(aVar2.f66141t + aVar2.f66142u);
            this.f66148e.addUpdateListener(this.f66144a);
            if (z10) {
                this.f66148e.start();
            }
        }
    }

    public boolean a() {
        ValueAnimator valueAnimator = this.f66148e;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void b() {
        a aVar;
        ValueAnimator valueAnimator = this.f66148e;
        if (valueAnimator != null && !valueAnimator.isStarted() && (aVar = this.f66149f) != null && aVar.f66137p && getCallback() != null) {
            this.f66148e.start();
        }
    }

    public void d(a aVar) {
        PorterDuff.Mode mode;
        this.f66149f = aVar;
        if (aVar != null) {
            Paint paint = this.f66145b;
            if (this.f66149f.f66138q) {
                mode = PorterDuff.Mode.DST_IN;
            } else {
                mode = PorterDuff.Mode.SRC_IN;
            }
            paint.setXfermode(new PorterDuffXfermode(mode));
        }
        i();
        j();
        invalidateSelf();
    }

    public void draw(Canvas canvas) {
        float f11;
        float f12;
        float c11;
        if (this.f66149f != null && this.f66145b.getShader() != null) {
            float tan = (float) Math.tan(Math.toRadians((double) this.f66149f.f66135n));
            float height = ((float) this.f66146c.height()) + (((float) this.f66146c.width()) * tan);
            float width = ((float) this.f66146c.width()) + (tan * ((float) this.f66146c.height()));
            ValueAnimator valueAnimator = this.f66148e;
            float f13 = 0.0f;
            if (valueAnimator != null) {
                f11 = valueAnimator.getAnimatedFraction();
            } else {
                f11 = 0.0f;
            }
            int i11 = this.f66149f.f66125d;
            if (i11 != 1) {
                if (i11 == 2) {
                    c11 = c(width, -width, f11);
                } else if (i11 != 3) {
                    c11 = c(-width, width, f11);
                } else {
                    f12 = c(height, -height, f11);
                }
                f13 = c11;
                f12 = 0.0f;
            } else {
                f12 = c(-height, height, f11);
            }
            this.f66147d.reset();
            this.f66147d.setRotate(this.f66149f.f66135n, ((float) this.f66146c.width()) / 2.0f, ((float) this.f66146c.height()) / 2.0f);
            this.f66147d.postTranslate(f13, f12);
            this.f66145b.getShader().setLocalMatrix(this.f66147d);
            canvas.drawRect(this.f66146c, this.f66145b);
        }
    }

    public void e(Animator.AnimatorListener animatorListener) {
        ValueAnimator valueAnimator = this.f66148e;
        if (valueAnimator != null) {
            ArrayList<Animator.AnimatorListener> listeners = valueAnimator.getListeners();
            if (listeners != null && listeners.size() > 0) {
                listeners.clear();
            }
            this.f66148e.addListener(animatorListener);
        }
    }

    public void f() {
        if (this.f66148e != null && !a() && getCallback() != null) {
            this.f66148e.start();
        }
    }

    public void g(int i11, AnimatorListenerAdapter animatorListenerAdapter) {
        a aVar;
        if (!a() && getCallback() != null && (aVar = this.f66149f) != null) {
            ValueAnimator valueAnimator = this.f66148e;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else {
                this.f66148e = ValueAnimator.ofFloat(new float[]{0.0f, ((float) (aVar.f66142u / aVar.f66141t)) + 1.0f});
            }
            this.f66148e.setRepeatMode(this.f66149f.f66140s);
            this.f66148e.setRepeatCount(i11);
            ValueAnimator valueAnimator2 = this.f66148e;
            a aVar2 = this.f66149f;
            valueAnimator2.setDuration(aVar2.f66141t + aVar2.f66142u);
            this.f66148e.addUpdateListener(this.f66144a);
            if (animatorListenerAdapter != null) {
                this.f66148e.addListener(animatorListenerAdapter);
            }
            this.f66148e.start();
        }
    }

    public int getOpacity() {
        a aVar = this.f66149f;
        if (aVar == null || (!aVar.f66136o && !aVar.f66138q)) {
            return -1;
        }
        return -3;
    }

    public void h() {
        if (this.f66148e != null && a()) {
            this.f66148e.end();
            this.f66148e.cancel();
        }
    }

    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f66146c.set(0, 0, rect.width(), rect.height());
        i();
        b();
    }

    public void setAlpha(int i11) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }
}
