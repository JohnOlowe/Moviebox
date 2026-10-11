/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import com.transsion.member.premium.PremiumContentController;
import com.transsion.memberapi.AllMemberRightsData;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ PremiumContentController a;

    public /* synthetic */ f(PremiumContentController premiumContentController) {
        this.a = premiumContentController;
    }

    public final Object invoke(Object object) {
        PremiumContentController premiumContentController = this.a;
        object = (AllMemberRightsData)object;
        return PremiumContentController.g(premiumContentController, (AllMemberRightsData)object);
    }
}

