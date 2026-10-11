/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import kotlin.jvm.functions.Function1;

public final class v3
implements Function1 {
    public final /* synthetic */ RoomPostBaseFragment a;

    public /* synthetic */ v3(RoomPostBaseFragment roomPostBaseFragment) {
        this.a = roomPostBaseFragment;
    }

    public final Object invoke(Object object) {
        RoomPostBaseFragment roomPostBaseFragment = this.a;
        object = (BaseDto)object;
        return RoomPostBaseFragment.l0(roomPostBaseFragment, (BaseDto)object);
    }
}

