/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.fragment.RoomDetailFragmentNew;
import kotlin.jvm.functions.Function1;

public final class t
implements Function1 {
    public final /* synthetic */ RoomDetailFragmentNew a;

    public /* synthetic */ t(RoomDetailFragmentNew roomDetailFragmentNew) {
        this.a = roomDetailFragmentNew;
    }

    public final Object invoke(Object object) {
        RoomDetailFragmentNew roomDetailFragmentNew = this.a;
        object = (RoomItem)object;
        return RoomDetailFragmentNew.B0(roomDetailFragmentNew, (RoomItem)object);
    }
}

