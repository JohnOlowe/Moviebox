package com.transsion.postdetail.ui.view;

import com.transsion.moviedetailapi.bean.CommentBean;
import in.b;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class y0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CommentBean f59023a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PostBaseItemView f59024b;

    public /* synthetic */ y0(CommentBean commentBean, PostBaseItemView postBaseItemView) {
        this.f59023a = commentBean;
        this.f59024b = postBaseItemView;
    }

    public final Object invoke(Object obj) {
        return PostBaseItemView.S(this.f59023a, this.f59024b, (b) obj);
    }
}
