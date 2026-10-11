package com.transsion.room.widget;

import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class r implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomsHomeBaseView f60758a;

    public /* synthetic */ r(RoomsHomeBaseView roomsHomeBaseView) {
        this.f60758a = roomsHomeBaseView;
    }

    public final Object invoke(Object obj) {
        return RoomsHomeBaseView.A(this.f60758a, (JoinRoomEvent) obj);
    }
}
