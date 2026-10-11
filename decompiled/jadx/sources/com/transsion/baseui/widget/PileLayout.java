package com.transsion.baseui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.baseui.R$styleable;

/* compiled from: source */
public class PileLayout extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    protected float f52781a;

    /* renamed from: b  reason: collision with root package name */
    protected float f52782b;

    public PileLayout(Context context) {
        this(context, (AttributeSet) null, 0);
    }

    public float dp2px(float f11) {
        return TypedValue.applyDimension(1, f11, getResources().getDisplayMetrics());
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = marginLayoutParams.leftMargin + childAt.getMeasuredWidth() + marginLayoutParams.rightMargin;
                if (paddingLeft + measuredWidth + getPaddingRight() > i15) {
                    paddingLeft = getPaddingLeft();
                    paddingTop = (int) (((float) paddingTop) + ((float) i16) + this.f52781a);
                    i16 = 0;
                    i17 = 0;
                }
                int i19 = marginLayoutParams.leftMargin;
                childAt.layout(paddingLeft + i19, marginLayoutParams.topMargin + paddingTop, i19 + paddingLeft + childAt.getMeasuredWidth(), marginLayoutParams.topMargin + paddingTop + childAt.getMeasuredHeight());
                paddingLeft += measuredWidth;
                int measuredHeight = marginLayoutParams.topMargin + childAt.getMeasuredHeight() + marginLayoutParams.bottomMargin;
                if (i17 != childCount - 1) {
                    paddingLeft = (int) (((float) paddingLeft) - this.f52782b);
                }
                i16 = Math.max(i16, measuredHeight);
                i17++;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i11, int i12) {
        int i13;
        int i14;
        float f11;
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int childCount = getChildCount();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        while (i17 < childCount) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() == 8) {
                if (i17 == childCount - 1) {
                    i16 += i15;
                    i18 = Math.max(i18, i19);
                }
                i14 = size2;
            } else {
                int i21 = i15;
                i14 = size2;
                int i22 = i16;
                measureChildWithMargins(childAt, i11, 0, i12, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                int i23 = i19 + measuredWidth;
                float f12 = (float) i23;
                if (i20 > 0) {
                    f11 = this.f52782b;
                } else {
                    f11 = 0.0f;
                }
                if (f12 - f11 > ((float) ((size - getPaddingLeft()) - getPaddingRight()))) {
                    i18 = Math.max(i18, i19);
                    i16 = (int) (((float) i22) + ((float) i21) + this.f52781a);
                    i19 = measuredWidth;
                    i15 = measuredHeight;
                    i20 = 0;
                } else {
                    if (i20 > 0) {
                        i23 = (int) (f12 - this.f52782b);
                    }
                    i19 = i23;
                    i15 = Math.max(i21, measuredHeight);
                    i16 = i22;
                }
                if (i17 == childCount - 1) {
                    i16 += i15;
                    i18 = Math.max(i19, i18);
                }
                i20++;
            }
            i17++;
            size2 = i14;
        }
        int i24 = size2;
        int i25 = i16;
        if (mode != 1073741824) {
            size = i18 + getPaddingLeft() + getPaddingRight();
        }
        if (mode2 == 1073741824) {
            i13 = i24;
        } else {
            i13 = i25 + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, i13);
    }

    public PileLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public PileLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PileLayout);
        this.f52781a = obtainStyledAttributes.getDimension(R$styleable.PileLayout_PileLayout_vertivalSpace, dp2px(4.0f));
        this.f52782b = obtainStyledAttributes.getDimension(R$styleable.PileLayout_PileLayout_pileWidth, dp2px(10.0f));
        obtainStyledAttributes.recycle();
    }
}
