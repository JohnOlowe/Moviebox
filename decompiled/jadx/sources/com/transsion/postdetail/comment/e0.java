package com.transsion.postdetail.comment;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class e0 implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f57624a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f57625b;

    public /* synthetic */ e0(g0 g0Var, a aVar) {
        this.f57624a = g0Var;
        this.f57625b = aVar;
    }

    public final boolean onLongClick(View view) {
        return HotCommentHolder.o(this.f57624a, this.f57625b, view);
    }
}
