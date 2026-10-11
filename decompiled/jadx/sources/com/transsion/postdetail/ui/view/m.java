package com.transsion.postdetail.ui.view;

import com.transsion.moviedetailapi.bean.CommentBean;
import in.b;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class m implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CommentBean f58979a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImmVideoItemView f58980b;

    public /* synthetic */ m(CommentBean commentBean, ImmVideoItemView immVideoItemView) {
        this.f58979a = commentBean;
        this.f58980b = immVideoItemView;
    }

    public final Object invoke(Object obj) {
        return ImmVideoItemView.h0(this.f58979a, this.f58980b, (b) obj);
    }
}
