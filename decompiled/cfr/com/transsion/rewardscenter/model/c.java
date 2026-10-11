/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import com.transsion.rewardscenter.model.ClaimRewardViewModel;
import com.transsion.rewardscenter.model.ClaimRewardViewModel$submitAndClaim$1;
import kotlin.jvm.functions.Function2;

public final class c
implements Function2 {
    public final /* synthetic */ ClaimRewardViewModel a;

    public /* synthetic */ c(ClaimRewardViewModel claimRewardViewModel) {
        this.a = claimRewardViewModel;
    }

    public final Object invoke(Object object, Object object2) {
        ClaimRewardViewModel claimRewardViewModel = this.a;
        object = (String)object;
        object2 = (String)object2;
        return ClaimRewardViewModel$submitAndClaim$1.a(claimRewardViewModel, (String)object, (String)object2);
    }
}

