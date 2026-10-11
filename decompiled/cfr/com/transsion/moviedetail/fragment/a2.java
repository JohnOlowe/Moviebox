/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetailapi.bean.RoomBean;
import kotlin.jvm.functions.Function1;

public final class a2
implements Function1 {
    public final /* synthetic */ SubjectListFragment a;

    public /* synthetic */ a2(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public final Object invoke(Object object) {
        SubjectListFragment subjectListFragment = this.a;
        object = (RoomBean)object;
        return SubjectListFragment.z0(subjectListFragment, (RoomBean)object);
    }
}

