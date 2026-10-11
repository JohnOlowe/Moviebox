/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.RoomPostNewestFragment;
import kotlin.jvm.functions.Function1;

public final class b5
implements Function1 {
    public final /* synthetic */ RoomPostNewestFragment a;

    public /* synthetic */ b5(RoomPostNewestFragment roomPostNewestFragment) {
        this.a = roomPostNewestFragment;
    }

    public final Object invoke(Object object) {
        RoomPostNewestFragment roomPostNewestFragment = this.a;
        object = (PostSubjectBean)object;
        return RoomPostNewestFragment.C0(roomPostNewestFragment, (PostSubjectBean)object);
    }
}

