/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import kotlin.jvm.functions.Function1;

public final class b2
implements Function1 {
    public final /* synthetic */ SubjectListFragment a;

    public /* synthetic */ b2(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public final Object invoke(Object object) {
        SubjectListFragment subjectListFragment = this.a;
        object = (PostSubjectBean)object;
        return SubjectListFragment.j0(subjectListFragment, (PostSubjectBean)object);
    }
}

