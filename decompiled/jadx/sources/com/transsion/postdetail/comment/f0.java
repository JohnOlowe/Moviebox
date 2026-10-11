package com.transsion.postdetail.comment;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class f0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f57627a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HotCommentHolder f57628b;

    public /* synthetic */ f0(a aVar, HotCommentHolder hotCommentHolder) {
        this.f57627a = aVar;
        this.f57628b = hotCommentHolder;
    }

    public final void onClick(View view) {
        HotCommentHolder.k(this.f57627a, this.f57628b, view);
    }
}
