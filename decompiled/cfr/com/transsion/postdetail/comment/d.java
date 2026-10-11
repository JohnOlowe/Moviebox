/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ CommentDeleteDialogFragment a;

    public /* synthetic */ d(CommentDeleteDialogFragment commentDeleteDialogFragment) {
        this.a = commentDeleteDialogFragment;
    }

    public final void onClick(View view) {
        CommentDeleteDialogFragment.Y(this.a, view);
    }
}

