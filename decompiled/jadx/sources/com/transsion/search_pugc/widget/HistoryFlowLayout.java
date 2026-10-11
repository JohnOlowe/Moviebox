package com.transsion.search_pugc.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001e¨\u0006 "}, d2 = {"Lcom/transsion/search_pugc/widget/HistoryFlowLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "maxLines", "", "setMaxLines", "(I)V", "toggleExpanded", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "a", "I", "Z", "isExpanded", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class HistoryFlowLayout extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private int f64747a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f64748b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HistoryFlowLayout(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void c(HistoryFlowLayout historyFlowLayout, View view) {
        historyFlowLayout.toggleExpanded();
    }

    /* access modifiers changed from: private */
    public static final void d(HistoryFlowLayout historyFlowLayout, View view) {
        historyFlowLayout.toggleExpanded();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        int i15 = i13 - i11;
        int childCount = getChildCount();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            if (i17 >= childCount) {
                i16 = i22;
                break;
            }
            View childAt = getChildAt(i17);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (i18 + measuredWidth > i15) {
                i19 += i20;
                i21++;
                if (!this.f64748b && i21 >= this.f64747a) {
                    break;
                }
                i18 = 0;
                i20 = 0;
                i22 = 0;
            }
            int i23 = i22 + measuredWidth;
            childAt.layout(i22, i19, i23, i19 + measuredHeight);
            i18 += measuredWidth;
            i20 = Math.max(i20, measuredHeight);
            i17++;
            i22 = i23;
        }
        boolean z11 = this.f64748b;
        if (!z11 && i21 >= this.f64747a) {
            Button button = new Button(getContext());
            button.setText("展开");
            button.setOnClickListener(new a(this));
            addView(button);
            button.layout(i16, i19, button.getMeasuredWidth() + i16, button.getMeasuredHeight() + i19);
        } else if (z11) {
            Button button2 = new Button(getContext());
            button2.setText("收起");
            button2.setOnClickListener(new b(this));
            addView(button2);
            button2.layout(i16, i19, button2.getMeasuredWidth() + i16, button2.getMeasuredHeight() + i19);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int childCount = getChildCount();
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i14 >= childCount) {
                i13 = i17;
                break;
            }
            View childAt = getChildAt(i14);
            measureChild(childAt, i11, i12);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (i15 + measuredWidth > size) {
                i16 += i17;
                i18++;
                if (!this.f64748b && i18 >= this.f64747a) {
                    break;
                }
                i15 = 0;
                i17 = 0;
            }
            i15 += measuredWidth;
            i17 = Math.max(i17, measuredHeight);
            i14++;
        }
        setMeasuredDimension(size, i16 + i13);
    }

    public final void setMaxLines(int i11) {
        this.f64747a = i11;
        requestLayout();
    }

    public final void toggleExpanded() {
        this.f64748b = !this.f64748b;
        requestLayout();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HistoryFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HistoryFlowLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HistoryFlowLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f64747a = 3;
    }
}
