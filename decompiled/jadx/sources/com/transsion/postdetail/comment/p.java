package com.transsion.postdetail.comment;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CommentHolder f57658a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f57659b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g0 f57660c;

    public /* synthetic */ p(CommentHolder commentHolder, a aVar, g0 g0Var) {
        this.f57658a = commentHolder;
        this.f57659b = aVar;
        this.f57660c = g0Var;
    }

    public final void onClick(View view) {
        CommentHolder.m(this.f57658a, this.f57659b, this.f57660c, view);
    }
}
