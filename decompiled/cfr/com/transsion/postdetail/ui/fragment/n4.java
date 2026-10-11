/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment;
import kotlin.jvm.functions.Function1;

public final class n4
implements Function1 {
    public final /* synthetic */ RoomPostExploreFragment a;

    public /* synthetic */ n4(RoomPostExploreFragment roomPostExploreFragment) {
        this.a = roomPostExploreFragment;
    }

    public final Object invoke(Object object) {
        RoomPostExploreFragment roomPostExploreFragment = this.a;
        object = (PostSubjectBean)object;
        return RoomPostExploreFragment.C0(roomPostExploreFragment, (PostSubjectBean)object);
    }
}

