/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment;
import com.transsion.room.api.bean.LocationPlace;
import kotlin.jvm.functions.Function1;

public final class r4
implements Function1 {
    public final /* synthetic */ RoomPostNearbyFragment a;

    public /* synthetic */ r4(RoomPostNearbyFragment roomPostNearbyFragment) {
        this.a = roomPostNearbyFragment;
    }

    public final Object invoke(Object object) {
        RoomPostNearbyFragment roomPostNearbyFragment = this.a;
        object = (LocationPlace)object;
        return RoomPostNearbyFragment.H0(roomPostNearbyFragment, (LocationPlace)object);
    }
}

