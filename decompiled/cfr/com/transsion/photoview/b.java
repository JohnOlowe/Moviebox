/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.transsion.photoview.b$a;
import com.transsion.photoview.c;
import com.transsion.photoview.o;

class b {
    private int a = -1;
    private int b = 0;
    private final ScaleGestureDetector c;
    private VelocityTracker d;
    private boolean e;
    private float f;
    private float g;
    private final float h;
    private final float i;
    private final c j;
    private float k;
    private float l;
    private float m;
    private float n;

    b(Context context, c object) {
        float f9;
        float f10;
        Object object2 = ViewConfiguration.get(context);
        this.i = f10 = (float)((ViewConfiguration)object2).getScaledMinimumFlingVelocity();
        this.h = f9 = (float)((ViewConfiguration)object2).getScaledTouchSlop();
        this.j = object;
        object = new b$a(this);
        this.c = object2 = new ScaleGestureDetector(context, (ScaleGestureDetector.OnScaleGestureListener)object);
    }

    static /* bridge */ /* synthetic */ c a(b b9) {
        return b9.j;
    }

    private float b(MotionEvent motionEvent) {
        int n8;
        try {
            n8 = this.b;
        }
        catch (Exception exception) {
            return motionEvent.getX();
        }
        return motionEvent.getX(n8);
    }

    private float c(MotionEvent motionEvent) {
        int n8;
        try {
            n8 = this.b;
        }
        catch (Exception exception) {
            return motionEvent.getY();
        }
        return motionEvent.getY(n8);
    }

    private boolean i(MotionEvent motionEvent) {
        int n8;
        int n9 = motionEvent.getAction() & 0xFF;
        int n10 = -1;
        int n11 = 1;
        float f9 = Float.MIN_VALUE;
        int n12 = 0;
        if (n9 != 0) {
            int n13 = 0;
            float f10 = 0.0f;
            if (n9 != n11) {
                int n14 = 2;
                float f11 = 2.8E-45f;
                if (n9 != n14) {
                    n14 = 3;
                    f11 = 4.2E-45f;
                    if (n9 != n14) {
                        n13 = 6;
                        f10 = 8.4E-45f;
                        if (n9 == n13 && (n13 = motionEvent.getPointerId(n9 = o.b(motionEvent.getAction()))) == (n14 = this.a)) {
                            float f12;
                            if (n9 == 0) {
                                n9 = n11;
                                f12 = f9;
                            } else {
                                n9 = 0;
                                Object var12_17 = null;
                                f12 = 0.0f;
                            }
                            this.a = n13 = motionEvent.getPointerId(n9);
                            this.f = f10 = motionEvent.getX(n9);
                            this.g = f12 = motionEvent.getY(n9);
                        }
                    } else {
                        this.a = n10;
                        VelocityTracker velocityTracker = this.d;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.d = null;
                        }
                    }
                } else {
                    c c9;
                    float f13 = motionEvent.getRawY();
                    f10 = this.k;
                    this.m = f13 -= f10;
                    f13 = motionEvent.getRawX();
                    f10 = this.l;
                    this.n = f13 -= f10;
                    f13 = this.b(motionEvent);
                    f10 = this.c(motionEvent);
                    f11 = this.f;
                    f11 = f13 - f11;
                    float f14 = this.g;
                    f14 = f10 - f14;
                    int n15 = this.e;
                    if (n15 == 0) {
                        float f15;
                        double d9;
                        float f16 = f11 * f11;
                        float f17 = f14 * f14;
                        double d10 = Math.sqrt(f16 += f17);
                        double d11 = d10 - (d9 = (double)(f15 = this.h));
                        n15 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                        if (n15 >= 0) {
                            n15 = n11;
                            f16 = f9;
                        } else {
                            n15 = 0;
                            c9 = null;
                            f16 = 0.0f;
                        }
                        this.e = n15;
                    }
                    if ((n15 = this.e) != 0) {
                        c9 = this.j;
                        c9.b(f11, f14);
                        this.f = f13;
                        this.g = f10;
                        VelocityTracker velocityTracker = this.d;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                    }
                }
            } else {
                VelocityTracker velocityTracker;
                this.a = n10;
                n9 = this.e ? 1 : 0;
                if (n9 != 0 && (velocityTracker = this.d) != null) {
                    float f18;
                    this.f = f18 = this.b(motionEvent);
                    this.g = f18 = this.c(motionEvent);
                    this.d.addMovement(motionEvent);
                    velocityTracker = this.d;
                    int n16 = 1000;
                    velocityTracker.computeCurrentVelocity(n16);
                    velocityTracker = this.d;
                    f18 = velocityTracker.getXVelocity();
                    VelocityTracker velocityTracker2 = this.d;
                    float f19 = velocityTracker2.getYVelocity();
                    float f20 = Math.abs(f18);
                    float f21 = Math.abs(f19);
                    f20 = Math.max(f20, f21);
                    f21 = this.i;
                    float f22 = f20 == f21 ? 0 : (f20 > f21 ? 1 : -1);
                    if (f22 >= 0) {
                        c c10 = this.j;
                        f21 = this.f;
                        float f23 = this.g;
                        f18 = -f18;
                        f19 = -f19;
                        c10.e(f21, f23, f18, f19);
                    }
                }
                if ((velocityTracker = this.d) != null) {
                    velocityTracker.recycle();
                    this.d = null;
                }
            }
        } else {
            float f24;
            VelocityTracker velocityTracker;
            this.a = n9 = motionEvent.getPointerId(0);
            this.d = velocityTracker = VelocityTracker.obtain();
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            this.f = f24 = this.b(motionEvent);
            this.g = f24 = this.c(motionEvent);
            this.e = false;
            this.k = f24 = motionEvent.getRawY();
            this.l = f24 = motionEvent.getRawX();
        }
        if ((n9 = this.a) != n10) {
            n12 = n9;
        }
        this.b = n8 = motionEvent.findPointerIndex(n12);
        return n11 != 0;
    }

    public float d() {
        return this.n;
    }

    public float e() {
        return this.m;
    }

    public boolean f() {
        return this.e;
    }

    public boolean g() {
        return this.c.isInProgress();
    }

    public boolean h(MotionEvent motionEvent) {
        ScaleGestureDetector scaleGestureDetector;
        try {
            scaleGestureDetector = this.c;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return true;
        }
        scaleGestureDetector.onTouchEvent(motionEvent);
        return this.i(motionEvent);
    }
}

