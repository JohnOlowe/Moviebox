/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.RoomPostStaggeredFragment;
import kotlin.jvm.functions.Function1;

public final class d5
implements Function1 {
    public final /* synthetic */ RoomPostStaggeredFragment a;

    public /* synthetic */ d5(RoomPostStaggeredFragment roomPostStaggeredFragment) {
        this.a = roomPostStaggeredFragment;
    }

    public final Object invoke(Object object) {
        RoomPostStaggeredFragment roomPostStaggeredFragment = this.a;
        object = (PostSubjectBean)object;
        return RoomPostStaggeredFragment.C0(roomPostStaggeredFragment, (PostSubjectBean)object);
    }
}

