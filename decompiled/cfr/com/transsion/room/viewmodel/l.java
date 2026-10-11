/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.transsion.room.viewmodel.RoomHotViewModel;
import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ RoomHotViewModel a;

    public /* synthetic */ l(RoomHotViewModel roomHotViewModel) {
        this.a = roomHotViewModel;
    }

    public final Object invoke(Object object) {
        RoomHotViewModel roomHotViewModel = this.a;
        object = (PublishEvent)object;
        return RoomHotViewModel.P(roomHotViewModel, (PublishEvent)object);
    }
}

