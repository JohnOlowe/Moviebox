package com.transsion.postdetail.comment;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class z implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f57694a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CommentSubHolder f57695b;

    public /* synthetic */ z(a aVar, CommentSubHolder commentSubHolder) {
        this.f57694a = aVar;
        this.f57695b = commentSubHolder;
    }

    public final void onClick(View view) {
        CommentSubHolder.l(this.f57694a, this.f57695b, view);
    }
}
