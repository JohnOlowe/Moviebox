/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.room.viewmodel.RoomViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class RoomViewModel$getCommunityRooms$1$b
implements c {
    final /* synthetic */ RoomViewModel a;

    RoomViewModel$getCommunityRooms$1$b(RoomViewModel roomViewModel) {
        this.a = roomViewModel;
    }

    public final Object a(RoomBean roomBean, Continuation continuation) {
        RoomViewModel.h(this.a).n(roomBean);
        return Unit.a;
    }
}

