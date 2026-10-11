package com.transsion.room.widget;

import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class j implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomsBaseView f60751a;

    public /* synthetic */ j(RoomsBaseView roomsBaseView) {
        this.f60751a = roomsBaseView;
    }

    public final Object invoke(Object obj) {
        return RoomsBaseView.y(this.f60751a, (JoinRoomEvent) obj);
    }
}
