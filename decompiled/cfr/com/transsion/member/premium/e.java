/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import com.transsion.member.premium.PremiumContentController;
import com.transsion.memberapi.MemberPriceData;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ PremiumContentController a;

    public /* synthetic */ e(PremiumContentController premiumContentController) {
        this.a = premiumContentController;
    }

    public final Object invoke(Object object) {
        PremiumContentController premiumContentController = this.a;
        object = (MemberPriceData)object;
        return PremiumContentController.b(premiumContentController, (MemberPriceData)object);
    }
}

