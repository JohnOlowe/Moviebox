/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import bq.j0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.YourRoomsAdapter;
import com.transsion.room.helper.l;
import com.transsion.room.widget.a;
import com.transsion.room.widget.b;
import java.util.List;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import p6.d;

public final class MyRoomsView
extends ConstraintLayout {
    private final j0 a;
    private YourRoomsAdapter b;

    public MyRoomsView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public MyRoomsView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public MyRoomsView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object = new YourRoomsAdapter();
        object2 = new a(this);
        ((BaseQuickAdapter)object).w1((d)object2);
        this.b = object;
        object = this.getContext();
        int n9 = R$layout.view_your_rooms;
        View.inflate((Context)object, n9, this);
        object = j0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        object2 = ((j0)object).b;
        Context context = ((View)object2).getContext();
        Object object3 = new NpaGridLayoutManager(context, 4);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
        int n10 = dk.a.b(8);
        object3 = new ig.a(n10, 0, 0, 0);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
        object3 = this.b;
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        object = ((j0)object).c;
        object2 = new b(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public static /* synthetic */ void h(MyRoomsView myRoomsView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        MyRoomsView.l(myRoomsView, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void i(MyRoomsView myRoomsView, View view) {
        MyRoomsView.j(myRoomsView, view);
    }

    private static final void j(MyRoomsView myRoomsView, View view) {
        myRoomsView.m();
    }

    private final void k(RoomItem roomItem, int n8) {
        long l8 = 0L;
        Long l9 = l8;
        if (roomItem != null) {
            roomItem.setNewPostCount(l9);
        }
        this.b.notifyItemChanged(n8, l9);
    }

    private static final void l(MyRoomsView myRoomsView, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "v");
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 500L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof RoomItem;
        if ((object = n9 != 0 ? (RoomItem)object : null) == null) {
            return;
        }
        myRoomsView.n((RoomItem)object, n8);
    }

    private final void m() {
        l.a.a("room_home");
        Navigator navigator = TheRouter.c("/room/list").F("index", 0);
        Context context = this.getContext();
        Navigator.x(navigator, context, null, 2, null);
    }

    private final void n(RoomItem roomItem, int n8) {
        l.a.b("room_home", roomItem);
        Navigator navigator = TheRouter.c("/room/detail");
        Object object = roomItem.getGroupId();
        navigator = navigator.K("id", (String)object);
        object = this.getContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        this.k(roomItem, n8);
    }

    public final List getDataList() {
        return this.b.getData();
    }

    public final void setList(List list2) {
        Object object = "dataList";
        Intrinsics.h(list2, (String)object);
        int n8 = list2.size();
        String string2 = "tvMore";
        int n9 = 4;
        if (n8 > n9) {
            object = this.a.c;
            Intrinsics.g(object, string2);
            c.k((View)object);
            n8 = 0;
            object = null;
            list2 = list2.subList(0, n9);
        } else {
            object = this.a.c;
            Intrinsics.g(object, string2);
            c.g((View)object);
        }
        object = this.b;
        list2 = list2;
        ((BaseQuickAdapter)object).n1(list2);
    }
}

