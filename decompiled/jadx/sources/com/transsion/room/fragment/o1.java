package com.transsion.room.fragment;

import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class o1 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomListFragment f60432a;

    public /* synthetic */ o1(RoomListFragment roomListFragment) {
        this.f60432a = roomListFragment;
    }

    public final Object invoke(Object obj) {
        return RoomListFragment.d1(this.f60432a, (JoinRoomEvent) obj);
    }
}
