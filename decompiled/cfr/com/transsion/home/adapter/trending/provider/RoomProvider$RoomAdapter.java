/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.home.adapter.trending.provider.RoomProvider$RoomAdapter$RoomItemVH;
import com.transsion.home.adapter.trending.provider.z;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.helper.l;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import gl.h0;
import kotlin.jvm.internal.Intrinsics;

public final class RoomProvider$RoomAdapter
extends BaseQuickAdapter {
    public static final int G = 8;
    private final int F;

    public RoomProvider$RoomAdapter() {
        int n8 = R$layout.item_adapter_room_entrance_group;
        super(n8, null, 2, null);
        this.F = n8 = a.b(52);
    }

    public static /* synthetic */ void B1(RoomProvider$RoomAdapter roomProvider$RoomAdapter, RoomItem roomItem, View view) {
        RoomProvider$RoomAdapter.D1(roomProvider$RoomAdapter, roomItem, view);
    }

    private static final void D1(RoomProvider$RoomAdapter roomProvider$RoomAdapter, RoomItem roomItem, View view) {
        Intrinsics.e(view);
        roomProvider$RoomAdapter.F1(view, roomItem);
    }

    private final void F1(View object, RoomItem object2) {
        Object object3 = 0L;
        ((RoomItem)object2).setNewPostCount((Long)object3);
        object3 = l.a;
        String string2 = RoomProvider.F();
        String string3 = RoomProvider.E();
        ((l)object3).g(string2, string3, (RoomItem)object2);
        object3 = TheRouter.c("/room/detail");
        object2 = ((RoomItem)object2).getGroupId();
        object2 = ((Navigator)object3).K("id", (String)object2).z("need_start_room_home", false);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    protected void C1(RoomProvider$RoomAdapter$RoomItemVH object, RoomItem object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Object object3 = ((RecyclerView$b0)object).itemView;
        Object object4 = new z(this, (RoomItem)object2);
        ((View)object3).setOnClickListener((View.OnClickListener)object4);
        object3 = ((RoomProvider$RoomAdapter$RoomItemVH)object).f().e;
        object4 = ((RoomItem)object2).getName();
        ((TextView)object3).setText((CharSequence)object4);
        object3 = ((RoomItem)object2).getUserCount();
        if (object3 != null) {
            object3 = ((RoomItem)object2).getUserCount();
            Intrinsics.e(object3);
            long l8 = (Long)object3;
            object3 = k.d(l8);
        } else {
            object3 = "0";
        }
        object4 = ((RoomProvider$RoomAdapter$RoomItemVH)object).f().d;
        ((TextView)object4).setText((CharSequence)object3);
        object2 = ((RoomItem)object2).getAvatar();
        if (object2 != null) {
            object3 = f.a;
            object4 = this.getContext();
            object2 = ((f$a)object3).m((Context)object4).g((String)object2);
            int n8 = this.F;
            object2 = ((f$b)object2).m(n8);
            n8 = this.F;
            object2 = ((f$b)object2).c(n8);
            object = ((RoomProvider$RoomAdapter$RoomItemVH)object).f().c;
            object3 = "ivCover";
            Intrinsics.g(object, (String)object3);
            ((f$b)object2).d((ImageView)object);
        }
    }

    protected RoomProvider$RoomAdapter$RoomItemVH E1(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = h0.c(LayoutInflater.from(this.getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        RoomProvider$RoomAdapter$RoomItemVH roomProvider$RoomAdapter$RoomItemVH = new RoomProvider$RoomAdapter$RoomItemVH((h0)object);
        return roomProvider$RoomAdapter$RoomItemVH;
    }
}

