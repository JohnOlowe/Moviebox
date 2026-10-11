/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.lottery;

import android.content.Context;
import androidx.core.content.b;
import com.therouter.TheRouter;
import com.transsion.bean.lottery.LotteryUserInfoEntity;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.lottery.LotteryTipView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import ok.c;

final class LotteryTipView$getLotteryUserInfoEntity$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ LotteryTipView this$0;

    LotteryTipView$getLotteryUserInfoEntity$1(LotteryTipView lotteryTipView, Continuation continuation) {
        this.this$0 = lotteryTipView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LotteryTipView lotteryTipView = this.this$0;
        object = new LotteryTipView$getLotteryUserInfoEntity$1(lotteryTipView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LotteryTipView$getLotteryUserInfoEntity$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LotteryTipView$getLotteryUserInfoEntity$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block13: {
            block14: {
                var2_2 = IntrinsicsKt.f();
                var3_3 = this.label;
                var4_4 = 1;
                var5_5 = null;
                if (var3_3 == 0) break block13;
                if (var3_3 != var4_4) break block14;
                var2_2 = (LotteryTipView)this.L$0;
                ResultKt.b(var1_1);
                ** GOTO lbl25
            }
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
        }
        ResultKt.b(var1_1);
        var1_1 = this.this$0;
        var6_6 = new Object[]{};
        var7_7 = (ITaskCenterApi)TheRouter.d(ITaskCenterApi.class, var6_6);
        if (var7_7 != null) {
            this.L$0 = var1_1;
            this.label = var4_4;
            if ((var7_7 = var7_7.e(this)) == var2_2) {
                return var2_2;
            }
            var2_2 = var1_1;
            var1_1 = var7_7;
lbl25:
            // 2 sources

            var1_1 = (LotteryUserInfoEntity)var1_1;
            var8_8 = var2_2;
            var2_2 = var1_1;
            var1_1 = var8_8;
        } else {
            var2_2 = null;
        }
        LotteryTipView.access$setLotteryUserInfoEntity$p((LotteryTipView)var1_1, (LotteryUserInfoEntity)var2_2);
        LotteryTipView.access$setRequesting$p(this.this$0, false);
        var1_1 = this.this$0.getContext();
        if (var1_1 != null) {
            var2_2 = this.this$0;
            var7_7 = LotteryTipView.access$getLotteryUserInfoEntity$p((LotteryTipView)var2_2);
            if (var7_7 != null && (var7_7 = var7_7.getPriceItems()) != null) {
                var3_3 = var7_7.size();
            } else {
                var3_3 = 0;
                var7_7 = null;
            }
            if (var3_3 > 0) {
                var4_4 = R$string.lottery_unclaimed_rewards;
                var1_1 = b.getString((Context)var1_1, var4_4);
                Intrinsics.g(var1_1, "getString(...)");
                var9_9 = new StringBuilder();
                var9_9.append((String)var1_1);
                var9_9.append(var3_3);
                var1_1 = var9_9.toString();
                var9_9 = LotteryTipView.access$getBinding$p((LotteryTipView)var2_2).d;
                var9_9.setText((CharSequence)var1_1);
            } else {
                var9_9 = LotteryTipView.access$getBinding$p((LotteryTipView)var2_2).d;
                var10_10 = R$string.lottery_win_big_prizes;
                var1_1 = b.getString((Context)var1_1, var10_10);
                var9_9.setText((CharSequence)var1_1);
            }
            var1_1 = LotteryTipView.access$getLotteryUserInfoEntity$p((LotteryTipView)var2_2);
            if (var1_1 != null && (var1_1 = var1_1.getInfo()) != null) {
                var1_1 = var1_1.getActivityId();
            } else {
                var11_11 = 0;
                var1_1 = null;
            }
            var9_9 = "0";
            var11_11 = Intrinsics.c(var1_1, var9_9);
            if (var11_11 != 0) {
                LotteryTipView.access$setCountryEnable$p((LotteryTipView)var2_2, false);
                var11_11 = 8;
                var2_2.setVisibility(var11_11);
            } else {
                var2_2.setVisibility(0);
            }
            var1_1 = c.a;
            var9_9 = LotteryTipView.access$getClassTag((LotteryTipView)var2_2);
            var2_2 = LotteryTipView.access$getLotteryUserInfoEntity$p((LotteryTipView)var2_2);
            if (var2_2 != null && (var2_2 = var2_2.getInfo()) != null) {
                var5_5 = var2_2.getActivityId();
            }
            var2_2 = new StringBuilder();
            var2_2.append((String)var9_9);
            var9_9 = " --> getLotteryUserInfoEntity() --> size = ";
            var2_2.append((String)var9_9);
            var2_2.append(var3_3);
            var7_7 = " --> activityId = ";
            var2_2.append((String)var7_7);
            var2_2.append(var5_5);
            var2_2 = var2_2.toString();
            var1_1.a((String)var2_2);
        }
        return Unit.a;
    }
}

