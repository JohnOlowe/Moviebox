package com.transsion.postdetail.ui.view;

import com.transsion.moviedetailapi.bean.PostSubjectItem;

/* compiled from: source */
public final /* synthetic */ class m0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PostSubjectItem f58981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PostBaseItemView f58982b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f58983c;

    public /* synthetic */ m0(PostSubjectItem postSubjectItem, PostBaseItemView postBaseItemView, boolean z10) {
        this.f58981a = postSubjectItem;
        this.f58982b = postBaseItemView;
        this.f58983c = z10;
    }

    public final void run() {
        PostBaseItemView.U(this.f58981a, this.f58982b, this.f58983c);
    }
}
