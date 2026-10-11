/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.moviedetailapi.bean.RoomItem;
import kotlin.jvm.internal.Intrinsics;

public final class RoomFragment$b
extends DiffUtil$e {
    RoomFragment$b() {
    }

    public boolean a(RoomItem object, RoomItem object2) {
        boolean bl;
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        String string2 = ((RoomItem)object).getCreatorId();
        String string3 = ((RoomItem)object2).getCreatorId();
        boolean bl2 = Intrinsics.c(string2, string3);
        if (bl2 && (bl = Intrinsics.c(object = ((RoomItem)object).getName(), object2 = ((RoomItem)object2).getName()))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public boolean b(RoomItem object, RoomItem object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((RoomItem)object).getGroupId();
        object2 = ((RoomItem)object2).getGroupId();
        return Intrinsics.c(object, object2);
    }
}

