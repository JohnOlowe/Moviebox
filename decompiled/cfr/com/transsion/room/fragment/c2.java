/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.room.fragment.RoomsFragment;
import kotlin.jvm.functions.Function1;

public final class c2
implements Function1 {
    public final /* synthetic */ RoomsFragment a;

    public /* synthetic */ c2(RoomsFragment roomsFragment) {
        this.a = roomsFragment;
    }

    public final Object invoke(Object object) {
        RoomsFragment roomsFragment = this.a;
        object = (RoomBean)object;
        return RoomsFragment.Q0(roomsFragment, (RoomBean)object);
    }
}

