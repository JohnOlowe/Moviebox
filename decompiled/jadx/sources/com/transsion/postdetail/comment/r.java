package com.transsion.postdetail.comment;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class r implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f57663a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f57664b;

    public /* synthetic */ r(g0 g0Var, a aVar) {
        this.f57663a = g0Var;
        this.f57664b = aVar;
    }

    public final boolean onLongClick(View view) {
        return CommentHolder.o(this.f57663a, this.f57664b, view);
    }
}
