/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.model.RewardsCenterModel$claim$1;
import kotlin.jvm.functions.Function2;

public final class f
implements Function2 {
    public final /* synthetic */ RewardsCenterModel a;
    public final /* synthetic */ String b;

    public /* synthetic */ f(RewardsCenterModel rewardsCenterModel, String string2) {
        this.a = rewardsCenterModel;
        this.b = string2;
    }

    public final Object invoke(Object object, Object object2) {
        RewardsCenterModel rewardsCenterModel = this.a;
        String string2 = this.b;
        object = (String)object;
        object2 = (String)object2;
        return RewardsCenterModel$claim$1.a(rewardsCenterModel, string2, (String)object, (String)object2);
    }
}

