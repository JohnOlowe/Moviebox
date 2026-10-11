/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.transsion.ad.view.ScrollDetectFrameLayout$ScrollDirection;
import com.transsion.ad.view.ScrollDetectFrameLayout$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ScrollDetectFrameLayout
extends FrameLayout {
    private ScrollDetectFrameLayout$a a;
    private float b;
    private float c;
    private boolean d;
    private final int e;

    public ScrollDetectFrameLayout(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public ScrollDetectFrameLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public ScrollDetectFrameLayout(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.e = 10;
    }

    public /* synthetic */ ScrollDetectFrameLayout(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int n8;
        int n9;
        float f9;
        Object object;
        int n10;
        if (motionEvent != null) {
            n10 = motionEvent.getAction();
            object = n10;
        } else {
            n10 = 0;
            f9 = 0.0f;
            object = null;
        }
        float f10 = 0.0f;
        if (object != null && (n9 = ((Integer)object).intValue()) == 0) {
            this.b = f9 = motionEvent.getX();
            this.c = f9 = motionEvent.getY();
            this.d = false;
            return super.dispatchTouchEvent(motionEvent);
        }
        n9 = 1;
        if (object != null) {
            n8 = (Integer)object;
            int n11 = 2;
            float f11 = 2.8E-45f;
            if (n8 == n11) {
                int n12;
                float f12;
                float f13;
                float f14;
                f9 = motionEvent.getX();
                f10 = motionEvent.getY();
                float f15 = this.b;
                f15 = f9 - f15;
                f11 = this.c;
                f11 = f10 - f11;
                int n13 = this.d;
                if (n13 == 0 && (n13 = (f14 = (f13 = Math.abs(f11)) - (f12 = (float)(n12 = this.e))) == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1)) > 0) {
                    this.d = n9;
                    ScrollDetectFrameLayout$a scrollDetectFrameLayout$a = this.a;
                    if (scrollDetectFrameLayout$a != null) {
                        scrollDetectFrameLayout$a.b();
                    }
                }
                if ((n9 = (int)(this.d ? 1 : 0)) != 0) {
                    Object var15_16 = null;
                    float f16 = f11 - 0.0f;
                    n9 = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
                    if (n9 > 0) {
                        ScrollDetectFrameLayout$ScrollDirection scrollDetectFrameLayout$ScrollDirection = ScrollDetectFrameLayout$ScrollDirection.DOWN;
                    } else {
                        ScrollDetectFrameLayout$ScrollDirection scrollDetectFrameLayout$ScrollDirection = ScrollDetectFrameLayout$ScrollDirection.UP;
                    }
                    ScrollDetectFrameLayout$a scrollDetectFrameLayout$a = this.a;
                    if (scrollDetectFrameLayout$a != null) {
                        void var15_19;
                        scrollDetectFrameLayout$a.c(f15, f11, (ScrollDetectFrameLayout$ScrollDirection)var15_19);
                    }
                }
                this.b = f9;
                this.c = f10;
                return super.dispatchTouchEvent(motionEvent);
            }
        }
        if (object == null || (n8 = ((Integer)object).intValue()) != n9) {
            if (object == null) {
                return super.dispatchTouchEvent(motionEvent);
            }
            n10 = (Integer)object;
            if (n10 != (n9 = 3)) return super.dispatchTouchEvent(motionEvent);
        }
        if ((n10 = (int)(this.d ? 1 : 0)) != 0 && (object = this.a) != null) {
            object.a();
        }
        this.d = false;
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setOnScrollListener(ScrollDetectFrameLayout$a scrollDetectFrameLayout$a) {
        Intrinsics.h(scrollDetectFrameLayout$a, "listener");
        this.a = scrollDetectFrameLayout$a;
    }
}

