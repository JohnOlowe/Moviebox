/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.comment.CommentDeleteDialogFragment$b;
import com.transsion.postdetail.ui.fragment.CommentFragment;

public final class CommentFragment$f
implements CommentDeleteDialogFragment$b {
    final /* synthetic */ CommentFragment a;

    CommentFragment$f(CommentFragment commentFragment) {
        this.a = commentFragment;
    }

    public void a(String string2) {
        this.a.E0(string2);
        CommentFragment.A0(this.a, "delete_comment", string2);
    }
}

