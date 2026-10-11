/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.room.viewmodel.RoomViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class RoomViewModel$getRoomList$1$a
implements c {
    final /* synthetic */ boolean a;
    final /* synthetic */ RoomViewModel b;

    RoomViewModel$getRoomList$1$a(boolean bl, RoomViewModel roomViewModel) {
        this.a = bl;
        this.b = roomViewModel;
    }

    public final Object a(RoomBean roomBean, Continuation continuation) {
        if (roomBean != null) {
            boolean bl = this.a;
            roomBean.setRefresh(bl);
        }
        RoomViewModel.n(this.b).n(roomBean);
        return Unit.a;
    }
}

