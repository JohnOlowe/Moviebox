/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.room.fragment.RoomMyListFragment;
import kotlin.jvm.functions.Function1;

public final class z1
implements Function1 {
    public final /* synthetic */ RoomMyListFragment a;

    public /* synthetic */ z1(RoomMyListFragment roomMyListFragment) {
        this.a = roomMyListFragment;
    }

    public final Object invoke(Object object) {
        RoomMyListFragment roomMyListFragment = this.a;
        object = (RoomBean)object;
        return RoomMyListFragment.K0(roomMyListFragment, (RoomBean)object);
    }
}

