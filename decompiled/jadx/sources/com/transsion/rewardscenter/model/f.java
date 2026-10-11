package com.transsion.rewardscenter.model;

import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class f implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RewardsCenterModel f59826a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f59827b;

    public /* synthetic */ f(RewardsCenterModel rewardsCenterModel, String str) {
        this.f59826a = rewardsCenterModel;
        this.f59827b = str;
    }

    public final Object invoke(Object obj, Object obj2) {
        return RewardsCenterModel$claim$1.g(this.f59826a, this.f59827b, (String) obj, (String) obj2);
    }
}
