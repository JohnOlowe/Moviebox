package com.transsion.room.fragment;

import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class y1 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomMyListFragment f60462a;

    public /* synthetic */ y1(RoomMyListFragment roomMyListFragment) {
        this.f60462a = roomMyListFragment;
    }

    public final Object invoke(Object obj) {
        return RoomMyListFragment.O0(this.f60462a, (JoinRoomEvent) obj);
    }
}
