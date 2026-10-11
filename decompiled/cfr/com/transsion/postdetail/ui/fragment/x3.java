/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import com.transsion.user.action.sync.event.CommentEvent;
import kotlin.jvm.functions.Function1;

public final class x3
implements Function1 {
    public final /* synthetic */ RoomPostBaseFragment a;

    public /* synthetic */ x3(RoomPostBaseFragment roomPostBaseFragment) {
        this.a = roomPostBaseFragment;
    }

    public final Object invoke(Object object) {
        RoomPostBaseFragment roomPostBaseFragment = this.a;
        object = (CommentEvent)object;
        return RoomPostBaseFragment.k0(roomPostBaseFragment, (CommentEvent)object);
    }
}

