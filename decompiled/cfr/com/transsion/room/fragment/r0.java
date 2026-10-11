/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.room.api.RoomHomeCacheEvent;
import com.transsion.room.fragment.RoomHomeFragment;
import kotlin.jvm.functions.Function1;

public final class r0
implements Function1 {
    public final /* synthetic */ RoomHomeFragment a;

    public /* synthetic */ r0(RoomHomeFragment roomHomeFragment) {
        this.a = roomHomeFragment;
    }

    public final Object invoke(Object object) {
        RoomHomeFragment roomHomeFragment = this.a;
        object = (RoomHomeCacheEvent)object;
        return RoomHomeFragment.M0(roomHomeFragment, (RoomHomeCacheEvent)object);
    }
}

