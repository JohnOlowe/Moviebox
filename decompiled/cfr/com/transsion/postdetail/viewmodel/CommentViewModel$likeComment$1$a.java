/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.bean.CommentLikeBean;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class CommentViewModel$likeComment$1$a
implements c {
    final /* synthetic */ CommentViewModel a;

    CommentViewModel$likeComment$1$a(CommentViewModel commentViewModel) {
        this.a = commentViewModel;
    }

    public final Object a(CommentLikeBean commentLikeBean, Continuation continuation) {
        this.a.m().q(commentLikeBean);
        return Unit.a;
    }
}

