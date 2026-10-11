/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import com.transsion.rewardscenter.redeem.LotteryItemProvider;
import com.transsion.rewardscenter.redeem.LotteryItemProvider$convert$1$1$1;
import com.transsion.rewardscenterapi.RedeemLotteryResult;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ LotteryItemProvider a;

    public /* synthetic */ c(LotteryItemProvider lotteryItemProvider) {
        this.a = lotteryItemProvider;
    }

    public final Object invoke(Object object) {
        LotteryItemProvider lotteryItemProvider = this.a;
        object = (RedeemLotteryResult)object;
        return LotteryItemProvider$convert$1$1$1.d(lotteryItemProvider, (RedeemLotteryResult)object);
    }
}

