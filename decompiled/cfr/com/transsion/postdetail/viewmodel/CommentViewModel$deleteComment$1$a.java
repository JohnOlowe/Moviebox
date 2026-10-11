/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class CommentViewModel$deleteComment$1$a
implements c {
    final /* synthetic */ CommentViewModel a;

    CommentViewModel$deleteComment$1$a(CommentViewModel commentViewModel) {
        this.a = commentViewModel;
    }

    public final Object a(BaseDto baseDto, Continuation continuation) {
        this.a.j().q(baseDto);
        return Unit.a;
    }
}

