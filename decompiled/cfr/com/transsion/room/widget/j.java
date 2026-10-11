/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import com.transsion.room.widget.RoomsBaseView;
import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ RoomsBaseView a;

    public /* synthetic */ j(RoomsBaseView roomsBaseView) {
        this.a = roomsBaseView;
    }

    public final Object invoke(Object object) {
        RoomsBaseView roomsBaseView = this.a;
        object = (JoinRoomEvent)object;
        return RoomsBaseView.m(roomsBaseView, (JoinRoomEvent)object);
    }
}

