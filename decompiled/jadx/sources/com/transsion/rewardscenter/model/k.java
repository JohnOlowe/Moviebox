package com.transsion.rewardscenter.model;

import com.transsion.rewardscenterapi.ClaimReceiverResponse;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class k implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RewardsCenterModel f59834a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f59835b;

    public /* synthetic */ k(RewardsCenterModel rewardsCenterModel, String str) {
        this.f59834a = rewardsCenterModel;
        this.f59835b = str;
    }

    public final Object invoke(Object obj) {
        return RewardsCenterModel$submitAndClaim$1.h(this.f59834a, this.f59835b, (ClaimReceiverResponse) obj);
    }
}
