/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.shimmer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.transsion.shorttv_pugc.base.widget.shimmer.a;
import com.transsion.shorttv_pugc.base.widget.shimmer.b$a;

public final class b
extends Drawable {
    private final ValueAnimator.AnimatorUpdateListener a;
    private final Paint b;
    private final Rect c;
    private final Matrix d;
    private ValueAnimator e;
    private a f;

    public b() {
        Object object = new b$a(this);
        this.a = object;
        this.b = object = new Paint();
        Object object2 = new Rect();
        this.c = object2;
        this.d = object2 = new Matrix();
        ((Paint)object).setAntiAlias(true);
    }

    private float c(float f9, float f10, float f11) {
        f10 = (f10 - f9) * f11;
        return f9 + f10;
    }

    private void i() {
        Object object;
        b b9 = this;
        Object object2 = this.getBounds();
        int n8 = ((Rect)object2).width();
        int n9 = ((Rect)object2).height();
        if (n8 != 0 && n9 != 0 && (object = this.f) != null) {
            Shader shader;
            n8 = ((a)object).d(n8);
            n9 = this.f.a(n9);
            object = this.f;
            int n10 = ((a)object).g;
            int n11 = 1;
            if (n10 != n11) {
                float f9;
                int n12 = ((a)object).d;
                n10 = 0;
                float f10 = 0.0f;
                if (n12 != n11) {
                    int n13 = 3;
                    f9 = 4.2E-45f;
                    if (n12 != n13) {
                        n11 = 0;
                    }
                }
                if (n11 != 0) {
                    n8 = 0;
                    Object var12_13 = null;
                }
                if (n11 == 0) {
                    n9 = 0;
                    object2 = null;
                }
                f9 = n8;
                float f11 = n9;
                object2 = b9.f;
                int[] nArray = ((a)object2).b;
                float[] fArray = ((a)object2).a;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                n10 = 0;
                f10 = 0.0f;
                n11 = 0;
                object = shader;
                shader = new LinearGradient(0.0f, 0.0f, f9, f11, nArray, fArray, tileMode);
            } else {
                float f12 = n8;
                n10 = 0x40000000;
                float f13 = 2.0f;
                float f14 = f12 / f13;
                f12 = n9;
                float f15 = f12 / f13;
                n9 = Math.max(n8, n9);
                double d9 = n9;
                double d10 = Math.sqrt(2.0);
                float f16 = (float)(d9 /= d10);
                object2 = this.f;
                int[] nArray = ((a)object2).b;
                object2 = ((a)object2).a;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                shader = new RadialGradient(f14, f15, f16, nArray, (float[])object2, tileMode);
            }
            object2 = b9.b;
            ((Paint)object2).setShader(shader);
        }
    }

    private void j() {
        Object object;
        boolean bl;
        int n8 = 0;
        ValueAnimator valueAnimator = null;
        Object object2 = this.f;
        if (object2 == null) {
            return;
        }
        object2 = this.e;
        if (object2 != null) {
            bl = ((ValueAnimator)object2).isStarted();
            this.e.cancel();
            object = this.e;
            ((ValueAnimator)object).removeAllUpdateListeners();
        } else {
            bl = false;
            object2 = null;
        }
        object = this.f;
        long l8 = ((a)object).u;
        long l9 = ((a)object).t;
        float f9 = (float)(l8 / l9) + 1.0f;
        int n9 = 2;
        float[] fArray = new float[n9];
        fArray[0] = 0.0f;
        n8 = 1;
        fArray[n8] = f9;
        this.e = valueAnimator = ValueAnimator.ofFloat(fArray);
        int n10 = this.f.s;
        valueAnimator.setRepeatMode(n10);
        valueAnimator = this.e;
        n10 = this.f.r;
        valueAnimator.setRepeatCount(n10);
        valueAnimator = this.e;
        object = this.f;
        l8 = ((a)object).t;
        l9 = ((a)object).u;
        valueAnimator.setDuration(l8 += l9);
        valueAnimator = this.e;
        object = this.a;
        valueAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener)object);
        if (bl) {
            valueAnimator = this.e;
            valueAnimator.start();
        }
    }

    public boolean a() {
        boolean bl;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && (bl = valueAnimator.isStarted())) {
            bl = true;
        } else {
            bl = false;
            valueAnimator = null;
        }
        return bl;
    }

    void b() {
        boolean bl;
        Object object = this.e;
        if (object != null && !(bl = ((ValueAnimator)object).isStarted()) && (object = this.f) != null && (bl = ((a)object).p) && (object = this.getCallback()) != null) {
            object = this.e;
            ((ValueAnimator)object).start();
        }
    }

    public void d(a object) {
        this.f = object;
        if (object != null) {
            object = this.b;
            Object object2 = this.f;
            boolean bl = object2.q;
            object2 = bl ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN;
            PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode((PorterDuff.Mode)((Object)object2));
            ((Paint)object).setXfermode(porterDuffXfermode);
        }
        this.i();
        this.j();
        this.invalidateSelf();
    }

    /*
     * Enabled aggressive block sorting
     */
    public void draw(Canvas canvas) {
        float f9;
        int n8;
        int n9;
        Object object;
        float f10;
        Object object2;
        float f11;
        Object object3;
        float f12;
        Object object4;
        block7: {
            float f13;
            block3: {
                block6: {
                    block4: {
                        block5: {
                            object4 = this.f;
                            if (object4 == null) return;
                            object4 = this.b.getShader();
                            if (object4 == null) {
                                return;
                            }
                            double d9 = Math.tan(Math.toRadians(this.f.n));
                            f12 = (float)d9;
                            object3 = this.c;
                            int n10 = ((Rect)object3).height();
                            f13 = n10;
                            f11 = (float)this.c.width() * f12;
                            f13 += f11;
                            object2 = this.c;
                            int n11 = ((Rect)object2).width();
                            f11 = n11;
                            f10 = this.c.height();
                            f11 += (f12 *= f10);
                            object4 = this.e;
                            f10 = 0.0f;
                            if (object4 != null) {
                                f12 = ((ValueAnimator)object4).getAnimatedFraction();
                            } else {
                                object4 = null;
                                f12 = 0.0f;
                            }
                            object = this.f;
                            n9 = ((a)object).d;
                            n8 = 1;
                            f9 = Float.MIN_VALUE;
                            if (n9 == n8) break block3;
                            n8 = 2;
                            f9 = 2.8E-45f;
                            if (n9 == n8) break block4;
                            n8 = 3;
                            f9 = 4.2E-45f;
                            if (n9 == n8) break block5;
                            f13 = -f11;
                            f12 = this.c(f13, f11, f12);
                            break block6;
                        }
                        f11 = -f13;
                        f12 = this.c(f13, f11, f12);
                        break block7;
                    }
                    f13 = -f11;
                    f12 = this.c(f11, f13, f12);
                }
                f10 = f12;
                object4 = null;
                f12 = 0.0f;
                break block7;
            }
            f11 = -f13;
            f12 = this.c(f11, f13, f12);
        }
        this.d.reset();
        object3 = this.d;
        object2 = this.f;
        f11 = ((a)object2).n;
        object = this.c;
        n9 = ((Rect)object).width();
        float f14 = n9;
        n8 = 0x40000000;
        f9 = 2.0f;
        Rect rect = this.c;
        int n12 = rect.height();
        float f15 = (float)n12 / f9;
        ((Matrix)object3).setRotate(f11, f14 /= f9, f15);
        this.d.postTranslate(f10, f12);
        object4 = this.b.getShader();
        object3 = this.d;
        ((Shader)object4).setLocalMatrix((Matrix)object3);
        object4 = this.c;
        object3 = this.b;
        canvas.drawRect((Rect)object4, (Paint)object3);
    }

    public void e(Animator.AnimatorListener animatorListener) {
        Cloneable cloneable = this.e;
        if (cloneable != null) {
            int n8;
            if ((cloneable = ((Animator)cloneable).getListeners()) != null && (n8 = cloneable.size()) > 0) {
                cloneable.clear();
            }
            cloneable = this.e;
            ((Animator)cloneable).addListener(animatorListener);
        }
    }

    public void f() {
        boolean bl;
        Object object = this.e;
        if (object != null && !(bl = this.a()) && (object = this.getCallback()) != null) {
            object = this.e;
            ((ValueAnimator)object).start();
        }
    }

    public void g(int n8, AnimatorListenerAdapter animatorListenerAdapter) {
        Object object;
        boolean bl = this.a();
        if (!bl && (object = this.getCallback()) != null) {
            int n9;
            long l8;
            long l9;
            object = this.f;
            if (object == null) {
                return;
            }
            Object object2 = this.e;
            if (object2 != null) {
                ((ValueAnimator)object2).cancel();
            } else {
                l9 = ((a)object).u;
                l8 = ((a)object).t;
                float f9 = (float)(l9 /= l8) + 1.0f;
                n9 = 2;
                object2 = new float[n9];
                object2[0] = 0.0f;
                int n10 = 1;
                object2[n10] = f9;
                this.e = object = ValueAnimator.ofFloat((float[])object2);
            }
            object = this.e;
            object2 = this.f;
            n9 = ((a)object2).s;
            ((ValueAnimator)object).setRepeatMode(n9);
            this.e.setRepeatCount(n8);
            ValueAnimator valueAnimator = this.e;
            object = this.f;
            l9 = ((a)object).t;
            l8 = ((a)object).u;
            valueAnimator.setDuration(l9 += l8);
            valueAnimator = this.e;
            object = this.a;
            valueAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener)object);
            if (animatorListenerAdapter != null) {
                valueAnimator = this.e;
                valueAnimator.addListener(animatorListenerAdapter);
            }
            valueAnimator = this.e;
            valueAnimator.start();
        }
    }

    public int getOpacity() {
        int n8;
        boolean bl;
        a a9 = this.f;
        n8 = a9 != null && ((bl = a9.o) || (n8 = (int)(a9.q ? 1 : 0)) != 0) ? -3 : -1;
        return n8;
    }

    public void h() {
        boolean bl;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && (bl = this.a())) {
            this.e.end();
            valueAnimator = this.e;
            valueAnimator.cancel();
        }
    }

    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int n8 = rect.width();
        int n9 = rect.height();
        this.c.set(0, 0, n8, n9);
        this.i();
        this.b();
    }

    public void setAlpha(int n8) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }
}

