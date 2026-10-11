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
import kotlin.jvm.internal.Intrinsics;

public final class NestedHorizontalScrollableHost
extends FrameLayout {
    public static final int $stable = 8;
    private int a;
    private float b;
    private float c;

    public NestedHorizontalScrollableHost(Context context) {
        int n8;
        Intrinsics.h(context, "context");
        super(context);
        this.a = n8 = ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
    }

    public NestedHorizontalScrollableHost(Context context, AttributeSet attributeSet) {
        int n8;
        Intrinsics.h(context, "context");
        super(context, attributeSet);
        this.a = n8 = ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
    }

    /*
     * WARNING - void declaration
     */
    private final boolean a(float f9) {
        void var2_5;
        f9 = Math.signum(f9);
        int bl = -((int)f9);
        View view = this.getChild();
        if (view != null) {
            boolean bl2 = view.canScrollHorizontally(bl);
        } else {
            boolean bl3 = false;
            f9 = 0.0f;
        }
        return (boolean)var2_5;
    }

    private final void b(MotionEvent object) {
        int n8 = ((MotionEvent)object).getAction();
        boolean bl = true;
        if (n8 == 0) {
            float f9;
            float f10;
            this.b = f10 = ((MotionEvent)object).getX();
            this.c = f9 = ((MotionEvent)object).getY();
            object = this.getParent();
            object.requestDisallowInterceptTouchEvent(bl);
        } else {
            n8 = ((MotionEvent)object).getAction();
            int n9 = 2;
            float f11 = 2.8E-45f;
            if (n8 == n9) {
                float f12;
                float f13 = ((MotionEvent)object).getX();
                f11 = this.b;
                f13 -= f11;
                float f14 = ((MotionEvent)object).getY();
                f11 = this.c;
                f14 -= f11;
                f11 = Math.abs(f13) * 0.5f;
                f14 = Math.abs(f14);
                float f15 = 1.0f;
                f14 *= f15;
                int n10 = this.a;
                float f16 = n10;
                float f17 = f11 - f16;
                float f18 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
                if (f18 > 0 || (n10 = (int)((f12 = f14 - (f15 = (float)n10)) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1))) > 0) {
                    float f19 = f14 == f11 ? 0 : (f14 > f11 ? 1 : -1);
                    if (f19 > 0) {
                        object = this.getParent();
                        object.requestDisallowInterceptTouchEvent(bl);
                    } else {
                        f19 = (float)this.a(f13);
                        if (f19 != false) {
                            object = this.getParent();
                            object.requestDisallowInterceptTouchEvent(bl);
                        } else {
                            object = this.getParent();
                            n8 = 0;
                            f13 = 0.0f;
                            object.requestDisallowInterceptTouchEvent(false);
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

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        this.b(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }
}

