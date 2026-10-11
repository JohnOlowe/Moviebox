/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider;
import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider$startClaim$1;
import kotlin.jvm.functions.Function2;

public final class b
implements Function2 {
    public final /* synthetic */ BaseTaskCommonProvider a;

    public /* synthetic */ b(BaseTaskCommonProvider baseTaskCommonProvider) {
        this.a = baseTaskCommonProvider;
    }

    public final Object invoke(Object object, Object object2) {
        BaseTaskCommonProvider baseTaskCommonProvider = this.a;
        object = (String)object;
        object2 = (String)object2;
        return BaseTaskCommonProvider$startClaim$1.d(baseTaskCommonProvider, (String)object, (String)object2);
    }
}

