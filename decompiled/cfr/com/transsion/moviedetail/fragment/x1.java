/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsnet.flow.event.sync.event.LikeEvent;
import kotlin.jvm.functions.Function1;

public final class x1
implements Function1 {
    public final /* synthetic */ SubjectListFragment a;

    public /* synthetic */ x1(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public final Object invoke(Object object) {
        SubjectListFragment subjectListFragment = this.a;
        object = (LikeEvent)object;
        return SubjectListFragment.B0(subjectListFragment, (LikeEvent)object);
    }
}

