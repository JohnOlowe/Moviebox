/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.publish.bean.PublishResult;
import com.transsion.room.fragment.RoomDetailFragmentNew;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ RoomDetailFragmentNew a;

    public /* synthetic */ w(RoomDetailFragmentNew roomDetailFragmentNew) {
        this.a = roomDetailFragmentNew;
    }

    public final Object invoke(Object object) {
        RoomDetailFragmentNew roomDetailFragmentNew = this.a;
        object = (PublishResult)object;
        return RoomDetailFragmentNew.L0(roomDetailFragmentNew, (PublishResult)object);
    }
}

