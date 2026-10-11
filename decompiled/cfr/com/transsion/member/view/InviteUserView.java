/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.member.R$styleable;
import com.transsion.member.view.InviteUserView$a;
import com.transsion.member.view.InviteUserView$b;
import com.transsion.member.view.InviteUserView$c;
import com.transsion.member.view.InviteUserView$d;
import com.transsion.member.view.InviteUserView$f;
import com.transsion.member.view.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class InviteUserView
extends RecyclerView {
    public static final int $stable = 0;
    public static final InviteUserView$b Companion;
    public static final int TYPE_ITEM_ACTIVE = 2;
    public static final int TYPE_ITEM_DONE = 1;
    public static final int TYPE_ITEM_LOADMORE = 4;
    public static final int TYPE_ITEM_UNACTIVE = 3;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private List f;
    private InviteUserView$c g;
    private Function2 h;
    private float i;
    private boolean j;
    private boolean k;
    private boolean l;

    static {
        InviteUserView$b inviteUserView$b;
        Companion = inviteUserView$b = new InviteUserView$b(null);
        $stable = 8;
    }

    public InviteUserView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public InviteUserView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public InviteUserView(Context object, AttributeSet attributeSet, int n8) {
        float f9;
        float f10;
        ArrayList arrayList;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.e = n8 = 5;
        this.f = arrayList = new ArrayList();
        this.i = f10 = 8.0f;
        int[] nArray = R$styleable.InviteUserView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, nArray);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n9 = R$styleable.InviteUserView_iuv_inviteViewHorizontalSpace;
        this.i = f9 = ((TypedArray)object).getFloat(n9, f10);
        n9 = R$styleable.InviteUserView_iuv_doneItemLayout;
        int n10 = 0x1090011;
        this.a = n9 = ((TypedArray)object).getResourceId(n9, n10);
        n9 = R$styleable.InviteUserView_iuv_unActiveItemLayout;
        this.c = n9 = ((TypedArray)object).getResourceId(n9, n10);
        n10 = R$styleable.InviteUserView_iuv_activeItemLayout;
        this.b = n9 = ((TypedArray)object).getResourceId(n10, n9);
        n9 = R$styleable.InviteUserView_iuv_loadMoreItemLayout;
        this.d = n9 = ((TypedArray)object).getResourceId(n9, 0);
        n9 = R$styleable.InviteUserView_iuv_length;
        this.e = n9 = ((TypedArray)object).getInt(n9, n8);
        n9 = R$styleable.InviteUserView_iuv_loadMoreEnable;
        n9 = ((TypedArray)object).getBoolean(n9, false) ? 1 : 0;
        this.j = n9;
        ((TypedArray)object).recycle();
        this.setWillNotDraw(false);
        object = new InviteUserView$a(this);
        this.addOnScrollListener((RecyclerView$r)object);
    }

    public /* synthetic */ InviteUserView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(InviteUserView inviteUserView) {
        InviteUserView.d(inviteUserView);
    }

    public static final /* synthetic */ int access$dpToPx(InviteUserView inviteUserView, float f9) {
        return inviteUserView.c(f9);
    }

    public static final /* synthetic */ int access$getActiveItemLayoutId$p(InviteUserView inviteUserView) {
        return inviteUserView.b;
    }

    public static final /* synthetic */ Function2 access$getClickListener$p(InviteUserView inviteUserView) {
        return inviteUserView.h;
    }

    public static final /* synthetic */ int access$getDoneItemLayoutId$p(InviteUserView inviteUserView) {
        return inviteUserView.a;
    }

    public static final /* synthetic */ List access$getList$p(InviteUserView inviteUserView) {
        return inviteUserView.f;
    }

    public static final /* synthetic */ boolean access$getLoadMoreEnable$p(InviteUserView inviteUserView) {
        return inviteUserView.j;
    }

    public static final /* synthetic */ int access$getLoadMoreItemLayoutId$p(InviteUserView inviteUserView) {
        return inviteUserView.d;
    }

    public static final /* synthetic */ boolean access$getNeedShowLoadMoreDismissAnimation$p(InviteUserView inviteUserView) {
        return inviteUserView.l;
    }

    public static final /* synthetic */ float access$getSpaceH$p(InviteUserView inviteUserView) {
        return inviteUserView.i;
    }

    public static final /* synthetic */ int access$getUnActiveItemLayoutId$p(InviteUserView inviteUserView) {
        return inviteUserView.c;
    }

    public static final /* synthetic */ InviteUserView$c access$getViewBinder$p(InviteUserView inviteUserView) {
        return inviteUserView.g;
    }

    public static final /* synthetic */ boolean access$isLoadMoreLoading$p(InviteUserView inviteUserView) {
        return inviteUserView.k;
    }

    public static final /* synthetic */ void access$setLoadMoreLoading$p(InviteUserView inviteUserView, boolean bl) {
        inviteUserView.k = bl;
    }

    public static final /* synthetic */ void access$setNeedShowLoadMoreDismissAnimation$p(InviteUserView inviteUserView, boolean bl) {
        inviteUserView.l = bl;
    }

    private final void b() {
        Object object = this.getLayoutManager();
        int n8 = 0;
        if (object != null && (object = ((RecyclerView$m)object).getChildAt(0)) != null) {
            n8 = ((View)object).getMeasuredHeight();
        }
        int n9 = this.getPaddingTop();
        int n10 = this.getPaddingBottom();
        object = this.getLayoutParams();
        ((ViewGroup.LayoutParams)object).height = n8 += (n9 += n10);
        this.setLayoutParams((ViewGroup.LayoutParams)object);
    }

    private final int c(float f9) {
        float f10 = this.getContext().getResources().getDisplayMetrics().density;
        return (int)(f9 * f10 + 0.5f);
    }

    private static final void d(InviteUserView inviteUserView) {
        Context context = inviteUserView.getContext();
        Object object = new LinearLayoutManager(context, 0, false);
        inviteUserView.setLayoutManager((RecyclerView$m)object);
        int n8 = inviteUserView.getMeasuredWidth();
        float f9 = inviteUserView.i;
        int n9 = inviteUserView.c(f9);
        int n10 = inviteUserView.e;
        int n11 = n10 + -1;
        n8 = (n8 - (n9 *= n11)) / n10;
        object = new InviteUserView$d(inviteUserView, n8);
        inviteUserView.setAdapter((RecyclerView$Adapter)object);
        float f10 = inviteUserView.i;
        n8 = inviteUserView.c(f10);
        object = new InviteUserView$f(inviteUserView, n8);
        inviteUserView.addItemDecoration((RecyclerView$l)object);
        inviteUserView.b();
    }

    public final List getData() {
        return this.f;
    }

    public final boolean isLoadingMoreState() {
        return this.k;
    }

    public final void notifyAllItemInviteUserStateChange() {
        RecyclerView$Adapter recyclerView$Adapter = this.getAdapter();
        if (recyclerView$Adapter != null) {
            recyclerView$Adapter.notifyDataSetChanged();
        }
    }

    public final void notifyItemInviteUserStateChange(int n8) {
        RecyclerView$Adapter recyclerView$Adapter = this.getAdapter();
        if (recyclerView$Adapter != null) {
            recyclerView$Adapter.notifyItemChanged(n8);
        }
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        c c9 = new c(this);
        this.post(c9);
    }

    public final void onLoadMoreCompleted(List object) {
        int n8;
        Intrinsics.h(object, "newList");
        this.k = false;
        Object object2 = this.f;
        int n9 = object2.size();
        List list2 = this.f;
        object = (Collection)object;
        list2.addAll(object);
        object = this.getAdapter();
        if (object != null) {
            list2 = this.f;
            n8 = list2.size();
            ((RecyclerView$Adapter)object).notifyItemRangeInserted(n9, n8);
        }
        int n10 = 1;
        this.l = n10;
        object2 = this.getAdapter();
        if (object2 != null) {
            list2 = this.f;
            n8 = list2.size() + n10;
            ((RecyclerView$Adapter)object2).notifyItemChanged(n8);
        }
    }

    public final void setData(List object) {
        String string2 = "list";
        Intrinsics.h(object, string2);
        object = CollectionsKt.U0((Collection)object);
        this.f = object;
        object = this.getAdapter();
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    public final void setDataViewBinder(InviteUserView$c inviteUserView$c) {
        Intrinsics.h(inviteUserView$c, "binder");
        this.g = inviteUserView$c;
    }

    public final void setItemClicker(Function2 function2) {
        Intrinsics.h(function2, "listener");
        this.h = function2;
    }

    public final void setLoadMoreEnable(boolean bl) {
        this.j = bl;
        RecyclerView$Adapter recyclerView$Adapter = this.getAdapter();
        if (recyclerView$Adapter != null) {
            recyclerView$Adapter.notifyDataSetChanged();
        }
    }
}

