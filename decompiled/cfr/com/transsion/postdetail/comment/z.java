/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.CommentSubHolder;
import n6.a;

public final class z
implements View.OnClickListener {
    public final /* synthetic */ a a;
    public final /* synthetic */ CommentSubHolder b;

    public /* synthetic */ z(a a9, CommentSubHolder commentSubHolder) {
        this.a = a9;
        this.b = commentSubHolder;
    }

    public final void onClick(View view) {
        a a9 = this.a;
        CommentSubHolder commentSubHolder = this.b;
        CommentSubHolder.j(a9, commentSubHolder, view);
    }
}

