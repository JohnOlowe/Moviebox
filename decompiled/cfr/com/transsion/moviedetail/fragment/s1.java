/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetailapi.bean.PostSubjectBean;

public final class s1
implements Runnable {
    public final /* synthetic */ SubjectListFragment a;
    public final /* synthetic */ PostSubjectBean b;

    public /* synthetic */ s1(SubjectListFragment subjectListFragment, PostSubjectBean postSubjectBean) {
        this.a = subjectListFragment;
        this.b = postSubjectBean;
    }

    public final void run() {
        SubjectListFragment subjectListFragment = this.a;
        PostSubjectBean postSubjectBean = this.b;
        SubjectListFragment.C0(subjectListFragment, postSubjectBean);
    }
}

