/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.RoomPostSubFragment;
import kotlin.jvm.functions.Function1;

public final class f5
implements Function1 {
    public final /* synthetic */ RoomPostSubFragment a;

    public /* synthetic */ f5(RoomPostSubFragment roomPostSubFragment) {
        this.a = roomPostSubFragment;
    }

    public final Object invoke(Object object) {
        RoomPostSubFragment roomPostSubFragment = this.a;
        object = (PostSubjectBean)object;
        return RoomPostSubFragment.C0(roomPostSubFragment, (PostSubjectBean)object);
    }
}

