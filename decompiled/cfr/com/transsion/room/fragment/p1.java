/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.room.fragment.RoomListFragment;
import kotlin.jvm.functions.Function1;

public final class p1
implements Function1 {
    public final /* synthetic */ RoomListFragment a;

    public /* synthetic */ p1(RoomListFragment roomListFragment) {
        this.a = roomListFragment;
    }

    public final Object invoke(Object object) {
        RoomListFragment roomListFragment = this.a;
        boolean bl = (Boolean)object;
        return RoomListFragment.Q0(roomListFragment, bl);
    }
}

