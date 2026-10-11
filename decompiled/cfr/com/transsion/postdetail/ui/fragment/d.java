/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.CommentFragment;

public final class d
implements Runnable {
    public final /* synthetic */ CommentFragment a;
    public final /* synthetic */ int b;

    public /* synthetic */ d(CommentFragment commentFragment, int n8) {
        this.a = commentFragment;
        this.b = n8;
    }

    public final void run() {
        CommentFragment commentFragment = this.a;
        int n8 = this.b;
        CommentFragment.b0(commentFragment, n8);
    }
}

