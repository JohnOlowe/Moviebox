/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;

public final class OperateScrollableHost
extends FrameLayout {
    public static final int $stable = 8;
    private int a;
    private float b;
    private float c;
    private boolean d;

    public OperateScrollableHost(Context context) {
        int n8;
        Intrinsics.h(context, "context");
        super(context);
        this.a = n8 = ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
    }

    public OperateScrollableHost(Context context, AttributeSet attributeSet) {
        int n8;
        Intrinsics.h(context, "context");
        super(context, attributeSet);
        this.a = n8 = ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean a(int n8, float f9) {
        boolean bl = this.d;
        int n9 = 1;
        if (bl) {
            return n9 != 0;
        }
        f9 = Math.signum(f9);
        int n10 = -((int)f9);
        bl = false;
        if (n8 != 0) {
            if (n8 == n9) {
                View view = this.getChild();
                if (view == null) return bl;
                return view.canScrollVertically(n10);
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
            throw illegalArgumentException;
        }
        View view = this.getChild();
        if (view == null) return bl;
        return view.canScrollHorizontally(n10);
    }

    /*
     * WARNING - void declaration
     */
    private final void b(MotionEvent object) {
        ViewPager2 viewPager2 = this.getParentViewPager();
        if (viewPager2 != null) {
            int bl = viewPager2.getOrientation();
            float f9 = -1.0f;
            int n8 = this.a(bl, f9);
            int n9 = 1065353216;
            float f10 = 1.0f;
            if (n8 == 0 && (n8 = (int)(this.a(bl, f10) ? 1 : 0)) == 0) {
                return;
            }
            n8 = ((MotionEvent)object).getAction();
            boolean bl2 = true;
            float f11 = Float.MIN_VALUE;
            if (n8 == 0) {
                float f12;
                float f13;
                this.b = f13 = ((MotionEvent)object).getX();
                this.c = f12 = ((MotionEvent)object).getY();
                object = this.getParent();
                object.requestDisallowInterceptTouchEvent(bl2);
            } else {
                n8 = ((MotionEvent)object).getAction();
                int n10 = 2;
                float f14 = 2.8E-45f;
                if (n8 == n10) {
                    float f15;
                    void var3_6;
                    f9 = ((MotionEvent)object).getX();
                    f14 = this.b;
                    f9 -= f14;
                    float f16 = ((MotionEvent)object).getY();
                    f14 = this.c;
                    f16 -= f14;
                    n10 = 0;
                    f14 = 0.0f;
                    if (bl == 0) {
                        boolean bl3 = bl2;
                        float f17 = f11;
                    } else {
                        boolean bl4 = false;
                        viewPager2 = null;
                        float f18 = 0.0f;
                    }
                    f9 = Math.abs(f9);
                    int n11 = 0x3F000000;
                    float f19 = 0.5f;
                    float f20 = var3_6 != false ? f19 : f10;
                    f9 *= f20;
                    f16 = Math.abs(f16);
                    if (var3_6 == false) {
                        n9 = n11;
                        f10 = f19;
                    }
                    f16 *= f10;
                    n9 = this.a;
                    f19 = n9;
                    n11 = f9 == f19 ? 0 : (f9 > f19 ? 1 : -1);
                    if (n11 > 0 || (n9 = (int)((f15 = f16 - (f10 = (float)n9)) == 0.0f ? 0 : (f15 > 0.0f ? 1 : -1))) > 0) {
                        float f21 = f16 == f9 ? 0 : (f16 > f9 ? 1 : -1);
                        if (f21 > 0) {
                            f21 = (float)bl2;
                            f16 = f11;
                        } else {
                            f21 = 0.0f;
                            object = null;
                            f16 = 0.0f;
                        }
                        if (var3_6 == f21) {
                            object = this.getParent();
                            object.requestDisallowInterceptTouchEvent(false);
                        } else {
                            object = this.getParent();
                            object.requestDisallowInterceptTouchEvent(bl2);
                        }
                    }
                }
            }
        }
    }

    private final View getChild() {
        View view;
        int n8 = this.getChildCount();
        if (n8 > 0) {
            n8 = 0;
            view = this.getChildAt(0);
        } else {
            n8 = 0;
            view = null;
        }
        return view;
    }

    /*
     * Unable to fully structure code
     */
    private final ViewPager2 getParentViewPager() {
        block3: {
            var1_1 = this.getParent();
            var2_2 = var1_1 instanceof View;
            var3_3 = null;
            if (!var2_2) break block3;
            var1_1 = (View)var1_1;
            ** GOTO lbl10
        }
        block0: while (true) {
            var1_1 = null;
            while (var1_1 != null && !(var2_2 = var1_1 instanceof ViewPager2)) {
                var2_2 = (var1_1 = var1_1.getParent()) instanceof View;
                if (!var2_2) continue block0;
                var1_1 = (View)var1_1;
            }
            break;
        }
        var2_2 = var1_1 instanceof ViewPager2;
        if (var2_2) {
            var3_3 = var1_1;
            var3_3 = (ViewPager2)var1_1;
        }
        return var3_3;
    }

    public final void interceptAllEvent(boolean bl) {
        this.d = bl;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        this.b(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }
}

