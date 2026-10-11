package com.transsion.rewardscenter.task.ad;

import com.transsion.rewardscenterapi.TaskRewards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f59933a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseStageTaskAdHelper f59934b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function0 f59935c;

    public /* synthetic */ c(v vVar, BaseStageTaskAdHelper baseStageTaskAdHelper, Function0 function0) {
        this.f59933a = vVar;
        this.f59934b = baseStageTaskAdHelper;
        this.f59935c = function0;
    }

    public final Object invoke(Object obj) {
        return BaseStageTaskAdHelper$startClaim$1$1.h(this.f59933a, this.f59934b, this.f59935c, (TaskRewards) obj);
    }
}
