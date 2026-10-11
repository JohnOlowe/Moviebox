/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment;
import kotlin.jvm.functions.Function1;

public final class m4
implements Function1 {
    public final /* synthetic */ RoomPostExploreFragment a;

    public /* synthetic */ m4(RoomPostExploreFragment roomPostExploreFragment) {
        this.a = roomPostExploreFragment;
    }

    public final Object invoke(Object object) {
        RoomPostExploreFragment roomPostExploreFragment = this.a;
        object = (PostSubjectBean)object;
        return RoomPostExploreFragment.F0(roomPostExploreFragment, (PostSubjectBean)object);
    }
}

