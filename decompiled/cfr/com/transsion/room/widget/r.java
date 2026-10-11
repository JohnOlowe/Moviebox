/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import com.transsion.room.widget.RoomsHomeBaseView;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.jvm.functions.Function1;

public final class r
implements Function1 {
    public final /* synthetic */ RoomsHomeBaseView a;

    public /* synthetic */ r(RoomsHomeBaseView roomsHomeBaseView) {
        this.a = roomsHomeBaseView;
    }

    public final Object invoke(Object object) {
        RoomsHomeBaseView roomsHomeBaseView = this.a;
        object = (JoinRoomEvent)object;
        return RoomsHomeBaseView.k(roomsHomeBaseView, (JoinRoomEvent)object);
    }
}

