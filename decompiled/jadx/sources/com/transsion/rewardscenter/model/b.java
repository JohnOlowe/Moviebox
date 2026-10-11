package com.transsion.rewardscenter.model;

import com.transsion.rewardscenterapi.ClaimResultData;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClaimRewardViewModel f59822a;

    public /* synthetic */ b(ClaimRewardViewModel claimRewardViewModel) {
        this.f59822a = claimRewardViewModel;
    }

    public final Object invoke(Object obj) {
        return ClaimRewardViewModel$claim$1.h(this.f59822a, (ClaimResultData) obj);
    }
}
