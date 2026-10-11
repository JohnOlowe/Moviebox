/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ CommentDeleteDialogFragment a;

    public /* synthetic */ f(CommentDeleteDialogFragment commentDeleteDialogFragment) {
        this.a = commentDeleteDialogFragment;
    }

    public final void onClick(View view) {
        CommentDeleteDialogFragment.Z(this.a, view);
    }
}

