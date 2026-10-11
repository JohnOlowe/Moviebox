/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager$c;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.transsion.member.R$styleable;
import com.transsion.member.view.CheckInView$a;
import com.transsion.member.view.CheckInView$c;
import com.transsion.member.view.CheckInView$d;
import com.transsion.member.view.CheckInView$e;
import com.transsion.member.view.CheckInView$f;
import com.transsion.member.view.a;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CheckInView
extends RecyclerView {
    public static final int $stable = 0;
    public static final CheckInView$c Companion;
    public static final int TYPE_END_ACTIVE = 5;
    public static final int TYPE_END_DONE = 4;
    public static final int TYPE_END_UNACTIVE = 6;
    public static final int TYPE_ITEM_ACTIVE = 2;
    public static final int TYPE_ITEM_DONE = 1;
    public static final int TYPE_ITEM_UNACTIVE = 3;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private CheckInView$d g;
    private Function2 h;
    private int i;
    private int j;
    private int k;
    private float l;
    private float m;

    static {
        CheckInView$c checkInView$c;
        Companion = checkInView$c = new CheckInView$c(null);
        $stable = 8;
    }

    public CheckInView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public CheckInView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public CheckInView(Context object, AttributeSet attributeSet, int n8) {
        float f9;
        float f10;
        float f11;
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.j = n8 = 4;
        this.k = n9 = 2;
        this.l = f11 = 12.0f;
        this.m = f10 = 8.0f;
        int[] nArray = R$styleable.CheckInView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, nArray);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n10 = R$styleable.CheckInView_civ_length;
        this.i = n10 = ((TypedArray)object).getInt(n10, 7);
        n10 = R$styleable.CheckInView_civ_spanCount;
        this.j = n10 = ((TypedArray)object).getInt(n10, n8);
        n10 = R$styleable.CheckInView_civ_endSpanCount;
        this.k = n10 = ((TypedArray)object).getInt(n10, n9);
        n10 = R$styleable.CheckInView_civ_verticalSpace;
        this.l = f9 = ((TypedArray)object).getFloat(n10, f11);
        n10 = R$styleable.CheckInView_civ_horizontalSpace;
        this.m = f9 = ((TypedArray)object).getFloat(n10, f10);
        n10 = R$styleable.CheckInView_civ_unActiveItemLayout;
        n8 = 0x1090011;
        this.a = n10 = ((TypedArray)object).getResourceId(n10, n8);
        n9 = R$styleable.CheckInView_civ_doneItemLayout;
        this.b = n10 = ((TypedArray)object).getResourceId(n9, n10);
        n10 = R$styleable.CheckInView_civ_activeItemLayout;
        n9 = this.a;
        this.c = n10 = ((TypedArray)object).getResourceId(n10, n9);
        n10 = R$styleable.CheckInView_civ_unActiveEndLayout;
        this.d = n10 = ((TypedArray)object).getResourceId(n10, n8);
        n8 = R$styleable.CheckInView_civ_doneEndLayout;
        this.e = n10 = ((TypedArray)object).getResourceId(n8, n10);
        n10 = R$styleable.CheckInView_civ_activeEndLayout;
        n8 = this.d;
        this.f = n10 = ((TypedArray)object).getResourceId(n10, n8);
        ((TypedArray)object).recycle();
        this.setWillNotDraw(false);
    }

    public /* synthetic */ CheckInView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(CheckInView checkInView) {
        CheckInView.d(checkInView);
    }

    public static final /* synthetic */ int access$getActiveEndLayoutId$p(CheckInView checkInView) {
        return checkInView.f;
    }

    public static final /* synthetic */ int access$getActiveItemLayoutId$p(CheckInView checkInView) {
        return checkInView.c;
    }

    public static final /* synthetic */ Function2 access$getClickListener$p(CheckInView checkInView) {
        return checkInView.h;
    }

    public static final /* synthetic */ int access$getDoneEndLayoutId$p(CheckInView checkInView) {
        return checkInView.e;
    }

    public static final /* synthetic */ int access$getDoneItemLayoutId$p(CheckInView checkInView) {
        return checkInView.b;
    }

    public static final /* synthetic */ int access$getMaxLength$p(CheckInView checkInView) {
        return checkInView.i;
    }

    public static final /* synthetic */ int access$getUnActiveEndLayoutId$p(CheckInView checkInView) {
        return checkInView.d;
    }

    public static final /* synthetic */ int access$getUnActiveItemLayoutId$p(CheckInView checkInView) {
        return checkInView.a;
    }

    public static final /* synthetic */ CheckInView$d access$getViewBinder$p(CheckInView checkInView) {
        return checkInView.g;
    }

    private final void b() {
        Object object = this.getLayoutManager();
        int n8 = 0;
        if (object != null && (object = ((RecyclerView$m)object).getChildAt(0)) != null) {
            n8 = ((View)object).getMeasuredHeight();
        }
        int n9 = this.i;
        int n10 = this.j;
        n9 = n9 / n10 + 1;
        n8 *= n9;
        n9 = this.getPaddingTop();
        n10 = this.getPaddingBottom();
        object = this.getLayoutParams();
        ((ViewGroup.LayoutParams)object).height = n8 += (n9 += n10);
        this.setLayoutParams((ViewGroup.LayoutParams)object);
    }

    private final int c(float f9) {
        float f10 = this.getContext().getResources().getDisplayMetrics().density;
        return (int)(f9 * f10 + 0.5f);
    }

    private static final void d(CheckInView checkInView) {
        Object object = checkInView.getContext();
        int n8 = checkInView.j;
        Object object2 = new GridLayoutManager((Context)object, n8);
        object = new CheckInView$f(checkInView, (GridLayoutManager)object2);
        ((GridLayoutManager)object2).d0((GridLayoutManager$c)object);
        checkInView.setLayoutManager((RecyclerView$m)object2);
        object2 = new CheckInView$a(checkInView);
        checkInView.setAdapter((RecyclerView$Adapter)object2);
        int n9 = checkInView.j;
        n8 = checkInView.c(8.0f);
        int n10 = checkInView.c(12.0f);
        object2 = new CheckInView$e(checkInView, n9, n8, n10);
        checkInView.addItemDecoration((RecyclerView$l)object2);
        checkInView.b();
    }

    public final void notifyAllChange() {
        RecyclerView$Adapter recyclerView$Adapter = this.getAdapter();
        if (recyclerView$Adapter != null) {
            recyclerView$Adapter.notifyDataSetChanged();
        }
    }

    public final void notifyItemCheckInStateChange(int n8) {
        RecyclerView$Adapter recyclerView$Adapter = this.getAdapter();
        if (recyclerView$Adapter != null) {
            recyclerView$Adapter.notifyItemChanged(n8);
        }
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        a a9 = new a(this);
        this.post(a9);
    }

    public final void setDataViewBinder(CheckInView$d checkInView$d) {
        Intrinsics.h(checkInView$d, "binder");
        this.g = checkInView$d;
    }

    public final void setItemClicker(Function2 function2) {
        Intrinsics.h(function2, "listener");
        this.h = function2;
    }
}

