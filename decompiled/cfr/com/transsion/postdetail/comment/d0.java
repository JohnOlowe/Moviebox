/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.view.View;
import com.transsion.postdetail.comment.HotCommentHolder;
import com.transsion.postdetail.comment.g0;
import n6.a;

public final class d0
implements View.OnClickListener {
    public final /* synthetic */ g0 a;
    public final /* synthetic */ a b;

    public /* synthetic */ d0(g0 g02, a a9) {
        this.a = g02;
        this.b = a9;
    }

    public final void onClick(View view) {
        g0 g02 = this.a;
        a a9 = this.b;
        HotCommentHolder.f(g02, a9, view);
    }
}

