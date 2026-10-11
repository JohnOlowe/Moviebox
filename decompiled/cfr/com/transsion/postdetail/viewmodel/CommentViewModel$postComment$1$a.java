/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class CommentViewModel$postComment$1$a
implements c {
    final /* synthetic */ CommentViewModel a;

    CommentViewModel$postComment$1$a(CommentViewModel commentViewModel) {
        this.a = commentViewModel;
    }

    public final Object a(CommentBean commentBean, Continuation continuation) {
        this.a.n().q(commentBean);
        return Unit.a;
    }
}

