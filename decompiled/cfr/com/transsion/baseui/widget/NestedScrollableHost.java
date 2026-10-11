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

public final class NestedScrollableHost
extends FrameLayout {
    public static final int $stable = 8;
    private int a;
    private float b;
    private float c;

    public NestedScrollableHost(Context context) {
        int n8;
        Intrinsics.h(context, "context");
        super(context);
        this.a = n8 = ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
    }

    public NestedScrollableHost(Context context, AttributeSet attributeSet) {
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
        f9 = Math.signum(f9);
        int n9 = -((int)f9);
        boolean bl = false;
        if (n8 != 0) {
            int n10 = 1;
            if (n8 == n10) {
                View view = this.getChild();
                if (view == null) return bl;
                return view.canScrollVertically(n9);
            }
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
            throw illegalArgumentException;
        }
        View view = this.getChild();
        if (view == null) return bl;
        return view.canScrollHorizontally(n9);
    }

    private final void b(MotionEvent object) {
        ViewPager2 viewPager2 = this.getParentViewPager();
        if (viewPager2 != null) {
            int n8 = viewPager2.getOrientation();
            int n9 = ((MotionEvent)object).getAction();
            boolean bl = true;
            float f9 = Float.MIN_VALUE;
            if (n9 == 0) {
                float f10;
                float f11;
                this.b = f11 = ((MotionEvent)object).getX();
                this.c = f10 = ((MotionEvent)object).getY();
                object = this.getParent();
                object.requestDisallowInterceptTouchEvent(bl);
            } else {
                n9 = ((MotionEvent)object).getAction();
                int n10 = 2;
                float f12 = 2.8E-45f;
                if (n9 == n10) {
                    float f13;
                    float f14 = ((MotionEvent)object).getX();
                    f12 = this.b;
                    f14 -= f12;
                    float f15 = ((MotionEvent)object).getY();
                    f12 = this.c;
                    f15 -= f12;
                    n10 = 0;
                    f12 = 0.0f;
                    boolean bl2 = n8 == 0 ? bl : false;
                    float f16 = Math.abs(f14);
                    int n11 = 1065353216;
                    float f17 = 1.0f;
                    int n12 = 0x3F000000;
                    float f18 = 0.5f;
                    float f19 = bl2 ? f18 : f17;
                    f16 *= f19;
                    f19 = Math.abs(f15);
                    if (!bl2) {
                        n11 = n12;
                        f17 = f18;
                    }
                    f19 *= f17;
                    n11 = this.a;
                    f18 = n11;
                    n12 = f16 == f18 ? 0 : (f16 > f18 ? 1 : -1);
                    if (n12 > 0 || (n11 = (int)((f13 = f19 - (f17 = (float)n11)) == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1))) > 0) {
                        float f20 = f19 == f16 ? 0 : (f19 > f16 ? 1 : -1);
                        if (f20 > 0) {
                            f20 = (float)bl;
                            f16 = f9;
                        } else {
                            f20 = 0.0f;
                            f16 = 0.0f;
                        }
                        if (bl2 == f20) {
                            object = this.getParent();
                            object.requestDisallowInterceptTouchEvent(bl);
                        } else {
                            if (!bl2) {
                                f14 = f15;
                            }
                            boolean bl3 = this.a(n8, f14);
                            if (bl3) {
                                object = this.getParent();
                                object.requestDisallowInterceptTouchEvent(bl);
                            } else {
                                object = this.getParent();
                                object.requestDisallowInterceptTouchEvent(false);
                            }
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

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        this.b(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }
}

