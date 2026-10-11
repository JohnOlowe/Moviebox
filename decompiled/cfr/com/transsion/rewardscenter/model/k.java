/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.model.RewardsCenterModel$submitAndClaim$1;
import com.transsion.rewardscenterapi.ClaimReceiverResponse;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ RewardsCenterModel a;
    public final /* synthetic */ String b;

    public /* synthetic */ k(RewardsCenterModel rewardsCenterModel, String string2) {
        this.a = rewardsCenterModel;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        RewardsCenterModel rewardsCenterModel = this.a;
        String string2 = this.b;
        object = (ClaimReceiverResponse)object;
        return RewardsCenterModel$submitAndClaim$1.d(rewardsCenterModel, string2, (ClaimReceiverResponse)object);
    }
}

