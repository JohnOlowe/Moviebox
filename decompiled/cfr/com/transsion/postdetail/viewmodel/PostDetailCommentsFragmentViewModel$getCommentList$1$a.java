/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.bean.CommentListBean;
import com.transsion.postdetail.viewmodel.PostDetailCommentsFragmentViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class PostDetailCommentsFragmentViewModel$getCommentList$1$a
implements c {
    final /* synthetic */ PostDetailCommentsFragmentViewModel a;

    PostDetailCommentsFragmentViewModel$getCommentList$1$a(PostDetailCommentsFragmentViewModel postDetailCommentsFragmentViewModel) {
        this.a = postDetailCommentsFragmentViewModel;
    }

    public final Object a(CommentListBean commentListBean, Continuation continuation) {
        this.a.g().q(commentListBean);
        return Unit.a;
    }
}

