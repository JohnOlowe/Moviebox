/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import bq.i0;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.RecommendRoomsAdapter;
import com.transsion.room.api.RoomsViewType;
import com.transsion.room.widget.RoomsBaseView;
import ig.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingRoomsView
extends RoomsBaseView {
    public TrendingRoomsView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public TrendingRoomsView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public TrendingRoomsView(Context object, AttributeSet object2, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        int n9 = R$layout.view_trending_rooms;
        View.inflate((Context)object, n9, this);
        object = i0.a(this);
        this.setMViewBinding((g4.a)object);
        this.initRecyclerView();
        object = this.getMAdapter();
        object2 = RoomsViewType.TYPE_TRENDING;
        ((RecommendRoomsAdapter)object).G1((RoomsViewType)((Object)object2));
        object = (i0)this.getMViewBinding();
        if (object != null && (object = ((i0)object).b) != null) {
            super(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (i0)this.getMViewBinding()) != null && (object = ((i0)object).e) != null) {
            super(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public /* synthetic */ TrendingRoomsView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void D(TrendingRoomsView trendingRoomsView, View view) {
        TrendingRoomsView.G(trendingRoomsView, view);
    }

    public static /* synthetic */ void E(TrendingRoomsView trendingRoomsView, View view) {
        TrendingRoomsView.F(trendingRoomsView, view);
    }

    private static final void F(TrendingRoomsView trendingRoomsView, View view) {
        trendingRoomsView.A();
    }

    private static final void G(TrendingRoomsView trendingRoomsView, View view) {
        trendingRoomsView.B();
    }

    public RecyclerView getRecyclerView() {
        Object object = (i0)this.getMViewBinding();
        object = object != null ? ((i0)object).c : null;
        return object;
    }

    public AppCompatTextView getTitleView() {
        Object object = (i0)this.getMViewBinding();
        object = object != null ? ((i0)object).f : null;
        return object;
    }

    public void initRecyclerView() {
        Object object = (i0)this.getMViewBinding();
        if (object != null && (object = ((i0)object).c) != null) {
            Context context = ((View)object).getContext();
            int n8 = 1;
            Object object2 = new NpaGridLayoutManager(context, 3, n8, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            int n9 = 8;
            int n10 = dk.a.b(n9);
            n9 = dk.a.b(n9);
            object2 = new a(n10, n9, 0, 0);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
            object2 = this.getMAdapter();
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }
}

