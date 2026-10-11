package com.transsion.postdetail.comment;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class w implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CommentSubHolder f57687a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g0 f57688b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f57689c;

    public /* synthetic */ w(CommentSubHolder commentSubHolder, g0 g0Var, a aVar) {
        this.f57687a = commentSubHolder;
        this.f57688b = g0Var;
        this.f57689c = aVar;
    }

    public final void onClick(View view) {
        CommentSubHolder.n(this.f57687a, this.f57688b, this.f57689c, view);
    }
}
