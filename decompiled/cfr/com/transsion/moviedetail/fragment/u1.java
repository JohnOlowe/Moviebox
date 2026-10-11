/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import kotlin.jvm.functions.Function2;

public final class u1
implements Function2 {
    public final /* synthetic */ SubjectListFragment a;

    public /* synthetic */ u1(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public final Object invoke(Object object, Object object2) {
        SubjectListFragment subjectListFragment = this.a;
        int n8 = (Integer)object;
        object2 = (BiddingNativeManager)object2;
        return SubjectListFragment.l0(subjectListFragment, n8, (BiddingNativeManager)object2);
    }
}

