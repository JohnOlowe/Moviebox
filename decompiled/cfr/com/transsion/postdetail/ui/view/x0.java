/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.view.PostBaseItemView;

public final class x0
implements View.OnClickListener {
    public final /* synthetic */ PostBaseItemView a;
    public final /* synthetic */ CommentBean b;
    public final /* synthetic */ PostSubjectItem c;

    public /* synthetic */ x0(PostBaseItemView postBaseItemView, CommentBean commentBean, PostSubjectItem postSubjectItem) {
        this.a = postBaseItemView;
        this.b = commentBean;
        this.c = postSubjectItem;
    }

    public final void onClick(View view) {
        PostBaseItemView postBaseItemView = this.a;
        CommentBean commentBean = this.b;
        PostSubjectItem postSubjectItem = this.c;
        PostBaseItemView.r(postBaseItemView, commentBean, postSubjectItem, view);
    }
}

