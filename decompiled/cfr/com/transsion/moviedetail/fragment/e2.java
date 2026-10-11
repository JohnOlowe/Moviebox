/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.SubjectListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class e2
implements Function1 {
    public final /* synthetic */ SubjectListFragment a;

    public /* synthetic */ e2(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public final Object invoke(Object object) {
        SubjectListFragment subjectListFragment = this.a;
        object = (List)object;
        return SubjectListFragment.o0(subjectListFragment, (List)object);
    }
}

