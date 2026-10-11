package com.transsion.room.fragment;

import com.transsnet.flow.event.sync.event.JoinRoomEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class t0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomHomeFragment f60446a;

    public /* synthetic */ t0(RoomHomeFragment roomHomeFragment) {
        this.f60446a = roomHomeFragment;
    }

    public final Object invoke(Object obj) {
        return RoomHomeFragment.l1(this.f60446a, (JoinRoomEvent) obj);
    }
}
