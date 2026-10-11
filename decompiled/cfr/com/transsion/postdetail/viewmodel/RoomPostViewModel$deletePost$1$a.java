/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class RoomPostViewModel$deletePost$1$a
implements c {
    final /* synthetic */ RoomPostViewModel a;

    RoomPostViewModel$deletePost$1$a(RoomPostViewModel roomPostViewModel) {
        this.a = roomPostViewModel;
    }

    public final Object a(BaseDto baseDto, Continuation continuation) {
        RoomPostViewModel.i(this.a).n(baseDto);
        return Unit.a;
    }
}

