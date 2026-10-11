/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.room.fragment.RoomFragment;
import com.transsion.room.fragment.RoomFragment$observerPublishEvent$1;
import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.jvm.functions.Function1;

public final class o0
implements Function1 {
    public final /* synthetic */ RoomFragment a;

    public /* synthetic */ o0(RoomFragment roomFragment) {
        this.a = roomFragment;
    }

    public final Object invoke(Object object) {
        RoomFragment roomFragment = this.a;
        object = (PublishEvent)object;
        return RoomFragment$observerPublishEvent$1.a(roomFragment, (PublishEvent)object);
    }
}

