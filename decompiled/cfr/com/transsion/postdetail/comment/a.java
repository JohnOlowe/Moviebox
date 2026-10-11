/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ CommentDeleteDialogFragment a;

    public /* synthetic */ a(CommentDeleteDialogFragment commentDeleteDialogFragment) {
        this.a = commentDeleteDialogFragment;
    }

    public final Object invoke(Object object) {
        CommentDeleteDialogFragment commentDeleteDialogFragment = this.a;
        object = (BaseDto)object;
        return CommentDeleteDialogFragment.c0(commentDeleteDialogFragment, (BaseDto)object);
    }
}

