/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import com.transsion.member.premium.PremiumContentController;
import com.transsion.memberapi.MemberDetail;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ PremiumContentController a;

    public /* synthetic */ d(PremiumContentController premiumContentController) {
        this.a = premiumContentController;
    }

    public final Object invoke(Object object) {
        PremiumContentController premiumContentController = this.a;
        object = (MemberDetail)object;
        return PremiumContentController.a(premiumContentController, (MemberDetail)object);
    }
}

