/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.HotCommentHolder;
import com.transsion.postdetail.comment.g0;
import n6.a;

public final class c0
implements View.OnClickListener {
    public final /* synthetic */ HotCommentHolder a;
    public final /* synthetic */ a b;
    public final /* synthetic */ g0 c;

    public /* synthetic */ c0(HotCommentHolder hotCommentHolder, a a9, g0 g02) {
        this.a = hotCommentHolder;
        this.b = a9;
        this.c = g02;
    }

    public final void onClick(View view) {
        HotCommentHolder hotCommentHolder = this.a;
        a a9 = this.b;
        g0 g02 = this.c;
        HotCommentHolder.j(hotCommentHolder, a9, g02, view);
    }
}

