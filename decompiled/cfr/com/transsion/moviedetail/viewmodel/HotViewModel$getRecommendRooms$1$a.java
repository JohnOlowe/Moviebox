/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.transsion.moviedetail.viewmodel.HotViewModel;
import com.transsion.moviedetailapi.bean.RoomBean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class HotViewModel$getRecommendRooms$1$a
implements c {
    final /* synthetic */ HotViewModel a;

    HotViewModel$getRecommendRooms$1$a(HotViewModel hotViewModel) {
        this.a = hotViewModel;
    }

    public final Object a(RoomBean roomBean, Continuation continuation) {
        HotViewModel.U(this.a).n(roomBean);
        return Unit.a;
    }
}

