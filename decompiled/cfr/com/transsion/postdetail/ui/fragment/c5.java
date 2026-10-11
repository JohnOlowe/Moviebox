/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.RoomPostPopularFragment;
import kotlin.jvm.functions.Function1;

public final class c5
implements Function1 {
    public final /* synthetic */ RoomPostPopularFragment a;

    public /* synthetic */ c5(RoomPostPopularFragment roomPostPopularFragment) {
        this.a = roomPostPopularFragment;
    }

    public final Object invoke(Object object) {
        RoomPostPopularFragment roomPostPopularFragment = this.a;
        object = (PostSubjectBean)object;
        return RoomPostPopularFragment.C0(roomPostPopularFragment, (PostSubjectBean)object);
    }
}

