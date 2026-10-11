/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.transsion.audio.view.EnFloatingView$f;
import com.transsion.audio.view.FloatingMagnetView$MoveAnimator;
import com.transsion.audio.view.c;

public abstract class FloatingMagnetView
extends FrameLayout {
    public static final int MARGIN_EDGE = 13;
    protected FloatingMagnetView$MoveAnimator a;
    protected int b;
    private int c;
    private boolean d = true;
    private float e;
    float f = 0.0f;
    float g = 0.0f;

    protected FloatingMagnetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected FloatingMagnetView(Context context, AttributeSet attributeSet, int n8) {
        super(context, attributeSet, n8);
        this.d();
    }

    public static /* synthetic */ void a(FloatingMagnetView floatingMagnetView, boolean bl) {
        floatingMagnetView.e(bl);
    }

    static /* bridge */ /* synthetic */ void b(FloatingMagnetView floatingMagnetView, float f9, float f10) {
        floatingMagnetView.g(f9, f10);
    }

    private void c() {
        this.e = 0.0f;
    }

    private void d() {
        FloatingMagnetView$MoveAnimator floatingMagnetView$MoveAnimator;
        this.a = floatingMagnetView$MoveAnimator = new FloatingMagnetView$MoveAnimator(this);
        this.setClickable(true);
    }

    private /* synthetic */ void e(boolean bl) {
        this.i();
        boolean bl2 = this.d;
        this.h(bl2, bl);
    }

    private void f(boolean bl) {
        if (bl) {
            float f9;
            this.e = f9 = this.getY();
        }
    }

    private void g(float f9, float f10) {
        float f11 = this.getX() + f9;
        this.setX(f11);
        f9 = this.getY() + f10;
        this.setY(f9);
    }

    /*
     * WARNING - void declaration
     */
    private void h(boolean bl, boolean bl2) {
        float f9;
        float f10;
        float f11;
        void var2_4;
        float f12;
        if (bl) {
            int n8 = 1095761920;
            f12 = 13.0f;
        } else {
            int n9 = this.b + -13;
            f12 = n9;
        }
        float f13 = this.getY();
        int n10 = 0;
        float f14 = 0.0f;
        if (var2_4 == false && (f11 = (f10 = (f9 = this.e) - 0.0f) == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1)) != false) {
            this.c();
            f13 = f9;
        }
        FloatingMagnetView$MoveAnimator floatingMagnetView$MoveAnimator = this.a;
        f13 = Math.max(0.0f, f13);
        n10 = this.c;
        f11 = this.getHeight();
        f14 = n10 - f11;
        f13 = Math.min(f13, f14);
        floatingMagnetView$MoveAnimator.start(f12, f13);
    }

    private void i() {
        ViewGroup viewGroup = (ViewGroup)this.getParent();
        if (viewGroup != null) {
            int n8;
            int n9 = viewGroup.getWidth();
            int n10 = this.getWidth();
            this.b = n9 -= n10;
            this.c = n8 = viewGroup.getHeight();
        }
    }

    abstract void attach(Context var1);

    abstract void expanded();

    abstract boolean isPackUp();

    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ViewParent viewParent = this.getParent();
        if (viewParent != null) {
            int n8 = configuration.orientation;
            int n9 = 2;
            if (n8 == n9) {
                n8 = 1;
            } else {
                n8 = 0;
                configuration = null;
            }
            this.f(n8 != 0);
            viewParent = (ViewGroup)this.getParent();
            c c9 = new c(this, n8 != 0);
            ((View)((Object)viewParent)).post(c9);
        }
    }

    abstract void onProgress(int var1);

    abstract void onSlideTheLeft();

    abstract void onStateChanged(int var1);

    public boolean onTouchEvent(MotionEvent motionEvent) {
        block8: {
            int n8;
            float f9;
            int n9;
            int n10;
            block10: {
                block9: {
                    float f10;
                    block7: {
                        float f11;
                        n10 = motionEvent.getAction();
                        if (n10) break block7;
                        this.f = f11 = motionEvent.getRawX();
                        break block8;
                    }
                    n9 = 2;
                    f9 = 2.8E-45f;
                    n8 = 1;
                    if (n10 != n9) break block9;
                    this.g = f10 = motionEvent.getRawX();
                    f9 = this.f;
                    float f12 = f10 - f9;
                    float f13 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
                    if (f13 < 0) {
                        f10 = Math.abs(f10 - f9);
                        n9 = 1112014848;
                        f9 = 50.0f;
                        float f14 = f10 - f9;
                        n10 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
                        if (n10 > 0) {
                            this.onSlideTheLeft();
                            return n8 != 0;
                        }
                    }
                    break block8;
                }
                if (n10 == n8) break block10;
                n9 = 3;
                f9 = 4.2E-45f;
                if (n10 != n9) break block8;
            }
            float f15 = motionEvent.getRawX();
            f9 = this.f;
            f15 = Math.abs(f15 - f9);
            n9 = 1092616192;
            f9 = 10.0f;
            float f16 = f15 - f9;
            n10 = f16 == 0.0f ? 0 : (f16 < 0.0f ? -1 : 1);
            if (n10 < 0) {
                this.onViewClick();
                return n8 != 0;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    abstract void onViewClick();

    abstract void packUp();

    abstract void packUpAnimation();

    abstract void prepare();

    abstract void setOnOptionListener(EnFloatingView$f var1);
}

