package com.transsion.moviedetail.fragment;

import com.transsion.user.action.sync.event.CommentEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class g2 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubjectListFragment f56083a;

    public /* synthetic */ g2(SubjectListFragment subjectListFragment) {
        this.f56083a = subjectListFragment;
    }

    public final Object invoke(Object obj) {
        return SubjectListFragment.observeComment$lambda$58(this.f56083a, (CommentEvent) obj);
    }
}
