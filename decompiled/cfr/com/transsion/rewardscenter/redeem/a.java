/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import android.view.View;
import com.transsion.rewardscenter.redeem.LotteryItemProvider;
import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenterapi.LotteryPrize;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ LotteryItemProvider b;
    public final /* synthetic */ e c;
    public final /* synthetic */ LotteryPrize d;

    public /* synthetic */ a(boolean bl, LotteryItemProvider lotteryItemProvider, e e9, LotteryPrize lotteryPrize) {
        this.a = bl;
        this.b = lotteryItemProvider;
        this.c = e9;
        this.d = lotteryPrize;
    }

    public final Object invoke(Object object) {
        boolean bl = this.a;
        LotteryItemProvider lotteryItemProvider = this.b;
        e e9 = this.c;
        LotteryPrize lotteryPrize = this.d;
        object = (View)object;
        return LotteryItemProvider.y(bl, lotteryItemProvider, e9, lotteryPrize, (View)object);
    }
}

