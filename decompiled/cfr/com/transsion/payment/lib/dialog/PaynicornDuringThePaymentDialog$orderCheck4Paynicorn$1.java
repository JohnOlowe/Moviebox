/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.dialog;

import android.text.TextUtils;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ PaynicornDuringThePaymentDialog this$0;

    PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, Continuation continuation) {
        this.this$0 = paynicornDuringThePaymentDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog = this.this$0;
        object = new PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1(paynicornDuringThePaymentDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block22: {
            block24: {
                block26: {
                    block27: {
                        block21: {
                            block25: {
                                block23: {
                                    var2_3 = IntrinsicsKt.f();
                                    var3_4 = this.label;
                                    var4_5 = 1;
                                    var5_6 = 2;
                                    if (var3_4 != 0) {
                                        if (var3_4 != var4_5) {
                                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw var1_1;
                                        }
                                        var2_3 = (PaynicornDuringThePaymentDialog)this.L$0;
                                        try {
                                            ResultKt.b(var1_1);
                                            break block21;
                                        }
                                        finally {
                                            break block22;
                                        }
                                    }
                                    ResultKt.b(var1_1);
                                    var1_1 = this.this$0;
                                    try {
                                        var6_7 = Result.Companion;
                                        var6_7 = PaynicornDuringThePaymentDialog.x0((PaynicornDuringThePaymentDialog)var1_1);
                                        var7_8 = PaynicornDuringThePaymentDialog.w0((PaynicornDuringThePaymentDialog)var1_1);
                                        if (var7_8 == null) break block23;
                                    }
                                    catch (Throwable var1_2) {}
                                    var7_8 = var7_8.getTradingOrderId();
                                    break block25;
                                }
                                var8_9 = 0;
                                var7_8 = null;
                            }
                            this.L$0 = var1_1;
                            this.label = var4_5;
                            var6_7 = var6_7.e((String)var7_8, this);
                            if (var6_7 == var2_3) {
                                return var2_3;
                            }
                            var2_3 = var1_1;
                            var1_1 = var6_7;
                        }
                        var1_1 = (BaseDto)var1_1;
                        if (var1_1 != null) {
                            var6_7 = var1_1.getCode();
                        } else {
                            var3_4 = 0;
                            var6_7 = null;
                        }
                        if (var6_7 == null) ** GOTO lbl-1000
                        var4_5 = var6_7.hashCode();
                        if (var4_5 == (var8_9 = 48)) break block26;
                        var8_9 = 51508;
                        if (var4_5 == var8_9) break block27;
                        var8_9 = 52469;
                        if (var4_5 != var8_9 || (var3_4 = (int)var6_7.equals(var9_10 = "500")) == 0) ** GOTO lbl-1000
                        var1_1 = "orderCheck4Paynicorn() --> 500 --> \u670d\u52a1\u5668\u5185\u90e8\u9519\u8bef";
                        var3_4 = 1005;
                        PaynicornDuringThePaymentDialog.A0((PaynicornDuringThePaymentDialog)var2_3, var3_4, (String)var1_1);
                        break block24;
                    }
                    var9_10 = "400";
                    var3_4 = (int)var6_7.equals(var9_10);
                    if (var3_4 == 0) ** GOTO lbl-1000
                    var6_7 = var1_1.getReason();
                    var3_4 = (int)TextUtils.equals((CharSequence)var6_7, var9_10 = "PAY_PROCESSING");
                    if (var3_4 != 0) {
                        var1_1 = "orderCheck4Paynicorn() --> code = 400 -- \u652f\u4ed8\u672a\u5b8c\u6210";
                        var3_4 = 1003;
                        PaynicornDuringThePaymentDialog.D0((PaynicornDuringThePaymentDialog)var2_3, (String)var1_1, var3_4);
                        break block24;
                    } else {
                        var6_7 = var1_1.getReason();
                        var3_4 = (int)TextUtils.equals((CharSequence)var6_7, var9_10 = "PAY_FAILED");
                        if (var3_4 != 0) {
                            var1_1 = "orderCheck4Paynicorn() --> 400 --> \u652f\u4ed8\u5931\u8d25: \u5c31\u662f\u4ed8\u94b1\u4e86\uff0c\u4f46\u662f\u7b2c\u4e09\u65b9\u6e20\u9053\u6ca1\u6709\u6210\u529f";
                            var3_4 = 1004;
                            PaynicornDuringThePaymentDialog.A0((PaynicornDuringThePaymentDialog)var2_3, var3_4, (String)var1_1);
                            break block24;
                        } else {
                            var1_1 = var1_1.getReason();
                            var6_7 = new StringBuilder();
                            var9_10 = "orderCheck4Paynicorn() --> code = 400 -- reason = ";
                            var6_7.append(var9_10);
                            var6_7.append((String)var1_1);
                            var1_1 = var6_7.toString();
                            PaynicornDuringThePaymentDialog.R0((PaynicornDuringThePaymentDialog)var2_3, (String)var1_1, 0, var5_6, null);
                        }
                    }
                    break block24;
                }
                var9_10 = "0";
                var3_4 = (int)var6_7.equals(var9_10);
                if (var3_4 != 0) {
                    PaynicornDuringThePaymentDialog.B0((PaynicornDuringThePaymentDialog)var2_3, (BaseDto)var1_1);
                } else lbl-1000:
                // 4 sources

                {
                    if (var1_1 != null) {
                        var6_7 = var1_1.getCode();
                    } else {
                        var3_4 = 0;
                        var6_7 = null;
                    }
                    if (var1_1 != null) {
                        var9_10 = var1_1.getMsg();
                    } else {
                        var4_5 = 0;
                        var9_10 = null;
                    }
                    var1_1 = var1_1 != null ? var1_1.getReason() : null;
                    var7_8 = new StringBuilder();
                    var10_11 = "orderCheck4Paynicorn() --> code = ";
                    var7_8.append(var10_11);
                    var7_8.append((String)var6_7);
                    var6_7 = " -- msg = ";
                    var7_8.append((String)var6_7);
                    var7_8.append(var9_10);
                    var6_7 = " -- reason = ";
                    var7_8.append((String)var6_7);
                    var7_8.append((String)var1_1);
                    var1_1 = var7_8.toString();
                    PaynicornDuringThePaymentDialog.R0((PaynicornDuringThePaymentDialog)var2_3, (String)var1_1, 0, var5_6, null);
                }
            }
            var1_1 = Unit.a;
            return Result.constructor-impl(var1_1);
        }
        var2_3 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var2_3 = this.this$0;
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 == null) {
            return Unit.a;
        }
        var6_7 = new StringBuilder();
        var9_10 = "orderCheck4Paynicorn() --> getOrElse() --> it = ";
        var6_7.append(var9_10);
        var6_7.append(var1_1);
        var1_1 = var6_7.toString();
        PaynicornDuringThePaymentDialog.R0((PaynicornDuringThePaymentDialog)var2_3, (String)var1_1, 0, var5_6, null);
        return Unit.a;
    }
}

