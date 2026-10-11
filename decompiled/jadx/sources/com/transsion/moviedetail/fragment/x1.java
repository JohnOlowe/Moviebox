package com.transsion.moviedetail.fragment;

import com.transsnet.flow.event.sync.event.LikeEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class x1 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubjectListFragment f56160a;

    public /* synthetic */ x1(SubjectListFragment subjectListFragment) {
        this.f56160a = subjectListFragment;
    }

    public final Object invoke(Object obj) {
        return SubjectListFragment.observeLike$lambda$55(this.f56160a, (LikeEvent) obj);
    }
}
