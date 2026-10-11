package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.bean.CommentBody;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class e implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CommentBody f58564a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CommentFragment f58565b;

    public /* synthetic */ e(CommentBody commentBody, CommentFragment commentFragment) {
        this.f58564a = commentBody;
        this.f58565b = commentFragment;
    }

    public final Object invoke(Object obj, Object obj2) {
        return CommentFragment.V0(this.f58564a, this.f58565b, (String) obj, (String) obj2);
    }
}
