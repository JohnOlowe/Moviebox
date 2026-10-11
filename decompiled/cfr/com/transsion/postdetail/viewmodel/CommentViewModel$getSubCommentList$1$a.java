/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.postdetail.bean.CommentListBean;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;
import qo.a;
import qo.b;

final class CommentViewModel$getSubCommentList$1$a
implements c {
    final /* synthetic */ CommentViewModel a;
    final /* synthetic */ a b;

    CommentViewModel$getSubCommentList$1$a(CommentViewModel commentViewModel, a a9) {
        this.a = commentViewModel;
        this.b = a9;
    }

    public final Object a(CommentListBean commentListBean, Continuation object) {
        object = this.a.l();
        a a9 = this.b;
        b b9 = new b(a9, commentListBean);
        ((b0)object).q(b9);
        return Unit.a;
    }
}

