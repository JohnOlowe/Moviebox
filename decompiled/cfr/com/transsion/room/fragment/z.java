/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.fragment.RoomDetailFragmentNew;
import kotlin.jvm.functions.Function1;

public final class z
implements Function1 {
    public final /* synthetic */ RoomDetailFragmentNew a;

    public /* synthetic */ z(RoomDetailFragmentNew roomDetailFragmentNew) {
        this.a = roomDetailFragmentNew;
    }

    public final Object invoke(Object object) {
        RoomDetailFragmentNew roomDetailFragmentNew = this.a;
        object = (RoomNet)object;
        return RoomDetailFragmentNew.M0(roomDetailFragmentNew, (RoomNet)object);
    }
}

