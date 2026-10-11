/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import bq.z;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.view.BLTextView;
import com.transsion.moviedetailapi.bean.RoomFilter;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.RoomFilterTabListAdapter$FilterTabListItemVH;
import java.util.List;
import jg.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class RoomFilterTabListAdapter
extends BaseQuickAdapter {
    public RoomFilterTabListAdapter() {
        int n8 = R$layout.item_room_list_tab;
        super(n8, null, 2, null);
    }

    private final void E1(RoomFilterTabListAdapter$FilterTabListItemVH object, boolean bl) {
        int n8;
        ((RoomFilterTabListAdapter$FilterTabListItemVH)object).f().b.setSelected(bl);
        ((View)((RoomFilterTabListAdapter$FilterTabListItemVH)object).f().c).setSelected(bl);
        View view = ((RoomFilterTabListAdapter$FilterTabListItemVH)object).f().d;
        String string2 = "vSelected";
        Intrinsics.g(view, string2);
        if (bl) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = 8;
        }
        view.setVisibility(n8);
        view = ((RoomFilterTabListAdapter$FilterTabListItemVH)object).f().c;
        string2 = "getContext(...)";
        if (bl) {
            object = ((RecyclerView$b0)object).itemView.getContext();
            Intrinsics.g(object, string2);
            object = a.c((Context)object);
        } else {
            object = ((RecyclerView$b0)object).itemView.getContext();
            Intrinsics.g(object, string2);
            object = a.d((Context)object);
        }
        ((TextView)view).setTypeface((Typeface)object);
    }

    protected void B1(RoomFilterTabListAdapter$FilterTabListItemVH roomFilterTabListAdapter$FilterTabListItemVH, RoomFilter roomFilter) {
        Intrinsics.h(roomFilterTabListAdapter$FilterTabListItemVH, "holder");
        Intrinsics.h(roomFilter, "item");
        BLTextView bLTextView = roomFilterTabListAdapter$FilterTabListItemVH.f().c;
        String string2 = roomFilter.getTitle();
        bLTextView.setText(string2);
        boolean bl = roomFilter.isSelected();
        this.E1(roomFilterTabListAdapter$FilterTabListItemVH, bl);
    }

    protected void C1(RoomFilterTabListAdapter$FilterTabListItemVH roomFilterTabListAdapter$FilterTabListItemVH, RoomFilter object, List list2) {
        Intrinsics.h(roomFilterTabListAdapter$FilterTabListItemVH, "holder");
        Intrinsics.h(object, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.G(roomFilterTabListAdapter$FilterTabListItemVH, object, list2);
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        object = CollectionsKt.v0(list2);
        boolean bl2 = object instanceof Boolean;
        if (bl2) {
            object = (Boolean)object;
            bl = (Boolean)object;
            this.E1(roomFilterTabListAdapter$FilterTabListItemVH, bl);
        }
    }

    protected RoomFilterTabListAdapter$FilterTabListItemVH D1(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = z.c(LayoutInflater.from(this.getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        RoomFilterTabListAdapter$FilterTabListItemVH roomFilterTabListAdapter$FilterTabListItemVH = new RoomFilterTabListAdapter$FilterTabListItemVH((z)object);
        return roomFilterTabListAdapter$FilterTabListItemVH;
    }
}

