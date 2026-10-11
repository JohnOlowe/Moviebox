/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1;
import com.transsion.rewardscenterapi.AdTaskInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ Function0 a;

    public /* synthetic */ a(Function0 function0) {
        this.a = function0;
    }

    public final Object invoke(Object object) {
        Function0 function0 = this.a;
        object = (AdTaskInfo)object;
        return BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1.a(function0, (AdTaskInfo)object);
    }
}

