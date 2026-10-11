/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import com.transsion.rewardscenter.model.ClaimRewardViewModel;
import com.transsion.rewardscenter.model.ClaimRewardViewModel$claim$1;
import com.transsion.rewardscenterapi.ClaimResultData;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ ClaimRewardViewModel a;

    public /* synthetic */ b(ClaimRewardViewModel claimRewardViewModel) {
        this.a = claimRewardViewModel;
    }

    public final Object invoke(Object object) {
        ClaimRewardViewModel claimRewardViewModel = this.a;
        object = (ClaimResultData)object;
        return ClaimRewardViewModel$claim$1.d(claimRewardViewModel, (ClaimResultData)object);
    }
}

