package com.transsion.moviedetail.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b2 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubjectListFragment f56059a;

    public /* synthetic */ b2(SubjectListFragment subjectListFragment) {
        this.f56059a = subjectListFragment;
    }

    public final Object invoke(Object obj) {
        return SubjectListFragment.initLiveData$lambda$22$lambda$16(this.f56059a, (PostSubjectBean) obj);
    }
}
