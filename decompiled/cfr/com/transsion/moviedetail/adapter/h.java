/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetail.adapter.i$a;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ i$a a;
    public final /* synthetic */ PostSubjectItem b;
    public final /* synthetic */ BaseViewHolder c;

    public /* synthetic */ h(i$a i$a, PostSubjectItem postSubjectItem, BaseViewHolder baseViewHolder) {
        this.a = i$a;
        this.b = postSubjectItem;
        this.c = baseViewHolder;
    }

    public final void onClick(View view) {
        i$a i$a = this.a;
        PostSubjectItem postSubjectItem = this.b;
        BaseViewHolder baseViewHolder = this.c;
        i$a.C1(i$a, postSubjectItem, baseViewHolder, view);
    }
}

