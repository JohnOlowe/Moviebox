/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.model.RewardsCenterModel$submitAndClaim$1;
import kotlin.jvm.functions.Function2;

public final class j
implements Function2 {
    public final /* synthetic */ RewardsCenterModel a;

    public /* synthetic */ j(RewardsCenterModel rewardsCenterModel) {
        this.a = rewardsCenterModel;
    }

    public final Object invoke(Object object, Object object2) {
        RewardsCenterModel rewardsCenterModel = this.a;
        object = (String)object;
        object2 = (String)object2;
        return RewardsCenterModel$submitAndClaim$1.a(rewardsCenterModel, (String)object, (String)object2);
    }
}

