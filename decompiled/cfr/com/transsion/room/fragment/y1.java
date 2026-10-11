/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.room.fragment.RoomMyListFragment;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.jvm.functions.Function1;

public final class y1
implements Function1 {
    public final /* synthetic */ RoomMyListFragment a;

    public /* synthetic */ y1(RoomMyListFragment roomMyListFragment) {
        this.a = roomMyListFragment;
    }

    public final Object invoke(Object object) {
        RoomMyListFragment roomMyListFragment = this.a;
        object = (JoinRoomEvent)object;
        return RoomMyListFragment.L0(roomMyListFragment, (JoinRoomEvent)object);
    }
}

