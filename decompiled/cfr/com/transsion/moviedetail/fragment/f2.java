/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import kotlin.jvm.functions.Function1;

public final class f2
implements Function1 {
    public final /* synthetic */ SubjectListFragment a;

    public /* synthetic */ f2(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public final Object invoke(Object object) {
        SubjectListFragment subjectListFragment = this.a;
        object = (BaseDto)object;
        return SubjectListFragment.x0(subjectListFragment, (BaseDto)object);
    }
}

