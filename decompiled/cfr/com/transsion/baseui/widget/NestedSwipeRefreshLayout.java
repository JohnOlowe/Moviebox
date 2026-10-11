/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import kotlin.jvm.internal.Intrinsics;

public final class NestedSwipeRefreshLayout
extends SwipeRefreshLayout {
    public static final int $stable = 8;
    private final int R;
    private float S;
    private float T;
    private boolean U;

    public NestedSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        int n8;
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        super(context, attributeSet);
        this.R = n8 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        String string2 = "ev";
        Intrinsics.h(motionEvent, string2);
        int n8 = motionEvent.getAction();
        if (n8 != 0) {
            int n9 = 2;
            float f9 = 2.8E-45f;
            if (n8 == n9) {
                n8 = this.U ? 1 : 0;
                if (n8 != 0) {
                    return false;
                }
                float f10 = motionEvent.getY();
                f9 = motionEvent.getX();
                float f11 = this.T;
                f9 = Math.abs(f9 - f11);
                f11 = this.S;
                Math.abs(f10 - f11);
                f10 = this.R;
                n8 = f9 == f10 ? 0 : (f9 > f10 ? 1 : -1);
                if (n8 > 0) {
                    this.U = true;
                    return false;
                }
            }
        } else {
            float f12;
            this.S = f12 = motionEvent.getY();
            this.T = f12 = motionEvent.getX();
            this.U = false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}

