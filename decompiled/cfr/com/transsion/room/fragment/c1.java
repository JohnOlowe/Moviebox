/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.room.fragment.RoomHomeFragment;
import kotlin.jvm.functions.Function1;

public final class c1
implements Function1 {
    public final /* synthetic */ RoomHomeFragment a;

    public /* synthetic */ c1(RoomHomeFragment roomHomeFragment) {
        this.a = roomHomeFragment;
    }

    public final Object invoke(Object object) {
        RoomHomeFragment roomHomeFragment = this.a;
        object = (RoomBean)object;
        return RoomHomeFragment.O0(roomHomeFragment, (RoomBean)object);
    }
}

