/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.room.fragment.RoomHomeFragment;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.jvm.functions.Function1;

public final class t0
implements Function1 {
    public final /* synthetic */ RoomHomeFragment a;

    public /* synthetic */ t0(RoomHomeFragment roomHomeFragment) {
        this.a = roomHomeFragment;
    }

    public final Object invoke(Object object) {
        RoomHomeFragment roomHomeFragment = this.a;
        object = (JoinRoomEvent)object;
        return RoomHomeFragment.N0(roomHomeFragment, (JoinRoomEvent)object);
    }
}

