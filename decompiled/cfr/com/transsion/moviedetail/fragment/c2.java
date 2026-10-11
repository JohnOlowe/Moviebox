/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetailapi.bean.LikeBean;
import kotlin.jvm.functions.Function1;

public final class c2
implements Function1 {
    public final /* synthetic */ SubjectListFragment a;

    public /* synthetic */ c2(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public final Object invoke(Object object) {
        SubjectListFragment subjectListFragment = this.a;
        object = (LikeBean)object;
        return SubjectListFragment.v0(subjectListFragment, (LikeBean)object);
    }
}

