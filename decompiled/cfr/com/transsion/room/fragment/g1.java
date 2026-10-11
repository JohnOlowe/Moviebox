/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.fragment.RoomListBaseFragment;
import kotlin.jvm.functions.Function1;

public final class g1
implements Function1 {
    public final /* synthetic */ RoomListBaseFragment a;

    public /* synthetic */ g1(RoomListBaseFragment roomListBaseFragment) {
        this.a = roomListBaseFragment;
    }

    public final Object invoke(Object object) {
        RoomListBaseFragment roomListBaseFragment = this.a;
        object = (RoomNet)object;
        return RoomListBaseFragment.k0(roomListBaseFragment, (RoomNet)object);
    }
}

