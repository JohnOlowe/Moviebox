/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import android.content.Context;
import androidx.core.content.b;
import com.blankj.utilcode.util.ToastUtils;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.bean.lottery.LotteryDrawResultEntity;
import com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean;
import com.transsion.commercialization.pslink.a;
import com.transsion.commercialization.task.treasure.b$a;
import com.transsion.commercialization.task.wheel.TreasureWheelDialog;
import com.transsion.wrapperad.R$string;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import ok.c;
import okhttp3.MediaType;
import okhttp3.RequestBody;

final class TreasureWheelDialog$lotteryDraw$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TreasureWheelDialog this$0;

    TreasureWheelDialog$lotteryDraw$1(TreasureWheelDialog treasureWheelDialog, Continuation continuation) {
        this.this$0 = treasureWheelDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TreasureWheelDialog treasureWheelDialog = this.this$0;
        TreasureWheelDialog$lotteryDraw$1 treasureWheelDialog$lotteryDraw$1 = new TreasureWheelDialog$lotteryDraw$1(treasureWheelDialog, continuation);
        treasureWheelDialog$lotteryDraw$1.L$0 = object;
        return treasureWheelDialog$lotteryDraw$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TreasureWheelDialog$lotteryDraw$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TreasureWheelDialog$lotteryDraw$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block19: {
            block18: {
                block20: {
                    var2_3 = "idempotentKey";
                    var3_4 /* !! */  = IntrinsicsKt.f();
                    var4_5 = this.label;
                    var5_6 = 2;
                    var6_7 = 1;
                    var7_8 = null;
                    if (var4_5 != 0) {
                        if (var4_5 != var6_7) {
                            if (var4_5 != var5_6) {
                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var1_1;
                            }
                            var2_3 = (BaseDto)this.L$1;
                            var3_4 /* !! */  = (TreasureWheelDialog)this.L$0;
                            try {
                                ResultKt.b(var1_1);
                                break block18;
                            }
                            finally {
                                break block19;
                            }
                        }
                        var2_3 = (TreasureWheelDialog)this.L$0;
                        ResultKt.b(var1_1);
                        break block20;
                    }
                    ResultKt.b(var1_1);
                    var1_1 = (n0)this.L$0;
                    var1_1 = this.this$0;
                    try {
                        var8_9 = Result.Companion;
                        var8_9 = c.a;
                        var9_10 = var1_1.getClassTag();
                        var10_11 = new StringBuilder();
                        var10_11.append((String)var9_10);
                        var9_10 = " --> lotteryDraw() --> \u8c03\u7528\u670d\u52a1\u7aef\u62bd\u5956\u63a5\u53e3";
                        var10_11.append((String)var9_10);
                        var9_10 = var10_11.toString();
                        var8_9.a((String)var9_10);
                        var8_9 = new JsonObject();
                        var9_10 = "activityId";
                        var10_11 = TreasureWheelDialog.t0((TreasureWheelDialog)var1_1);
                        var10_11 = var10_11 != null && (var10_11 = var10_11.getActivity()) != null ? var10_11.getId() : null;
                        var8_9.addProperty((String)var9_10, (String)var10_11);
                        var8_9.addProperty((String)var2_3, (String)var2_3);
                        var2_3 = RequestBody.Companion;
                        var8_9 = var8_9.toString();
                        var9_10 = "toString(...)";
                        Intrinsics.g(var8_9, (String)var9_10);
                        var9_10 = MediaType.Companion;
                        var10_11 = "application/json";
                        var9_10 = var9_10.parse((String)var10_11);
                        var11_12 = var2_3.create((String)var8_9, (MediaType)var9_10);
                        var10_11 = TreasureWheelDialog.s0((TreasureWheelDialog)var1_1);
                        this.L$0 = var1_1;
                        this.label = var6_7;
                        var12_13 = 1;
                        var2_3 = b$a.c((com.transsion.commercialization.task.treasure.b)var10_11, null, var11_12, this, var12_13, null);
                        if (var2_3 == var3_4 /* !! */ ) {
                            return var3_4 /* !! */ ;
                        }
                        var13_14 = var2_3;
                        var2_3 = var1_1;
                        var1_1 = var13_14;
                    }
                    catch (Throwable var1_2) {}
                }
                var1_1 = (BaseDto)var1_1;
                var8_9 = a.a;
                var14_15 = var1_1.getData();
                var14_15 = (LotteryDrawResultEntity)var14_15;
                if (var14_15 != null) {
                }
                ** GOTO lbl-1000
                if ((var14_15 = var14_15.getResult()) != null && (var14_15 = var14_15.getPrice()) != null) {
                    var14_15 = var14_15.getId();
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = 0;
                    var14_15 = null;
                }
                var9_10 = new StringBuilder();
                var10_11 = "\u4e2d\u5956\u4e86 --> lotteryDraw = ";
                var9_10.append((String)var10_11);
                var9_10.append((String)var14_15);
                var14_15 = var9_10.toString();
                var8_9.b((String)var14_15);
                this.L$0 = var2_3;
                this.L$1 = var1_1;
                this.label = var5_6;
                var15_16 = 1000L;
                var8_9 = u0.a(var15_16, this);
                if (var8_9 == var3_4 /* !! */ ) {
                    return var3_4 /* !! */ ;
                }
                var3_4 /* !! */  = var2_3;
                var2_3 = var1_1;
            }
            var1_1 = TreasureWheelDialog.r0((TreasureWheelDialog)var3_4 /* !! */ );
            if (var1_1 == null) return Result.constructor-impl(var7_8);
            var1_1 = var1_1.c;
            if (var1_1 == null) return Result.constructor-impl(var7_8);
            var2_3 = var2_3.getData();
            if ((var2_3 = (LotteryDrawResultEntity)var2_3) != null) {
                var7_8 = var2_3.getResult();
            }
            var1_1.endIndicator((LotteryDrawResultEntity$LotteryResultBean)var7_8);
            var7_8 = Unit.a;
            return Result.constructor-impl(var7_8);
        }
        var2_3 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var2_3 = this.this$0;
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 == null) {
            return Unit.a;
        }
        var1_1 = var2_3.getContext();
        if (var1_1 != null) {
            var17_17 = R$string.treasure_something_went_wrong_please_retry;
            var1_1 = b.getString((Context)var1_1, var17_17);
            var17_17 = 0;
            var3_4 /* !! */  = new Object[]{};
            ToastUtils.s((String)var1_1, var3_4 /* !! */ );
        }
        if ((var1_1 = TreasureWheelDialog.r0((TreasureWheelDialog)var2_3)) == null) return Unit.a;
        var1_1 = var1_1.c;
        if (var1_1 == null) return Unit.a;
        var1_1.resetIndicator();
        return Unit.a;
    }
}

