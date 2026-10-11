/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.jvm.functions.Function1;

public final class d4
implements Function1 {
    public final /* synthetic */ RoomPostBaseFragment a;

    public /* synthetic */ d4(RoomPostBaseFragment roomPostBaseFragment) {
        this.a = roomPostBaseFragment;
    }

    public final Object invoke(Object object) {
        RoomPostBaseFragment roomPostBaseFragment = this.a;
        object = (PublishEvent)object;
        return RoomPostBaseFragment.y0(roomPostBaseFragment, (PublishEvent)object);
    }
}

