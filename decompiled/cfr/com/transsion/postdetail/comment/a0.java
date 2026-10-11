/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.CommentSubMoreHolder;
import com.transsion.postdetail.comment.g0;
import n6.a;

public final class a0
implements View.OnClickListener {
    public final /* synthetic */ CommentSubMoreHolder a;
    public final /* synthetic */ a b;
    public final /* synthetic */ g0 c;

    public /* synthetic */ a0(CommentSubMoreHolder commentSubMoreHolder, a a9, g0 g02) {
        this.a = commentSubMoreHolder;
        this.b = a9;
        this.c = g02;
    }

    public final void onClick(View view) {
        CommentSubMoreHolder commentSubMoreHolder = this.a;
        a a9 = this.b;
        g0 g02 = this.c;
        CommentSubMoreHolder.f(commentSubMoreHolder, a9, g02, view);
    }
}

