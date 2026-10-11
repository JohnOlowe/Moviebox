/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.widget.RoomsBaseView;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ RoomsBaseView a;

    public /* synthetic */ h(RoomsBaseView roomsBaseView) {
        this.a = roomsBaseView;
    }

    public final Object invoke(Object object) {
        RoomsBaseView roomsBaseView = this.a;
        object = (RoomNet)object;
        return RoomsBaseView.j(roomsBaseView, (RoomNet)object);
    }
}

