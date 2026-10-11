/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.baseui.R$styleable;

public class PileLayout
extends ViewGroup {
    protected float a;
    protected float b;

    public PileLayout(Context context) {
        this(context, null, 0);
    }

    public PileLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PileLayout(Context object, AttributeSet attributeSet, int n8) {
        super((Context)object, attributeSet, n8);
        float f9;
        int[] nArray = R$styleable.PileLayout;
        object = ((Context)object).obtainStyledAttributes(attributeSet, nArray);
        int n9 = R$styleable.PileLayout_PileLayout_vertivalSpace;
        float f10 = this.dp2px(4.0f);
        this.a = f9 = ((TypedArray)object).getDimension(n9, f10);
        n9 = R$styleable.PileLayout_PileLayout_pileWidth;
        f10 = this.dp2px(10.0f);
        this.b = f9 = ((TypedArray)object).getDimension(n9, f10);
        ((TypedArray)object).recycle();
    }

    public float dp2px(float f9) {
        DisplayMetrics displayMetrics = this.getResources().getDisplayMetrics();
        return TypedValue.applyDimension(1, f9, displayMetrics);
    }

    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        int n8 = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(n8, n8);
        return marginLayoutParams;
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = this.getContext();
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        return marginLayoutParams;
    }

    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        return marginLayoutParams;
    }

    protected void onLayout(boolean bl, int n8, int n9, int n10, int n11) {
        PileLayout pileLayout = this;
        int n12 = n10 - n8;
        int n13 = this.getPaddingLeft();
        int n14 = this.getPaddingTop();
        int n15 = this.getChildCount();
        int n16 = 0;
        float f9 = 0.0f;
        int n17 = 0;
        float f10 = 0.0f;
        for (int i8 = 0; i8 < n15; ++i8) {
            int n18;
            View view = pileLayout.getChildAt(i8);
            int n19 = view.getVisibility();
            if (n19 == (n18 = 8)) continue;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)view.getLayoutParams();
            n18 = marginLayoutParams.leftMargin;
            int n20 = view.getMeasuredWidth();
            n18 += n20;
            n20 = marginLayoutParams.rightMargin;
            n18 += n20;
            n20 = n13 + n18;
            int n21 = this.getPaddingRight();
            if ((n20 += n21) > n12) {
                n13 = this.getPaddingLeft();
                float f11 = n14;
                f9 = n16;
                f10 = pileLayout.a;
                n14 = (int)(f11 += (f9 += f10));
                n16 = 0;
                f9 = 0.0f;
                n17 = 0;
                f10 = 0.0f;
            }
            n20 = marginLayoutParams.leftMargin;
            n21 = n13 + n20;
            int n22 = marginLayoutParams.topMargin + n14;
            n20 += n13;
            int n23 = view.getMeasuredWidth();
            n20 += n23;
            n23 = marginLayoutParams.topMargin + n14;
            int n24 = view.getMeasuredHeight();
            view.layout(n21, n22, n20, n23 += n24);
            n13 += n18;
            n18 = marginLayoutParams.topMargin;
            int n25 = view.getMeasuredHeight();
            n18 += n25;
            n25 = marginLayoutParams.bottomMargin;
            n18 += n25;
            n25 = n15 + -1;
            if (n17 != n25) {
                float f12 = n13;
                float f13 = pileLayout.b;
                n13 = (int)(f12 -= f13);
            }
            n16 = Math.max(n16, n18);
            ++n17;
        }
    }

    protected void onMeasure(int n8, int n9) {
        float f9;
        int n10;
        int n11;
        int n12;
        PileLayout pileLayout = this;
        super.onMeasure(n8, n9);
        int n13 = View.MeasureSpec.getMode(n8);
        int n14 = View.MeasureSpec.getSize(n8);
        int n15 = View.MeasureSpec.getMode(n9);
        int n16 = View.MeasureSpec.getSize(n9);
        int n17 = this.getChildCount();
        int n18 = 0;
        float f10 = 0.0f;
        int n19 = 0;
        float f11 = 0.0f;
        int n20 = 0;
        int n21 = 0;
        int n22 = 0;
        for (int i8 = 0; i8 < n17; ++i8) {
            View view = pileLayout.getChildAt(i8);
            n12 = view.getVisibility();
            if (n12 == (n11 = 8)) {
                n12 = n17 + -1;
                if (i8 == n12) {
                    n19 += n18;
                    n20 = Math.max(n20, n21);
                }
                n10 = n16;
            } else {
                Object object = this;
                int n23 = n8;
                int n24 = n18;
                n18 = n9;
                n10 = n16;
                n16 = n19;
                n19 = 0;
                f11 = 0.0f;
                this.measureChildWithMargins(view, n8, 0, n9, 0);
                object = (ViewGroup.MarginLayoutParams)view.getLayoutParams();
                n11 = view.getMeasuredWidth();
                n23 = ((ViewGroup.MarginLayoutParams)object).leftMargin;
                n11 += n23;
                n23 = ((ViewGroup.MarginLayoutParams)object).rightMargin;
                n11 += n23;
                n23 = view.getMeasuredHeight();
                int n25 = ((ViewGroup.MarginLayoutParams)object).topMargin;
                n23 += n25;
                n12 = ((ViewGroup.MarginLayoutParams)object).bottomMargin;
                n23 += n12;
                n12 = n21 + n11;
                float f12 = n12;
                if (n22 > 0) {
                    f10 = pileLayout.b;
                } else {
                    n18 = 0;
                    f10 = 0.0f;
                }
                f10 = f12 - f10;
                n19 = this.getPaddingLeft();
                n19 = n14 - n19;
                int n26 = this.getPaddingRight();
                f11 = n19 -= n26;
                n18 = f10 == f11 ? 0 : (f10 > f11 ? 1 : -1);
                if (n18 > 0) {
                    n20 = Math.max(n20, n21);
                    f9 = n16;
                    f12 = n24;
                    f10 = pileLayout.a;
                    n19 = (int)(f9 += (f12 += f10));
                    n21 = n11;
                    n18 = n23;
                    n22 = 0;
                } else {
                    if (n22 > 0) {
                        f9 = pileLayout.b;
                        n12 = (int)(f12 -= f9);
                    }
                    n11 = Math.max(n24, n23);
                    n21 = n12;
                    n18 = n11;
                    n19 = n16;
                }
                n12 = n17 + -1;
                if (i8 == n12) {
                    n12 = Math.max(n21, n20);
                    n19 += n18;
                    n20 = n12;
                }
                ++n22;
            }
            n16 = n10;
        }
        n10 = n16;
        n16 = n19;
        n12 = 0x40000000;
        f9 = 2.0f;
        if (n13 != n12) {
            n11 = this.getPaddingLeft();
            n20 += n11;
            n11 = this.getPaddingRight();
            n14 = n20 + n11;
        }
        if (n15 == n12) {
            n16 = n10;
        } else {
            n12 = this.getPaddingTop();
            n19 = n16 + n12;
            n12 = this.getPaddingBottom();
            n16 = n19 + n12;
        }
        pileLayout.setMeasuredDimension(n14, n16);
    }
}

