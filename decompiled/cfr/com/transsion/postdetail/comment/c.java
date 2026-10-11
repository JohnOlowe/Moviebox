/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ CommentDeleteDialogFragment a;
    public final /* synthetic */ View b;

    public /* synthetic */ c(CommentDeleteDialogFragment commentDeleteDialogFragment, View view) {
        this.a = commentDeleteDialogFragment;
        this.b = view;
    }

    public final void onClick(View view) {
        CommentDeleteDialogFragment commentDeleteDialogFragment = this.a;
        View view2 = this.b;
        CommentDeleteDialogFragment.X(commentDeleteDialogFragment, view2, view);
    }
}

