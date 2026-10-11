/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment.ui;

import com.transsion.postdetail.comment.ui.CommentListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ CommentListFragment a;

    public /* synthetic */ b(CommentListFragment commentListFragment) {
        this.a = commentListFragment;
    }

    public final Object invoke(Object object) {
        CommentListFragment commentListFragment = this.a;
        object = (List)object;
        return CommentListFragment.O0(commentListFragment, (List)object);
    }
}

