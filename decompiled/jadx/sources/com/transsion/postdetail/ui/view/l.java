package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

/* compiled from: source */
public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImmVideoItemView f58975a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CommentBean f58976b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PostSubjectItem f58977c;

    public /* synthetic */ l(ImmVideoItemView immVideoItemView, CommentBean commentBean, PostSubjectItem postSubjectItem) {
        this.f58975a = immVideoItemView;
        this.f58976b = commentBean;
        this.f58977c = postSubjectItem;
    }

    public final void onClick(View view) {
        ImmVideoItemView.g0(this.f58975a, this.f58976b, this.f58977c, view);
    }
}
