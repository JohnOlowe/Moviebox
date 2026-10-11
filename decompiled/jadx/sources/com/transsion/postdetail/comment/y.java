package com.transsion.postdetail.comment;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class y implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f57692a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f57693b;

    public /* synthetic */ y(g0 g0Var, a aVar) {
        this.f57692a = g0Var;
        this.f57693b = aVar;
    }

    public final boolean onLongClick(View view) {
        return CommentSubHolder.p(this.f57692a, this.f57693b, view);
    }
}
