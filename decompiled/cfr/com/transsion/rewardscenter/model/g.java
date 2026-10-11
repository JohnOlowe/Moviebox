/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.model.RewardsCenterModel$claim$1;
import com.transsion.rewardscenterapi.ClaimResultData;
import kotlin.jvm.functions.Function1;

public final class g
implements Function1 {
    public final /* synthetic */ RewardsCenterModel a;
    public final /* synthetic */ String b;

    public /* synthetic */ g(RewardsCenterModel rewardsCenterModel, String string2) {
        this.a = rewardsCenterModel;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        RewardsCenterModel rewardsCenterModel = this.a;
        String string2 = this.b;
        object = (ClaimResultData)object;
        return RewardsCenterModel$claim$1.d(rewardsCenterModel, string2, (ClaimResultData)object);
    }
}

