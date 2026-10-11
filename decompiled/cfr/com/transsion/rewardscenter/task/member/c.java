/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider;
import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider$startClaim$1;
import com.transsion.rewardscenterapi.TaskRewards;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ BaseTaskCommonProvider a;

    public /* synthetic */ c(BaseTaskCommonProvider baseTaskCommonProvider) {
        this.a = baseTaskCommonProvider;
    }

    public final Object invoke(Object object) {
        BaseTaskCommonProvider baseTaskCommonProvider = this.a;
        object = (TaskRewards)object;
        return BaseTaskCommonProvider$startClaim$1.a(baseTaskCommonProvider, (TaskRewards)object);
    }
}

