package com.transsion.room.fragment;

import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class o0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomFragment f60431a;

    public /* synthetic */ o0(RoomFragment roomFragment) {
        this.f60431a = roomFragment;
    }

    public final Object invoke(Object obj) {
        return RoomFragment$observerPublishEvent$1.d(this.f60431a, (PublishEvent) obj);
    }
}
