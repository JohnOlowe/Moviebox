/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.moviedetailapi.bean.RoomItem;
import kotlin.jvm.internal.Intrinsics;

public final class RoomListBaseFragment$b
extends DiffUtil$e {
    RoomListBaseFragment$b() {
    }

    public boolean a(RoomItem object, RoomItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((RoomItem)object).getGroupId();
        object2 = ((RoomItem)object2).getGroupId();
        return Intrinsics.c(object, object2);
    }

    public boolean b(RoomItem object, RoomItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((RoomItem)object).getGroupId();
        object2 = ((RoomItem)object2).getGroupId();
        return Intrinsics.c(object, object2);
    }
}

