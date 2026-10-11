/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.test;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

public final class CustomViewGroup
extends ViewGroup {
    public CustomViewGroup(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public CustomViewGroup(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public CustomViewGroup(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    protected void onLayout(boolean n8, int n9, int n10, int n11, int n12) {
        n8 = this.getChildCount();
        for (n10 = 0; n10 < n8; ++n10) {
            View view = this.getChildAt(n10);
            n12 = view.getMeasuredWidth();
            int n13 = view.getMeasuredHeight();
            view.layout(0, 0, n12, n13);
        }
    }

    protected void onMeasure(int n8, int n9) {
        super.onMeasure(n8, n9);
        this.measureChildren(n8, n9);
        n8 = this.getChildCount();
        int n10 = 0;
        View view = null;
        int n11 = 0;
        for (n9 = 0; n9 < n8; ++n9) {
            view = this.getChildAt(n9);
            n11 = view.getMeasuredWidth();
            n10 = view.getMeasuredHeight();
            int n12 = n11;
            n11 = n10;
            n10 = n12;
        }
        this.setMeasuredDimension(n10, n11);
    }
}

