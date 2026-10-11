/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetail.adapter.i$a;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

public final class g
implements View.OnClickListener {
    public final /* synthetic */ PostSubjectItem a;
    public final /* synthetic */ BaseViewHolder b;
    public final /* synthetic */ i$a c;

    public /* synthetic */ g(PostSubjectItem postSubjectItem, BaseViewHolder baseViewHolder, i$a i$a) {
        this.a = postSubjectItem;
        this.b = baseViewHolder;
        this.c = i$a;
    }

    public final void onClick(View view) {
        PostSubjectItem postSubjectItem = this.a;
        BaseViewHolder baseViewHolder = this.b;
        i$a i$a = this.c;
        i$a.B1(postSubjectItem, baseViewHolder, i$a, view);
    }
}

