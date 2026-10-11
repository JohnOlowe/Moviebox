package com.transsion.rewardscenter.model;

import com.transsion.rewardscenterapi.ClaimResultData;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RewardsCenterModel f59828a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f59829b;

    public /* synthetic */ g(RewardsCenterModel rewardsCenterModel, String str) {
        this.f59828a = rewardsCenterModel;
        this.f59829b = str;
    }

    public final Object invoke(Object obj) {
        return RewardsCenterModel$claim$1.h(this.f59828a, this.f59829b, (ClaimResultData) obj);
    }
}
