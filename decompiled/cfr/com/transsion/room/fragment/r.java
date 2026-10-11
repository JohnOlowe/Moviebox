/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.fragment.RoomDetailFragment;
import kotlin.jvm.functions.Function1;

public final class r
implements Function1 {
    public final /* synthetic */ RoomDetailFragment a;

    public /* synthetic */ r(RoomDetailFragment roomDetailFragment) {
        this.a = roomDetailFragment;
    }

    public final Object invoke(Object object) {
        RoomDetailFragment roomDetailFragment = this.a;
        object = (RoomNet)object;
        return RoomDetailFragment.n0(roomDetailFragment, (RoomNet)object);
    }
}

