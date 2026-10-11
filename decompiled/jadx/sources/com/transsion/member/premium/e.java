package com.transsion.member.premium;

import com.transsion.memberapi.MemberPriceData;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PremiumContentController f55549a;

    public /* synthetic */ e(PremiumContentController premiumContentController) {
        this.f55549a = premiumContentController;
    }

    public final Object invoke(Object obj) {
        return PremiumContentController.F(this.f55549a, (MemberPriceData) obj);
    }
}
