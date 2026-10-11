/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.room.fragment.RoomFragment;
import kotlin.jvm.functions.Function1;

public final class n0
implements Function1 {
    public final /* synthetic */ RoomFragment a;

    public /* synthetic */ n0(RoomFragment roomFragment) {
        this.a = roomFragment;
    }

    public final Object invoke(Object object) {
        RoomFragment roomFragment = this.a;
        object = (RoomBean)object;
        return RoomFragment.b0(roomFragment, (RoomBean)object);
    }
}

