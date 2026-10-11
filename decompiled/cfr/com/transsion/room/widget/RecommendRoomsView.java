/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import bq.g0;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.RecommendRoomsAdapter;
import com.transsion.room.api.RoomsViewType;
import com.transsion.room.widget.RoomsBaseView;
import ig.a;
import ig.f;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RecommendRoomsView
extends RoomsBaseView {
    public RecommendRoomsView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public RecommendRoomsView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public RecommendRoomsView(Context object, AttributeSet object2, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        int n9 = R$layout.view_recommend_rooms;
        View.inflate((Context)object, n9, this);
        object = g0.a(this);
        this.setMViewBinding((g4.a)object);
        int n10 = 12;
        n9 = dk.a.b(n10);
        n10 = dk.a.b(n10);
        n8 = 0;
        this.setPadding(0, n9, 0, n10);
        this.initRecyclerView();
        object = this.getMAdapter();
        object2 = RoomsViewType.TYPE_ROOM_HOME;
        ((RecommendRoomsAdapter)object).G1((RoomsViewType)((Object)object2));
        object = (g0)this.getMViewBinding();
        if (object != null && (object = ((g0)object).c) != null) {
            super(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public /* synthetic */ RecommendRoomsView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void D(RecommendRoomsView recommendRoomsView, View view) {
        RecommendRoomsView.E(recommendRoomsView, view);
    }

    private static final void E(RecommendRoomsView recommendRoomsView, View view) {
        recommendRoomsView.B();
    }

    private final void F(int n8) {
        Object object = (g0)this.getMViewBinding();
        if (object != null && (object = ((g0)object).b) != null) {
            Object object2;
            int n9 = ((RecyclerView)object).getItemDecorationCount();
            int n10 = 0;
            if (n9 != 0) {
                ((RecyclerView)object).removeItemDecorationAt(0);
            }
            ViewGroup.LayoutParams layoutParams = ((View)object).getLayoutParams();
            Object object3 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
            Intrinsics.f(layoutParams, (String)object3);
            layoutParams = (ViewGroup.MarginLayoutParams)layoutParams;
            int n11 = 8;
            if (n8 >= n11) {
                this.getMAdapter().H1(false);
                ((ViewGroup.MarginLayoutParams)layoutParams).setMarginStart(0);
                ((ViewGroup.MarginLayoutParams)layoutParams).setMarginEnd(0);
                Context context = ((View)object).getContext();
                float f9 = 2.8E-45f;
                object2 = new NpaGridLayoutManager(context, 2, 0, false);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
                n10 = dk.a.b(n11);
                n11 = dk.a.b(n11);
                int n12 = 12;
                int n13 = dk.a.b(n12);
                n12 = dk.a.b(n12);
                object2 = new a(n10, n11, n13, n12);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
            } else {
                int n14 = 3;
                if (n8 > n14) {
                    this.getMAdapter().H1(false);
                    ((ViewGroup.MarginLayoutParams)layoutParams).setMarginStart(0);
                    ((ViewGroup.MarginLayoutParams)layoutParams).setMarginEnd(0);
                    object3 = ((View)object).getContext();
                    object2 = new NpaLinearLayoutManager((Context)object3, 0, false);
                    ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
                    int n15 = 2;
                    int n16 = 0x41000000;
                    float f10 = 8.0f;
                    float f11 = 12.0f;
                    Object object4 = object2;
                    object2 = new f(f10, 0.0f, f11, n15, null);
                    ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
                } else {
                    object2 = this.getMAdapter();
                    boolean bl = true;
                    float f12 = Float.MIN_VALUE;
                    ((RecommendRoomsAdapter)object2).H1(bl);
                    n8 = dk.a.b(n11);
                    ((ViewGroup.MarginLayoutParams)layoutParams).setMarginStart(n8);
                    n8 = dk.a.b(n11);
                    ((ViewGroup.MarginLayoutParams)layoutParams).setMarginEnd(n8);
                    Context context = ((View)object).getContext();
                    object2 = new NpaGridLayoutManager(context, n14);
                    ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
                    n14 = dk.a.b(n11);
                    n11 = dk.a.b(n11);
                    object2 = new a(n14, n11, 0, 0);
                    ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
                }
            }
            ((View)object).setLayoutParams(layoutParams);
            object2 = this.getMAdapter();
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    public RecyclerView getRecyclerView() {
        Object object = (g0)this.getMViewBinding();
        object = object != null ? ((g0)object).b : null;
        return object;
    }

    public AppCompatTextView getTitleView() {
        Object object = (g0)this.getMViewBinding();
        object = object != null ? ((g0)object).d : null;
        return object;
    }

    public void initRecyclerView() {
    }

    public void setList(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = list2.size();
        this.F(n8);
        super.setList(list2);
    }
}

