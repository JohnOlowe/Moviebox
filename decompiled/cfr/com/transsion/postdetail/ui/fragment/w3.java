/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import kotlin.jvm.functions.Function1;

public final class w3
implements Function1 {
    public final /* synthetic */ RoomPostBaseFragment a;

    public /* synthetic */ w3(RoomPostBaseFragment roomPostBaseFragment) {
        this.a = roomPostBaseFragment;
    }

    public final Object invoke(Object object) {
        RoomPostBaseFragment roomPostBaseFragment = this.a;
        object = (PostSubjectItem)object;
        return RoomPostBaseFragment.q0(roomPostBaseFragment, (PostSubjectItem)object);
    }
}

