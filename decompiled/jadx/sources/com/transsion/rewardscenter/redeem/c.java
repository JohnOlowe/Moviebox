package com.transsion.rewardscenter.redeem;

import com.transsion.rewardscenterapi.RedeemLotteryResult;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LotteryItemProvider f59870a;

    public /* synthetic */ c(LotteryItemProvider lotteryItemProvider) {
        this.f59870a = lotteryItemProvider;
    }

    public final Object invoke(Object obj) {
        return LotteryItemProvider$convert$1$1$1.h(this.f59870a, (RedeemLotteryResult) obj);
    }
}
