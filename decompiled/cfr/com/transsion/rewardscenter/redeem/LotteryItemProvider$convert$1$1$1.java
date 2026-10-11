/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import android.content.Context;
import androidx.lifecycle.b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.redeem.LotteryItemProvider;
import com.transsion.rewardscenter.redeem.b;
import com.transsion.rewardscenter.redeem.c;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.RedeemLotteryResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

final class LotteryItemProvider$convert$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ LotteryItemProvider this$0;

    LotteryItemProvider$convert$1$1$1(String string2, LotteryItemProvider lotteryItemProvider, Continuation continuation) {
        this.$id = string2;
        this.this$0 = lotteryItemProvider;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(LotteryItemProvider lotteryItemProvider, String string2, String string3) {
        return LotteryItemProvider$convert$1$1$1.g(lotteryItemProvider, string2, string3);
    }

    public static /* synthetic */ Unit d(LotteryItemProvider lotteryItemProvider, RedeemLotteryResult redeemLotteryResult) {
        return LotteryItemProvider$convert$1$1$1.h(lotteryItemProvider, redeemLotteryResult);
    }

    private static final Unit g(LotteryItemProvider object, String object2, String string2) {
        int n8;
        object2 = LotteryItemProvider.z((LotteryItemProvider)object).c().o();
        Boolean bl = Boolean.FALSE;
        ((b0)object2).n(bl);
        if (string2 == null || (n8 = StringsKt.q0(string2)) != 0) {
            object = ((BaseItemProvider)object).k();
            n8 = R$string.redeem_failed_tips;
            string2 = ((Context)object).getString(n8);
        }
        Intrinsics.e(string2);
        p.a(false, string2);
        return Unit.a;
    }

    private static final Unit h(LotteryItemProvider lotteryItemProvider, RedeemLotteryResult object) {
        object = LotteryItemProvider.z(lotteryItemProvider).c().o();
        Boolean bl = Boolean.FALSE;
        ((b0)object).n(bl);
        object = lotteryItemProvider.k();
        int n8 = R$string.redeem_success;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        n8 = 1;
        p.a(n8 != 0, (String)object);
        RewardsCenterModel.j(LotteryItemProvider.z(lotteryItemProvider).c(), null, n8, null);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$id;
        LotteryItemProvider lotteryItemProvider = this.this$0;
        object = new LotteryItemProvider$convert$1$1$1(string2, lotteryItemProvider, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LotteryItemProvider$convert$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LotteryItemProvider$convert$1$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = RewardsCenterApiHelper.a;
            String string2 = this.$id;
            LotteryItemProvider lotteryItemProvider = this.this$0;
            b b9 = new b(lotteryItemProvider);
            lotteryItemProvider = this.this$0;
            c c9 = new c(lotteryItemProvider);
            this.label = n9;
            object = ((RewardsCenterApiHelper)object).q(string2, b9, c9, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

