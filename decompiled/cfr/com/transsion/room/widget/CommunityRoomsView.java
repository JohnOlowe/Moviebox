/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import bq.f0;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.CommunityRoomsAdapter;
import com.transsion.room.api.RoomsViewType;
import com.transsion.room.widget.RoomsHomeBaseView;
import g4.a;
import ig.f;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CommunityRoomsView
extends RoomsHomeBaseView {
    public CommunityRoomsView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public CommunityRoomsView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public CommunityRoomsView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        int n9 = R$layout.view_community_rooms;
        View.inflate((Context)object, n9, this);
        object = f0.a(this);
        this.setMViewBinding((a)object);
        int n10 = 12;
        n9 = dk.a.b(n10);
        n10 = dk.a.b(n10);
        this.setPadding(0, n9, 0, n10);
        this.initRecyclerView();
        object = this.getMAdapter();
        object2 = RoomsViewType.TYPE_ROOM_HOME;
        ((CommunityRoomsAdapter)object).I1((RoomsViewType)((Object)object2));
    }

    public /* synthetic */ CommunityRoomsView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final void E(int n8) {
        Object object = (f0)this.getMViewBinding();
        if (object != null && (object = ((f0)object).b) != null) {
            int n9 = ((RecyclerView)object).getItemDecorationCount();
            f f9 = null;
            if (n9 != 0) {
                ((RecyclerView)object).removeItemDecorationAt(0);
            }
            Object object2 = ((View)object).getLayoutParams();
            Intrinsics.f(object2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            object2 = (ViewGroup.MarginLayoutParams)object2;
            this.getMAdapter().J1(false);
            ((ViewGroup.MarginLayoutParams)object2).setMarginStart(0);
            ((ViewGroup.MarginLayoutParams)object2).setMarginEnd(0);
            Context context = ((View)object).getContext();
            NpaLinearLayoutManager npaLinearLayoutManager = new NpaLinearLayoutManager(context, 0, false);
            ((RecyclerView)object).setLayoutManager(npaLinearLayoutManager);
            int n10 = 2;
            float f10 = 11.5f;
            float f11 = 12.0f;
            f9 = new f(f10, 0.0f, f11, n10, null);
            ((RecyclerView)object).addItemDecoration(f9);
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
            object2 = this.getMAdapter();
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    public final List getDataList() {
        return this.getMAdapter().getData();
    }

    public RecyclerView getRecyclerView() {
        Object object = (f0)this.getMViewBinding();
        object = object != null ? ((f0)object).b : null;
        return object;
    }

    public Void getTitleView() {
        return null;
    }

    public void initRecyclerView() {
    }

    public void setList(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = list2.size();
        this.E(n8);
        super.setList(list2);
    }
}

