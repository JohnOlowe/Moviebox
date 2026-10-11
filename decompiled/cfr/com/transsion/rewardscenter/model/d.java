/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import com.transsion.rewardscenter.model.ClaimRewardViewModel;
import com.transsion.rewardscenter.model.ClaimRewardViewModel$submitAndClaim$1;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import com.transsion.rewardscenterapi.ClaimReceiverResponse;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ ClaimRewardViewModel a;
    public final /* synthetic */ ClaimReceiverRequest b;

    public /* synthetic */ d(ClaimRewardViewModel claimRewardViewModel, ClaimReceiverRequest claimReceiverRequest) {
        this.a = claimRewardViewModel;
        this.b = claimReceiverRequest;
    }

    public final Object invoke(Object object) {
        ClaimRewardViewModel claimRewardViewModel = this.a;
        ClaimReceiverRequest claimReceiverRequest = this.b;
        object = (ClaimReceiverResponse)object;
        return ClaimRewardViewModel$submitAndClaim$1.d(claimRewardViewModel, claimReceiverRequest, (ClaimReceiverResponse)object);
    }
}

