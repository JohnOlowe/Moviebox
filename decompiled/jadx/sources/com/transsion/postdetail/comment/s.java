package com.transsion.postdetail.comment;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class s implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f57665a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CommentHolder f57666b;

    public /* synthetic */ s(a aVar, CommentHolder commentHolder) {
        this.f57665a = aVar;
        this.f57666b = commentHolder;
    }

    public final void onClick(View view) {
        CommentHolder.k(this.f57665a, this.f57666b, view);
    }
}
