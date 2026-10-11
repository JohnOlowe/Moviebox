/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.publish.bean.PublishResult;
import com.transsion.room.fragment.RoomHomeFragment;
import kotlin.jvm.functions.Function1;

public final class q0
implements Function1 {
    public final /* synthetic */ RoomHomeFragment a;

    public /* synthetic */ q0(RoomHomeFragment roomHomeFragment) {
        this.a = roomHomeFragment;
    }

    public final Object invoke(Object object) {
        RoomHomeFragment roomHomeFragment = this.a;
        object = (PublishResult)object;
        return RoomHomeFragment.L0(roomHomeFragment, (PublishResult)object);
    }
}

