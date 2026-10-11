/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import com.transsnet.flow.event.sync.event.LikeEvent;
import kotlin.jvm.functions.Function1;

public final class y3
implements Function1 {
    public final /* synthetic */ RoomPostBaseFragment a;

    public /* synthetic */ y3(RoomPostBaseFragment roomPostBaseFragment) {
        this.a = roomPostBaseFragment;
    }

    public final Object invoke(Object object) {
        RoomPostBaseFragment roomPostBaseFragment = this.a;
        object = (LikeEvent)object;
        return RoomPostBaseFragment.v0(roomPostBaseFragment, (LikeEvent)object);
    }
}

