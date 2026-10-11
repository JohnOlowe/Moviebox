/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.guide;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.LinearLayoutCompat$a;
import com.blankj.utilcode.util.a0;
import com.transsion.subroom.R$drawable;
import com.transsion.subroom.R$styleable;
import kotlin.jvm.internal.Intrinsics;

public final class Indicator
extends LinearLayoutCompat {
    private int a;
    private int b;
    private int c;

    public Indicator(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public Indicator(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public Indicator(Context context, AttributeSet object, int n8) {
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object, n8);
        Object object2 = R$styleable.Indicator;
        object = context.obtainStyledAttributes((AttributeSet)object, (int[])object2);
        object2 = "obtainStyledAttributes(...)";
        Intrinsics.g(object, (String)object2);
        n8 = R$styleable.Indicator_CustomIndicatorSize;
        this.a = n8 = ((TypedArray)object).getInteger(n8, 0);
        n8 = R$styleable.Indicator_CustomHorizontalMargin;
        this.c = n8 = ((TypedArray)object).getDimensionPixelSize(n8, 0);
        n8 = R$styleable.Indicator_CustomSelectedIndex;
        this.b = n8 = ((TypedArray)object).getInteger(n8, 0);
        int n9 = this.a;
        if (n8 >= n9) {
            this.b = 0;
        }
        object2 = null;
        for (n8 = 0; n8 < n9; ++n8) {
            View view = new View(context);
            float f9 = 6.0f;
            int n10 = a0.a(f9);
            int n11 = a0.a(f9);
            LinearLayoutCompat$a linearLayoutCompat$a = new LinearLayoutCompat$a(n10, n11);
            if (n8 == 0) {
                n11 = 0;
                f9 = 0.0f;
            } else {
                n11 = this.c;
            }
            linearLayoutCompat$a.setMarginStart(n11);
            view.setLayoutParams(linearLayoutCompat$a);
            int n12 = this.b;
            if (n8 == n12) {
                n12 = R$drawable.guide_selected_dot;
                view.setBackgroundResource(n12);
            } else {
                n12 = R$drawable.guide_unselected_dot;
                view.setBackgroundResource(n12);
            }
            this.addView(view);
        }
        ((TypedArray)object).recycle();
    }

    private final void d(int n8) {
        int n9 = this.getChildCount();
        if (n8 >= n9) {
            return;
        }
        n9 = this.getChildCount();
        for (int i8 = 0; i8 < n9; ++i8) {
            int n10;
            View view = this.getChildAt(i8);
            if (i8 == n8) {
                n10 = R$drawable.guide_selected_dot;
                view.setBackgroundResource(n10);
                continue;
            }
            n10 = R$drawable.guide_unselected_dot;
            view.setBackgroundResource(n10);
        }
    }

    public final void select(int n8) {
        this.d(n8);
    }
}

