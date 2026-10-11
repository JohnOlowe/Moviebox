/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$startClaim$1$1;
import kotlin.jvm.functions.Function2;

public final class b
implements Function2 {
    public final /* synthetic */ BaseStageTaskAdHelper a;

    public /* synthetic */ b(BaseStageTaskAdHelper baseStageTaskAdHelper) {
        this.a = baseStageTaskAdHelper;
    }

    public final Object invoke(Object object, Object object2) {
        BaseStageTaskAdHelper baseStageTaskAdHelper = this.a;
        object = (String)object;
        object2 = (String)object2;
        return BaseStageTaskAdHelper$startClaim$1$1.d(baseStageTaskAdHelper, (String)object, (String)object2);
    }
}

