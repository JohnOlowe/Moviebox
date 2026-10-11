package com.transsion.postdetail.comment;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class c0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HotCommentHolder f57617a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f57618b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g0 f57619c;

    public /* synthetic */ c0(HotCommentHolder hotCommentHolder, a aVar, g0 g0Var) {
        this.f57617a = hotCommentHolder;
        this.f57618b = aVar;
        this.f57619c = g0Var;
    }

    public final void onClick(View view) {
        HotCommentHolder.m(this.f57617a, this.f57618b, this.f57619c, view);
    }
}
