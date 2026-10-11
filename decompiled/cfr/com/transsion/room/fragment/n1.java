/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.room.fragment.RoomListFragment;
import kotlin.jvm.functions.Function1;

public final class n1
implements Function1 {
    public final /* synthetic */ RoomListFragment a;

    public /* synthetic */ n1(RoomListFragment roomListFragment) {
        this.a = roomListFragment;
    }

    public final Object invoke(Object object) {
        RoomListFragment roomListFragment = this.a;
        object = (RoomBean)object;
        return RoomListFragment.N0(roomListFragment, (RoomBean)object);
    }
}

