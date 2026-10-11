/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$startClaim$1$1;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenterapi.TaskRewards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ v a;
    public final /* synthetic */ BaseStageTaskAdHelper b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ c(v v8, BaseStageTaskAdHelper baseStageTaskAdHelper, Function0 function0) {
        this.a = v8;
        this.b = baseStageTaskAdHelper;
        this.c = function0;
    }

    public final Object invoke(Object object) {
        v v8 = this.a;
        BaseStageTaskAdHelper baseStageTaskAdHelper = this.b;
        Function0 function0 = this.c;
        object = (TaskRewards)object;
        return BaseStageTaskAdHelper$startClaim$1$1.a(v8, baseStageTaskAdHelper, function0, (TaskRewards)object);
    }
}

