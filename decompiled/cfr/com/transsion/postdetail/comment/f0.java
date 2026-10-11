/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.HotCommentHolder;
import n6.a;

public final class f0
implements View.OnClickListener {
    public final /* synthetic */ a a;
    public final /* synthetic */ HotCommentHolder b;

    public /* synthetic */ f0(a a9, HotCommentHolder hotCommentHolder) {
        this.a = a9;
        this.b = hotCommentHolder;
    }

    public final void onClick(View view) {
        a a9 = this.a;
        HotCommentHolder hotCommentHolder = this.b;
        HotCommentHolder.h(a9, hotCommentHolder, view);
    }
}

