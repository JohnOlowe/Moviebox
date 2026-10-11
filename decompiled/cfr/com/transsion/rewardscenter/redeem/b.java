/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import com.transsion.rewardscenter.redeem.LotteryItemProvider;
import com.transsion.rewardscenter.redeem.LotteryItemProvider$convert$1$1$1;
import kotlin.jvm.functions.Function2;

public final class b
implements Function2 {
    public final /* synthetic */ LotteryItemProvider a;

    public /* synthetic */ b(LotteryItemProvider lotteryItemProvider) {
        this.a = lotteryItemProvider;
    }

    public final Object invoke(Object object, Object object2) {
        LotteryItemProvider lotteryItemProvider = this.a;
        object = (String)object;
        object2 = (String)object2;
        return LotteryItemProvider$convert$1$1$1.a(lotteryItemProvider, (String)object, (String)object2);
    }
}

