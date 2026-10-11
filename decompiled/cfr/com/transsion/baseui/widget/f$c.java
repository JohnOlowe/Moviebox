/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.transsion.baseui.widget.f;
import com.transsion.baseui.widget.f$a;
import kotlin.jvm.internal.Intrinsics;

public final class f$c
implements GestureDetector.OnGestureListener {
    private float a;
    final /* synthetic */ f b;

    f$c(f f9) {
        this.b = f9;
    }

    public boolean onDown(MotionEvent motionEvent) {
        float f9;
        Intrinsics.h(motionEvent, "e");
        this.a = f9 = motionEvent.getX();
        return true;
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
        Intrinsics.h(motionEvent2, "e2");
        return false;
    }

    public void onLongPress(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        f$a f$a = f.b(this.b);
        if (f$a != null) {
            f$a.onLongPress(motionEvent);
        }
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
        Intrinsics.h(motionEvent2, "e2");
        Object object = this.b;
        int n8 = f.e((f)object);
        if (n8 != 0 && motionEvent != null) {
            Object object2;
            f9 = Math.abs(f9);
            f10 = Math.abs(f10);
            float f11 = f9 == f10 ? 0 : (f9 > f10 ? 1 : -1);
            boolean bl = true;
            f10 = Float.MIN_VALUE;
            if (f11 > 0) {
                object2 = this.b;
                f11 = (float)f.g((f)object2);
                if (f11 == false && (f11 = (float)f.h((f)(object2 = this.b))) == false) {
                    object2 = this.b;
                    f.i((f)object2, bl);
                }
            } else {
                object2 = this.b;
                f.f((f)object2);
            }
            if ((f11 = (float)f.f((f)(object2 = this.b))) != false) {
                object2 = f.b(this.b);
                if (object2 != null) {
                    float f12 = motionEvent.getX();
                    float f13 = motionEvent2.getX();
                    object2.b(f12, f13);
                }
            } else {
                object2 = this.b;
                f11 = (float)f.c((f)object2);
                if (f11 != false) {
                    object2 = this.b;
                    object = f.d((f)object2);
                    Intrinsics.e(object);
                    float f14 = this.a;
                    int n9 = (int)f14;
                    f11 = (float)((f)object2).p((View)object, n9);
                    if (f11 != false) {
                        f.j(this.b, bl);
                        object2 = f.b(this.b);
                        if (object2 != null) {
                            float f15 = motionEvent.getY();
                            float f16 = motionEvent2.getY();
                            object2.c(f15, f16);
                        }
                    } else {
                        object2 = this.b;
                        object = f.d((f)object2);
                        Intrinsics.e(object);
                        f14 = this.a;
                        n9 = (int)f14;
                        f11 = (float)((f)object2).r((View)object, n9);
                        if (f11 != false) {
                            f.k(this.b, bl);
                            object2 = f.b(this.b);
                            if (object2 != null) {
                                float f17 = motionEvent.getY();
                                float f18 = motionEvent2.getY();
                                object2.d(f17, f18);
                            }
                        }
                    }
                } else {
                    object2 = this.b;
                    float f19 = this.a;
                    n8 = (int)f19;
                    f11 = (float)((f)object2).o(n8);
                    if (f11 != false) {
                        f.j(this.b, bl);
                        object2 = f.b(this.b);
                        if (object2 != null) {
                            float f20 = motionEvent.getY();
                            float f21 = motionEvent2.getY();
                            object2.c(f20, f21);
                        }
                    } else {
                        object2 = this.b;
                        f19 = this.a;
                        n8 = (int)f19;
                        f11 = (float)((f)object2).q(n8);
                        if (f11 != false) {
                            f.k(this.b, bl);
                            object2 = f.b(this.b);
                            if (object2 != null) {
                                float f22 = motionEvent.getY();
                                float f23 = motionEvent2.getY();
                                object2.d(f22, f23);
                            }
                        }
                    }
                }
            }
            return bl;
        }
        return false;
    }

    public void onShowPress(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        return false;
    }
}

