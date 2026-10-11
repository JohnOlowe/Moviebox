package com.transsion.moviedetail.fragment;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class u1 implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubjectListFragment f56145a;

    public /* synthetic */ u1(SubjectListFragment subjectListFragment) {
        this.f56145a = subjectListFragment;
    }

    public final Object invoke(Object obj, Object obj2) {
        return SubjectListFragment.initAd$lambda$60(this.f56145a, ((Integer) obj).intValue(), (BiddingNativeManager) obj2);
    }
}
