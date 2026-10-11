/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class RoomPostViewModel$getRecommendRooms$1$a
implements c {
    final /* synthetic */ RoomPostViewModel a;

    RoomPostViewModel$getRecommendRooms$1$a(RoomPostViewModel roomPostViewModel) {
        this.a = roomPostViewModel;
    }

    public final Object a(RoomBean roomBean, Continuation continuation) {
        RoomPostViewModel.o(this.a).n(roomBean);
        return Unit.a;
    }
}

