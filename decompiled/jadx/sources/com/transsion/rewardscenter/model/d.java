package com.transsion.rewardscenter.model;

import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import com.transsion.rewardscenterapi.ClaimReceiverResponse;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClaimRewardViewModel f59824a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClaimReceiverRequest f59825b;

    public /* synthetic */ d(ClaimRewardViewModel claimRewardViewModel, ClaimReceiverRequest claimReceiverRequest) {
        this.f59824a = claimRewardViewModel;
        this.f59825b = claimReceiverRequest;
    }

    public final Object invoke(Object obj) {
        return ClaimRewardViewModel$submitAndClaim$1.h(this.f59824a, this.f59825b, (ClaimReceiverResponse) obj);
    }
}
