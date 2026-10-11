package com.transsion.moviedetail.fragment;

import com.transsion.moviedetailapi.bean.LikeBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c2 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubjectListFragment f56064a;

    public /* synthetic */ c2(SubjectListFragment subjectListFragment) {
        this.f56064a = subjectListFragment;
    }

    public final Object invoke(Object obj) {
        return SubjectListFragment.initLiveData$lambda$22$lambda$17(this.f56064a, (LikeBean) obj);
    }
}
