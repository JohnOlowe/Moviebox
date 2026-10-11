/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.room.fragment.RoomListFragment;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.jvm.functions.Function1;

public final class o1
implements Function1 {
    public final /* synthetic */ RoomListFragment a;

    public /* synthetic */ o1(RoomListFragment roomListFragment) {
        this.a = roomListFragment;
    }

    public final Object invoke(Object object) {
        RoomListFragment roomListFragment = this.a;
        object = (JoinRoomEvent)object;
        return RoomListFragment.M0(roomListFragment, (JoinRoomEvent)object);
    }
}

