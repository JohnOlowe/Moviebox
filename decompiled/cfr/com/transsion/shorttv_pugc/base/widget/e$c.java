/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.transsion.shorttv_pugc.base.widget.e;
import com.transsion.shorttv_pugc.base.widget.e$a;
import kotlin.jvm.internal.Intrinsics;

public final class e$c
implements GestureDetector.OnGestureListener {
    private float a;
    final /* synthetic */ e b;

    e$c(e e9) {
        this.b = e9;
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
        e$a e$a = e.b(this.b);
        if (e$a != null) {
            e$a.onLongPress(motionEvent);
        }
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
        Intrinsics.h(motionEvent2, "e2");
        Object object = this.b;
        int n8 = e.e((e)object);
        if (n8 != 0 && motionEvent != null) {
            Object object2;
            f9 = Math.abs(f9);
            f10 = Math.abs(f10);
            float f11 = f9 == f10 ? 0 : (f9 > f10 ? 1 : -1);
            boolean bl = true;
            f10 = Float.MIN_VALUE;
            if (f11 > 0) {
                object2 = this.b;
                f11 = (float)e.g((e)object2);
                if (f11 == false && (f11 = (float)e.h((e)(object2 = this.b))) == false) {
                    object2 = this.b;
                    e.i((e)object2, bl);
                }
            } else {
                object2 = this.b;
                e.f((e)object2);
            }
            if ((f11 = (float)e.f((e)(object2 = this.b))) != false) {
                object2 = e.b(this.b);
                if (object2 != null) {
                    float f12 = motionEvent.getX();
                    float f13 = motionEvent2.getX();
                    object2.b(f12, f13);
                }
            } else {
                object2 = this.b;
                f11 = (float)e.c((e)object2);
                if (f11 != false) {
                    object2 = this.b;
                    object = e.d((e)object2);
                    Intrinsics.e(object);
                    float f14 = this.a;
                    int n9 = (int)f14;
                    f11 = (float)((e)object2).o((View)object, n9);
                    if (f11 != false) {
                        e.j(this.b, bl);
                        object2 = e.b(this.b);
                        if (object2 != null) {
                            float f15 = motionEvent.getY();
                            float f16 = motionEvent2.getY();
                            object2.c(f15, f16);
                        }
                    } else {
                        object2 = this.b;
                        object = e.d((e)object2);
                        Intrinsics.e(object);
                        f14 = this.a;
                        n9 = (int)f14;
                        f11 = (float)((e)object2).q((View)object, n9);
                        if (f11 != false) {
                            e.k(this.b, bl);
                            object2 = e.b(this.b);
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
                    f11 = (float)((e)object2).n(n8);
                    if (f11 != false) {
                        e.j(this.b, bl);
                        object2 = e.b(this.b);
                        if (object2 != null) {
                            float f20 = motionEvent.getY();
                            float f21 = motionEvent2.getY();
                            object2.c(f20, f21);
                        }
                    } else {
                        object2 = this.b;
                        f19 = this.a;
                        n8 = (int)f19;
                        f11 = (float)((e)object2).p(n8);
                        if (f11 != false) {
                            e.k(this.b, bl);
                            object2 = e.b(this.b);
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

