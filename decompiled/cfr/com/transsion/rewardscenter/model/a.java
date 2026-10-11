/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import com.transsion.rewardscenter.model.ClaimRewardViewModel;
import com.transsion.rewardscenter.model.ClaimRewardViewModel$claim$1;
import kotlin.jvm.functions.Function2;

public final class a
implements Function2 {
    public final /* synthetic */ ClaimRewardViewModel a;

    public /* synthetic */ a(ClaimRewardViewModel claimRewardViewModel) {
        this.a = claimRewardViewModel;
    }

    public final Object invoke(Object object, Object object2) {
        ClaimRewardViewModel claimRewardViewModel = this.a;
        object = (String)object;
        object2 = (String)object2;
        return ClaimRewardViewModel$claim$1.a(claimRewardViewModel, (String)object, (String)object2);
    }
}

