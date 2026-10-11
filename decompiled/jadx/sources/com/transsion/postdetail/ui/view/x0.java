package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

/* compiled from: source */
public final /* synthetic */ class x0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PostBaseItemView f59018a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CommentBean f59019b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PostSubjectItem f59020c;

    public /* synthetic */ x0(PostBaseItemView postBaseItemView, CommentBean commentBean, PostSubjectItem postSubjectItem) {
        this.f59018a = postBaseItemView;
        this.f59019b = commentBean;
        this.f59020c = postSubjectItem;
    }

    public final void onClick(View view) {
        PostBaseItemView.R(this.f59018a, this.f59019b, this.f59020c, view);
    }
}
