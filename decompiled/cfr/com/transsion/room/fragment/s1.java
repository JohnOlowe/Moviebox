/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.room.api.bean.LocationPlace;
import com.transsion.room.fragment.RoomListFragment;
import kotlin.jvm.functions.Function1;

public final class s1
implements Function1 {
    public final /* synthetic */ RoomListFragment a;

    public /* synthetic */ s1(RoomListFragment roomListFragment) {
        this.a = roomListFragment;
    }

    public final Object invoke(Object object) {
        RoomListFragment roomListFragment = this.a;
        object = (LocationPlace)object;
        return RoomListFragment.S0(roomListFragment, (LocationPlace)object);
    }
}

