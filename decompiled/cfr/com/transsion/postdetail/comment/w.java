/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.CommentSubHolder;
import com.transsion.postdetail.comment.g0;
import n6.a;

public final class w
implements View.OnClickListener {
    public final /* synthetic */ CommentSubHolder a;
    public final /* synthetic */ g0 b;
    public final /* synthetic */ a c;

    public /* synthetic */ w(CommentSubHolder commentSubHolder, g0 g02, a a9) {
        this.a = commentSubHolder;
        this.b = g02;
        this.c = a9;
    }

    public final void onClick(View view) {
        CommentSubHolder commentSubHolder = this.a;
        g0 g02 = this.b;
        a a9 = this.c;
        CommentSubHolder.g(commentSubHolder, g02, a9, view);
    }
}

