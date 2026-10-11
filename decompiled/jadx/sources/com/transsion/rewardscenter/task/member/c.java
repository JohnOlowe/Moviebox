package com.transsion.rewardscenter.task.member;

import com.transsion.rewardscenterapi.TaskRewards;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseTaskCommonProvider f60052a;

    public /* synthetic */ c(BaseTaskCommonProvider baseTaskCommonProvider) {
        this.f60052a = baseTaskCommonProvider;
    }

    public final Object invoke(Object obj) {
        return BaseTaskCommonProvider$startClaim$1.h(this.f60052a, (TaskRewards) obj);
    }
}
