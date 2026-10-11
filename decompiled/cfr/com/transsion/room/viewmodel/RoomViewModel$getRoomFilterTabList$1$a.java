/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.transsion.moviedetailapi.bean.RoomFilterClasses;
import com.transsion.room.viewmodel.RoomViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class RoomViewModel$getRoomFilterTabList$1$a
implements c {
    final /* synthetic */ RoomViewModel a;

    RoomViewModel$getRoomFilterTabList$1$a(RoomViewModel roomViewModel) {
        this.a = roomViewModel;
    }

    public final Object a(RoomFilterClasses roomFilterClasses, Continuation continuation) {
        RoomViewModel.m(this.a).n(roomFilterClasses);
        return Unit.a;
    }
}

