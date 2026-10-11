package com.transsion.rewardscenter.model;

import com.transsion.rewardscenterapi.ClaimResultData;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class i implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RewardsCenterModel f59831a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f59832b;

    public /* synthetic */ i(RewardsCenterModel rewardsCenterModel, String str) {
        this.f59831a = rewardsCenterModel;
        this.f59832b = str;
    }

    public final Object invoke(Object obj) {
        return RewardsCenterModel$claimVip$1.h(this.f59831a, this.f59832b, (ClaimResultData) obj);
    }
}
