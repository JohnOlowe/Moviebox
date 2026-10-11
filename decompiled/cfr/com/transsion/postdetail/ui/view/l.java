/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.view.ImmVideoItemView;

public final class l
implements View.OnClickListener {
    public final /* synthetic */ ImmVideoItemView a;
    public final /* synthetic */ CommentBean b;
    public final /* synthetic */ PostSubjectItem c;

    public /* synthetic */ l(ImmVideoItemView immVideoItemView, CommentBean commentBean, PostSubjectItem postSubjectItem) {
        this.a = immVideoItemView;
        this.b = commentBean;
        this.c = postSubjectItem;
    }

    public final void onClick(View view) {
        ImmVideoItemView immVideoItemView = this.a;
        CommentBean commentBean = this.b;
        PostSubjectItem postSubjectItem = this.c;
        ImmVideoItemView.r(immVideoItemView, commentBean, postSubjectItem, view);
    }
}

