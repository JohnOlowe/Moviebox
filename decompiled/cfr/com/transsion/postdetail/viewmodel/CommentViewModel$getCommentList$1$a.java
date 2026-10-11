/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.bean.CommentListBean;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class CommentViewModel$getCommentList$1$a
implements c {
    final /* synthetic */ CommentViewModel a;

    CommentViewModel$getCommentList$1$a(CommentViewModel commentViewModel) {
        this.a = commentViewModel;
    }

    public final Object a(CommentListBean commentListBean, Continuation continuation) {
        this.a.k().q(commentListBean);
        return Unit.a;
    }
}

