/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.widget.RoomsHomeBaseView;
import kotlin.jvm.functions.Function1;

public final class q
implements Function1 {
    public final /* synthetic */ RoomsHomeBaseView a;

    public /* synthetic */ q(RoomsHomeBaseView roomsHomeBaseView) {
        this.a = roomsHomeBaseView;
    }

    public final Object invoke(Object object) {
        RoomsHomeBaseView roomsHomeBaseView = this.a;
        object = (RoomNet)object;
        return RoomsHomeBaseView.n(roomsHomeBaseView, (RoomNet)object);
    }
}

