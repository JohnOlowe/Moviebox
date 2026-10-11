/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.comment.g;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import com.transsion.postdetail.util.m$a;

public final class CommentFragment$e
implements m$a {
    final /* synthetic */ CommentFragment a;

    CommentFragment$e(CommentFragment commentFragment) {
        this.a = commentFragment;
    }

    public void a(int n8) {
        g g9 = CommentFragment.q0(this.a);
        if (g9 != null) {
            boolean bl;
            CommentFragment commentFragment = this.a;
            boolean bl2 = g9.isShowing();
            if (bl2 && (bl = CommentFragment.y0(commentFragment))) {
                g9.dismiss();
            }
        }
    }

    public void b(int n8) {
    }
}

