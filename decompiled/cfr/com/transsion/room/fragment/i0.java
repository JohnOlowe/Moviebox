/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomFilterClasses;
import com.transsion.room.fragment.RoomFilterListFragment;
import kotlin.jvm.functions.Function1;

public final class i0
implements Function1 {
    public final /* synthetic */ RoomFilterListFragment a;

    public /* synthetic */ i0(RoomFilterListFragment roomFilterListFragment) {
        this.a = roomFilterListFragment;
    }

    public final Object invoke(Object object) {
        RoomFilterListFragment roomFilterListFragment = this.a;
        object = (RoomFilterClasses)object;
        return RoomFilterListFragment.l0(roomFilterListFragment, (RoomFilterClasses)object);
    }
}

