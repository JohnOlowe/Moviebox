package com.transsion.rewardscenter.redeem;

import android.view.View;
import com.transsion.rewardscenterapi.LotteryPrize;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class a implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f59865a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LotteryItemProvider f59866b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e f59867c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ LotteryPrize f59868d;

    public /* synthetic */ a(boolean z10, LotteryItemProvider lotteryItemProvider, e eVar, LotteryPrize lotteryPrize) {
        this.f59865a = z10;
        this.f59866b = lotteryItemProvider;
        this.f59867c = eVar;
        this.f59868d = lotteryPrize;
    }

    public final Object invoke(Object obj) {
        return LotteryItemProvider.B(this.f59865a, this.f59866b, this.f59867c, this.f59868d, (View) obj);
    }
}
