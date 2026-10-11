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
import bq.h0;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.RecommendRoomsAdapter;
import com.transsion.room.api.RoomsViewType;
import com.transsion.room.widget.RoomsBaseView;
import ig.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubjectDetailRoomsView
extends RoomsBaseView {
    public SubjectDetailRoomsView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public SubjectDetailRoomsView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public SubjectDetailRoomsView(Context object, AttributeSet object2, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        int n9 = R$layout.view_subject_detail_rooms;
        View.inflate((Context)object, n9, this);
        object = h0.a(this);
        this.setMViewBinding((g4.a)object);
        int n10 = dk.a.b(12);
        n9 = 0;
        this.setPadding(0, n10, 0, 0);
        this.initRecyclerView();
        object = this.getMAdapter();
        object2 = RoomsViewType.TYPE_SUBJECT_DETAIL;
        ((RecommendRoomsAdapter)object).G1((RoomsViewType)((Object)object2));
        object = (h0)this.getMViewBinding();
        if (object != null && (object = ((h0)object).c) != null) {
            super(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public /* synthetic */ SubjectDetailRoomsView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void D(SubjectDetailRoomsView subjectDetailRoomsView, View view) {
        SubjectDetailRoomsView.E(subjectDetailRoomsView, view);
    }

    private static final void E(SubjectDetailRoomsView subjectDetailRoomsView, View view) {
        subjectDetailRoomsView.B();
    }

    public RecyclerView getRecyclerView() {
        Object object = (h0)this.getMViewBinding();
        object = object != null ? ((h0)object).b : null;
        return object;
    }

    public AppCompatTextView getTitleView() {
        Object object = (h0)this.getMViewBinding();
        object = object != null ? ((h0)object).d : null;
        return object;
    }

    public void initRecyclerView() {
        Object object = (h0)this.getMViewBinding();
        if (object != null && (object = ((h0)object).b) != null) {
            Context context = ((View)object).getContext();
            Object object2 = new NpaGridLayoutManager(context, 3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            int n8 = 8;
            int n9 = dk.a.b(n8);
            n8 = dk.a.b(n8);
            object2 = new a(n9, n8, 0, 0);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
            object2 = this.getMAdapter();
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }
}

