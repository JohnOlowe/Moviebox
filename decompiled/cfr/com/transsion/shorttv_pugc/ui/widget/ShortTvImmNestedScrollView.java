/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvImmNestedScrollView
extends NestedScrollView {
    public ShortTvImmNestedScrollView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ShortTvImmNestedScrollView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ShortTvImmNestedScrollView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object object = "ev";
        Intrinsics.h(motionEvent, (String)object);
        int n8 = motionEvent.getAction();
        int n9 = 1;
        int n10 = 0;
        if (n8) {
            if (n8 == n9) {
                object = this.getChildAt(0);
                n8 = ((View)object).getMeasuredHeight();
                if (n8 <= (n9 = this.getMeasuredHeight())) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                object = this.getParent();
                object.requestDisallowInterceptTouchEvent(false);
            }
        } else {
            object = this.getChildAt(0);
            n8 = ((View)object).getMeasuredHeight();
            if (n8 <= (n10 = this.getMeasuredHeight())) {
                return super.dispatchTouchEvent(motionEvent);
            }
            object = this.getParent();
            object.requestDisallowInterceptTouchEvent(n9 != 0);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

