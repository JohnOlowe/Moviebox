/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.CommentHolder;
import com.transsion.postdetail.comment.g0;
import n6.a;

public final class p
implements View.OnClickListener {
    public final /* synthetic */ CommentHolder a;
    public final /* synthetic */ a b;
    public final /* synthetic */ g0 c;

    public /* synthetic */ p(CommentHolder commentHolder, a a9, g0 g02) {
        this.a = commentHolder;
        this.b = a9;
        this.c = g02;
    }

    public final void onClick(View view) {
        CommentHolder commentHolder = this.a;
        a a9 = this.b;
        g0 g02 = this.c;
        CommentHolder.h(commentHolder, a9, g02, view);
    }
}

