/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment;
import kotlin.jvm.functions.Function1;

public final class z4
implements Function1 {
    public final /* synthetic */ RoomPostNearbyFragment a;

    public /* synthetic */ z4(RoomPostNearbyFragment roomPostNearbyFragment) {
        this.a = roomPostNearbyFragment;
    }

    public final Object invoke(Object object) {
        RoomPostNearbyFragment roomPostNearbyFragment = this.a;
        object = (PostSubjectBean)object;
        return RoomPostNearbyFragment.F0(roomPostNearbyFragment, (PostSubjectBean)object);
    }
}

