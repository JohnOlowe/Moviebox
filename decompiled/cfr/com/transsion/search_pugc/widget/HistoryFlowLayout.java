/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.transsion.search_pugc.widget.a;
import com.transsion.search_pugc.widget.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HistoryFlowLayout
extends ViewGroup {
    private int a;
    private boolean b;

    public HistoryFlowLayout(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public HistoryFlowLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public HistoryFlowLayout(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.a = 3;
    }

    public /* synthetic */ HistoryFlowLayout(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(HistoryFlowLayout historyFlowLayout, View view) {
        HistoryFlowLayout.d(historyFlowLayout, view);
    }

    public static /* synthetic */ void b(HistoryFlowLayout historyFlowLayout, View view) {
        HistoryFlowLayout.c(historyFlowLayout, view);
    }

    private static final void c(HistoryFlowLayout historyFlowLayout, View view) {
        historyFlowLayout.toggleExpanded();
    }

    private static final void d(HistoryFlowLayout historyFlowLayout, View view) {
        historyFlowLayout.toggleExpanded();
    }

    protected void onLayout(boolean n8, int n9, int n10, int n11, int n12) {
        int n13;
        int n14;
        Object object;
        block6: {
            n11 -= n9;
            n8 = this.getChildCount();
            n9 = 0;
            object = null;
            n12 = 0;
            n14 = 0;
            int n15 = 0;
            n13 = 0;
            int n16 = 0;
            for (n10 = 0; n10 < n8; ++n10) {
                View view = this.getChildAt(n10);
                int n17 = view.getMeasuredWidth();
                int n18 = view.getMeasuredHeight();
                int n19 = n12 + n17;
                if (n19 > n11) {
                    n14 += n15;
                    n12 = this.b ? 1 : 0;
                    if (n12 == 0 && ++n13 >= (n12 = this.a)) break block6;
                    n12 = 0;
                    n15 = 0;
                    n16 = 0;
                }
                n19 = n16 + n17;
                int n20 = n14 + n18;
                view.layout(n16, n14, n19, n20);
                n12 += n17;
                n15 = Math.max(n15, n18);
                n16 = n19;
            }
            n9 = n16;
        }
        n8 = this.b ? 1 : 0;
        if (n8 == 0 && n13 >= (n10 = this.a)) {
            object = this.getContext();
            Button button = new Button((Context)object);
            button.setText("\u5c55\u5f00");
            object = new a(this);
            button.setOnClickListener((View.OnClickListener)object);
            this.addView(button);
            n10 = button.getMeasuredWidth();
            n11 = button.getMeasuredHeight();
            button.layout(n9, n14, n10 += n9, n11 += n14);
        } else if (n8 != 0) {
            object = this.getContext();
            Button button = new Button((Context)object);
            button.setText("\u6536\u8d77");
            object = new b(this);
            button.setOnClickListener((View.OnClickListener)object);
            this.addView(button);
            n10 = button.getMeasuredWidth();
            n11 = button.getMeasuredHeight();
            button.layout(n9, n14, n10 += n9, n11 += n14);
        }
    }

    protected void onMeasure(int n8, int n9) {
        int n10;
        int n11;
        block3: {
            n11 = View.MeasureSpec.getSize(n8);
            int n12 = this.getChildCount();
            n10 = 0;
            int n13 = 0;
            int n14 = 0;
            int n15 = 0;
            int n16 = 0;
            for (int i8 = 0; i8 < n12; ++i8) {
                View view = this.getChildAt(i8);
                this.measureChild(view, n8, n9);
                int n17 = view.getMeasuredWidth();
                int n18 = view.getMeasuredHeight();
                int n19 = n13 + n17;
                if (n19 > n11) {
                    n14 += n15;
                    n13 = this.b ? 1 : 0;
                    if (n13 == 0 && ++n16 >= (n13 = this.a)) break block3;
                    n13 = 0;
                    n15 = 0;
                }
                n13 += n17;
                n15 = Math.max(n15, n18);
            }
            n10 = n15;
        }
        this.setMeasuredDimension(n11, n14 += n10);
    }

    public final void setMaxLines(int n8) {
        this.a = n8;
        this.requestLayout();
    }

    public final void toggleExpanded() {
        boolean bl;
        this.b = bl = this.b ^ true;
        this.requestLayout();
    }
}

