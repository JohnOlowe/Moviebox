/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class PostDetailViewModel$deletePost$1$a
implements c {
    final /* synthetic */ PostDetailViewModel a;

    PostDetailViewModel$deletePost$1$a(PostDetailViewModel postDetailViewModel) {
        this.a = postDetailViewModel;
    }

    public final Object a(String string2, Continuation continuation) {
        this.a.t().q(string2);
        return Unit.a;
    }
}

