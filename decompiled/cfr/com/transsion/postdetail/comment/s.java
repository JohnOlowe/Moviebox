/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.CommentHolder;
import n6.a;

public final class s
implements View.OnClickListener {
    public final /* synthetic */ a a;
    public final /* synthetic */ CommentHolder b;

    public /* synthetic */ s(a a9, CommentHolder commentHolder) {
        this.a = a9;
        this.b = commentHolder;
    }

    public final void onClick(View view) {
        a a9 = this.a;
        CommentHolder commentHolder = this.b;
        CommentHolder.f(a9, commentHolder, view);
    }
}

