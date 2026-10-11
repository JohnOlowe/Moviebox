/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.fragment.RoomDetailFragment;
import kotlin.jvm.functions.Function1;

public final class p
implements Function1 {
    public final /* synthetic */ RoomDetailFragment a;

    public /* synthetic */ p(RoomDetailFragment roomDetailFragment) {
        this.a = roomDetailFragment;
    }

    public final Object invoke(Object object) {
        RoomDetailFragment roomDetailFragment = this.a;
        object = (RoomItem)object;
        return RoomDetailFragment.t0(roomDetailFragment, (RoomItem)object);
    }
}

