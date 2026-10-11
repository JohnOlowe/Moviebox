/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment;
import kotlin.jvm.functions.Function1;

public final class a5
implements Function1 {
    public final /* synthetic */ RoomPostNearbyFragment a;

    public /* synthetic */ a5(RoomPostNearbyFragment roomPostNearbyFragment) {
        this.a = roomPostNearbyFragment;
    }

    public final Object invoke(Object object) {
        RoomPostNearbyFragment roomPostNearbyFragment = this.a;
        object = (RoomBean)object;
        return RoomPostNearbyFragment.G0(roomPostNearbyFragment, (RoomBean)object);
    }
}

