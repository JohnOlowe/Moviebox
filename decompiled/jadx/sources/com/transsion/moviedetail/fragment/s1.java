package com.transsion.moviedetail.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;

/* compiled from: source */
public final /* synthetic */ class s1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubjectListFragment f56133a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PostSubjectBean f56134b;

    public /* synthetic */ s1(SubjectListFragment subjectListFragment, PostSubjectBean postSubjectBean) {
        this.f56133a = subjectListFragment;
        this.f56134b = postSubjectBean;
    }

    public final void run() {
        SubjectListFragment.initLiveData$lambda$22$lambda$16$lambda$15(this.f56133a, this.f56134b);
    }
}
