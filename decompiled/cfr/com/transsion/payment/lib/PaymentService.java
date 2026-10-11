/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.PaymentService$getSkuList$1;
import com.transsion.payment.lib.PaymentService$orderCheck4Paynicorn$1;
import com.transsion.payment.lib.PaymentService$paymentOrderCheck$1;
import com.transsion.payment.lib.PaymentService$paymentOrderCreate4Gp$1;
import com.transsion.payment.lib.PaymentService$paymentOrderCreate4Paynicorn$1;
import com.transsion.payment.lib.a;
import com.transsion.payment.lib.bean.HttpErrorBodyBean;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.g;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;
import retrofit2.HttpException;
import zg.c;

public final class PaymentService {
    private final Lazy a;

    public PaymentService() {
        Object object = new g();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ a a() {
        return PaymentService.f();
    }

    private final String b() {
        String string2 = PaymentService.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final a c() {
        return (a)this.a.getValue();
    }

    private static final a f() {
        return (a)c.e.a().h(a.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object d(Continuation var1_1) {
        var2_4 = var1_1 instanceof PaymentService$getSkuList$1;
        if (!var2_4) ** GOTO lbl-1000
        var3_5 = var1_1;
        var3_5 = (PaymentService$getSkuList$1)var1_1;
        var4_6 = var3_5.label;
        var5_7 = -1 << -1;
        var6_8 = var4_6 & var5_7;
        if (var6_8 != 0) {
            var3_5.label = var4_6 -= var5_7;
        } else lbl-1000:
        // 2 sources

        {
            var3_5 = new PaymentService$getSkuList$1(this, (Continuation)var1_1);
        }
        var1_1 = var3_5.result;
        var7_9 = IntrinsicsKt.f();
        var5_7 = var3_5.label;
        var6_8 = 1;
        if (var5_7 != 0) {
            if (var5_7 != var6_8) {
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            try {
                ResultKt.b(var1_1);
                return var1_1;
            }
            catch (Throwable var1_2) {}
        } else {
            ResultKt.b(var1_1);
            {
                var1_1 = Result.Companion;
                var1_1 = this.c();
                var8_10 = vg.a.a;
                var8_10 = var8_10.a();
                var3_5.label = var6_8;
                var1_1 = var1_1.e((String)var8_10, (Continuation)var3_5);
                if (var1_1 != var7_9) return var1_1;
                return var7_9;
            }
        }
        var3_5 = Result.Companion;
        var1_3 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.a(var1_2)));
        if (var1_3 == null) {
            var1_3 = new KotlinNothingValueException();
            throw var1_3;
        }
        var2_4 = var1_3 instanceof HttpException;
        var4_6 = 0;
        var7_9 = null;
        if (var2_4) {
            var3_5 = d.a;
            var8_11 = this.b();
            var9_13 = var1_3;
            var9_13 = (HttpException)var1_3;
            var10_15 = var9_13.code();
            var11_16 = var9_13.message();
            var12_17 = new StringBuilder();
            var12_17.append(var8_11);
            var12_17.append(" --> getSkuList() --> code = ");
            var12_17.append(var10_15);
            var12_17.append(" -- message = ");
            var12_17.append(var11_16);
            var8_11 = var12_17.toString();
            var3_5.b(var8_11);
            var1_3 = String.valueOf(var1_3.getMessage());
            var8_11 = String.valueOf(var9_13.code());
            return new BaseDto((String)var1_3, var8_11, null, "");
        }
        var3_5 = d.a;
        var8_12 = this.b();
        var1_3 = var1_3.getMessage();
        var9_14 = new StringBuilder();
        var9_14.append(var8_12);
        var9_14.append(" --> getSkuList() --> error = ");
        var9_14.append((String)var1_3);
        var1_3 = var9_14.toString();
        var3_5.b((String)var1_3);
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object e(String var1_1, Continuation var2_4) {
        block13: {
            var3_5 = var2_4 instanceof PaymentService$orderCheck4Paynicorn$1;
            if (!var3_5) ** GOTO lbl-1000
            var4_6 = var2_4;
            var4_6 = (PaymentService$orderCheck4Paynicorn$1)var2_4;
            var5_7 = var4_6.label;
            var6_8 = -1 << -1;
            var7_9 = var5_7 & var6_8;
            if (var7_9 != 0) {
                var4_6.label = var5_7 -= var6_8;
            } else lbl-1000:
            // 2 sources

            {
                var4_6 = new PaymentService$orderCheck4Paynicorn$1(this, (Continuation)var2_4);
            }
            var2_4 = var4_6.result;
            var8_10 = IntrinsicsKt.f();
            var6_8 = var4_6.label;
            var7_9 = 1;
            if (var6_8 != 0) {
                if (var6_8 != var7_9) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var2_4);
                    return (BaseDto)var2_4;
                }
                catch (Throwable var1_2) {
                    break block13;
                }
            }
            ResultKt.b(var2_4);
            {
                var2_4 = Result.Companion;
                var2_4 = new JsonObject();
                var9_11 = "tradingOrderId";
                var2_4.addProperty((String)var9_11, (String)var1_1);
                var1_1 = RequestBody.Companion;
                var2_4 = var2_4.toString();
                var9_11 = "toString(...)";
                Intrinsics.g(var2_4, (String)var9_11);
                var9_11 = MediaType.Companion;
                var10_12 = "application/json";
                var9_11 = var9_11.parse(var10_12);
                var1_1 = var1_1.create((String)var2_4, (MediaType)var9_11);
                var2_4 = this.c();
                var9_11 = vg.a.a;
                var9_11 = var9_11.a();
                var4_6.label = var7_9;
                var2_4 = var2_4.a((String)var9_11, (RequestBody)var1_1, var4_6);
                if (var2_4 != var8_10) return (BaseDto)var2_4;
                return var8_10;
            }
        }
        var2_4 = Result.Companion;
        var1_3 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.a(var1_2)));
        if (var1_3 == null) {
            var1_3 = new KotlinNothingValueException();
            throw var1_3;
        }
        var11_13 = var1_3 instanceof HttpException;
        var3_5 = false;
        var4_6 = null;
        if (!var11_13) {
            var2_4 = d.a;
            var8_10 = this.b();
            var9_11 = new StringBuilder();
            var9_11.append((String)var8_10);
            var9_11.append(" --> orderCheck4Paynicorn() --> it = ");
            var9_11.append(var1_3);
            var1_3 = var9_11.toString();
            var2_4.b((String)var1_3);
            return null;
        }
        var2_4 = HttpErrorBodyBean.Companion;
        var1_3 = (HttpException)var1_3;
        var1_3 = var2_4.a((HttpException)var1_3);
        var8_10 = "";
        if (var1_3 == null || (var9_11 = var1_3.getMessage()) == null) {
            var9_11 = var8_10;
        }
        if (var1_3 == null || (var12_14 = var1_3.getCode()) == null) {
            var12_14 = var8_10;
        }
        if (var1_3 == null) return new BaseDto((String)var9_11, (String)var12_14, null, (String)var8_10);
        if ((var1_3 = var1_3.getReason()) == null) return new BaseDto((String)var9_11, (String)var12_14, null, (String)var8_10);
        var8_10 = var1_3;
        return new BaseDto((String)var9_11, (String)var12_14, null, (String)var8_10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object g(String var1_1, String var2_4, String var3_5, String var4_6, Continuation var5_7) {
        block10: {
            var6_8 = var5_7 instanceof PaymentService$paymentOrderCheck$1;
            if (var6_8 == 0) ** GOTO lbl-1000
            var7_9 = var5_7;
            var7_9 = (PaymentService$paymentOrderCheck$1)var5_7;
            var8_10 = var7_9.label;
            var9_11 = -1 << -1;
            var10_12 = var8_10 & var9_11;
            if (var10_12 != 0) {
                var7_9.label = var8_10 -= var9_11;
            } else lbl-1000:
            // 2 sources

            {
                var7_9 = new PaymentService$paymentOrderCheck$1(this, (Continuation)var5_7);
            }
            var5_7 = var7_9.result;
            var11_13 = IntrinsicsKt.f();
            var9_11 = var7_9.label;
            var10_12 = 1;
            if (var9_11 != 0) {
                if (var9_11 != var10_12) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var5_7);
                    return (BaseDto)var5_7;
                }
                catch (Throwable var1_2) {
                    break block10;
                }
            }
            ResultKt.b(var5_7);
            {
                var5_7 = Result.Companion;
                var5_7 = new JsonObject();
                var12_14 = "skuId";
                var5_7.addProperty((String)var12_14, (String)var1_1);
                var1_1 = "purchaseToken";
                var5_7.addProperty((String)var1_1, (String)var2_4);
                var1_1 = "tradingOrderId";
                var5_7.addProperty((String)var1_1, (String)var3_5);
                var1_1 = "gpOrderId";
                var5_7.addProperty((String)var1_1, var4_6);
                var1_1 = RequestBody.Companion;
                var2_4 = var5_7.toString();
                var3_5 = "toString(...)";
                Intrinsics.g(var2_4, (String)var3_5);
                var3_5 = MediaType.Companion;
                var4_6 = "application/json";
                var3_5 = var3_5.parse(var4_6);
                var1_1 = var1_1.create((String)var2_4, (MediaType)var3_5);
                var2_4 = this.c();
                var3_5 = vg.a.a;
                var3_5 = var3_5.a();
                var7_9.label = var10_12;
                var5_7 = var2_4.c((String)var3_5, (RequestBody)var1_1, var7_9);
                if (var5_7 != var11_13) return (BaseDto)var5_7;
                return var11_13;
            }
        }
        var2_4 = Result.Companion;
        var1_3 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.a(var1_2)));
        if (var1_3 == null) {
            var1_3 = new KotlinNothingValueException();
            throw var1_3;
        }
        var13_15 = var1_3 instanceof HttpException;
        var3_5 = null;
        if (var13_15) {
            var2_4 = d.a;
            var4_6 = this.b();
            var5_7 = var1_3;
            var5_7 = (HttpException)var1_3;
            var6_8 = var5_7.code();
            var11_13 = var5_7.message();
            var12_14 = new StringBuilder();
            var12_14.append(var4_6);
            var12_14.append(" --> paymentOrderCheck() --> code = ");
            var12_14.append(var6_8);
            var12_14.append(" -- message = ");
            var12_14.append((String)var11_13);
            var4_6 = var12_14.toString();
            var2_4.b(var4_6);
            var1_3 = String.valueOf(var1_3.getMessage());
            var4_6 = String.valueOf(var5_7.code());
            return new BaseDto((String)var1_3, var4_6, null, "");
        }
        var2_4 = d.a;
        var4_6 = this.b();
        var1_3 = var1_3.getMessage();
        var5_7 = new StringBuilder();
        var5_7.append(var4_6);
        var5_7.append(" --> paymentOrderCheck() --> error = ");
        var5_7.append((String)var1_3);
        var1_3 = var5_7.toString();
        var2_4.b((String)var1_3);
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object h(String var1_1, String var2_4, Map var3_5, Continuation var4_6) {
        block11: {
            var5_7 = var4_6 instanceof PaymentService$paymentOrderCreate4Gp$1;
            if (!var5_7) ** GOTO lbl-1000
            var6_8 = var4_6;
            var6_8 = (PaymentService$paymentOrderCreate4Gp$1)var4_6;
            var7_9 = var6_8.label;
            var8_10 = -1 << -1;
            var9_11 = var7_9 & var8_10;
            if (var9_11 != 0) {
                var6_8.label = var7_9 -= var8_10;
            } else lbl-1000:
            // 2 sources

            {
                var6_8 = new PaymentService$paymentOrderCreate4Gp$1(this, (Continuation)var4_6);
            }
            var4_6 = var6_8.result;
            var10_12 = IntrinsicsKt.f();
            var8_10 = var6_8.label;
            var9_11 = 1;
            if (var8_10 != 0) {
                if (var8_10 != var9_11) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var4_6);
                    return (BaseDto)var4_6;
                }
                catch (Throwable var1_2) {
                    break block11;
                }
            }
            ResultKt.b(var4_6);
            {
                var4_6 = Result.Companion;
                var4_6 = new JsonObject();
                var11_13 = "skuId";
                var4_6.addProperty(var11_13, (String)var1_1);
                var1_1 = "cpFrontPage";
                var4_6.addProperty((String)var1_1, (String)var2_4);
                var1_1 = "toString(...)";
                if (var3_5 != null) {
                    var2_4 = new JSONObject((Map)var3_5);
                    var2_4 = var2_4.toString();
                    Intrinsics.g(var2_4, (String)var1_1);
                    var3_5 = "ext";
                    var4_6.addProperty((String)var3_5, (String)var2_4);
                }
                var2_4 = RequestBody.Companion;
                var3_5 = var4_6.toString();
                Intrinsics.g(var3_5, (String)var1_1);
                var1_1 = MediaType.Companion;
                var4_6 = "application/json";
                var1_1 = var1_1.parse((String)var4_6);
                var1_1 = var2_4.create((String)var3_5, (MediaType)var1_1);
                var2_4 = this.c();
                var3_5 = vg.a.a;
                var3_5 = var3_5.a();
                var6_8.label = var9_11;
                var4_6 = var2_4.b((String)var3_5, (RequestBody)var1_1, (Continuation)var6_8);
                if (var4_6 != var10_12) return (BaseDto)var4_6;
                return var10_12;
            }
        }
        var2_4 = Result.Companion;
        var1_3 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.a(var1_2)));
        if (var1_3 == null) {
            var1_3 = new KotlinNothingValueException();
            throw var1_3;
        }
        var12_14 = var1_3 instanceof HttpException;
        var3_5 = null;
        if (var12_14) {
            var2_4 = d.a;
            var4_6 = this.b();
            var6_8 = var1_3;
            var6_8 = (HttpException)var1_3;
            var7_9 = var6_8.code();
            var11_13 = var6_8.message();
            var13_15 = new StringBuilder();
            var13_15.append((String)var4_6);
            var13_15.append(" --> paymentOrderCreate4Gp() --> code = ");
            var13_15.append(var7_9);
            var13_15.append(" -- message = ");
            var13_15.append(var11_13);
            var4_6 = var13_15.toString();
            var2_4.b((String)var4_6);
            var1_3 = String.valueOf(var1_3.getMessage());
            var4_6 = String.valueOf(var6_8.code());
            return new BaseDto((String)var1_3, (String)var4_6, null, "");
        }
        var2_4 = d.a;
        var4_6 = this.b();
        var1_3 = var1_3.getMessage();
        var6_8 = new StringBuilder();
        var6_8.append((String)var4_6);
        var6_8.append(" --> paymentOrderCreate4Gp() --> error = ");
        var6_8.append((String)var1_3);
        var1_3 = var6_8.toString();
        var2_4.b((String)var1_3);
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object i(String var1_1, Double var2_4, String var3_5, Map var4_6, Continuation var5_7) {
        block13: {
            var6_8 = var5_7 instanceof PaymentService$paymentOrderCreate4Paynicorn$1;
            if (!var6_8) ** GOTO lbl-1000
            var7_9 = var5_7;
            var7_9 = (PaymentService$paymentOrderCreate4Paynicorn$1)var5_7;
            var8_10 = var7_9.label;
            var9_11 = -1 << -1;
            var10_12 = var8_10 & var9_11;
            if (var10_12 != 0) {
                var7_9.label = var8_10 -= var9_11;
            } else lbl-1000:
            // 2 sources

            {
                var7_9 = new PaymentService$paymentOrderCreate4Paynicorn$1(this, (Continuation)var5_7);
            }
            var5_7 = var7_9.result;
            var11_13 = IntrinsicsKt.f();
            var9_11 = var7_9.label;
            var10_12 = 1;
            if (var9_11 != 0) {
                if (var9_11 != var10_12) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var5_7);
                    return (BaseDto)var5_7;
                }
                catch (Throwable var1_2) {
                    break block13;
                }
            }
            ResultKt.b(var5_7);
            {
                var5_7 = Result.Companion;
                var5_7 = new JsonObject();
                var12_15 = "skuId";
                var5_7.addProperty(var12_15, (String)var1_1);
                var1_1 = "payAmount";
                if (var2_4 != null) {
                    var2_4 = var2_4.toString();
                } else {
                    var13_14 = false;
                    var2_4 = null;
                }
                var5_7.addProperty((String)var1_1, (String)var2_4);
                var1_1 = "cpFrontPage";
                var5_7.addProperty((String)var1_1, (String)var3_5);
                var1_1 = "toString(...)";
                if (var4_6 != null) {
                    var2_4 = new JSONObject((Map)var4_6);
                    var2_4 = var2_4.toString();
                    Intrinsics.g(var2_4, (String)var1_1);
                    var3_5 = "ext";
                    var5_7.addProperty((String)var3_5, (String)var2_4);
                }
                var2_4 = RequestBody.Companion;
                var3_5 = var5_7.toString();
                Intrinsics.g(var3_5, (String)var1_1);
                var1_1 = MediaType.Companion;
                var4_6 = "application/json";
                var1_1 = var1_1.parse((String)var4_6);
                var1_1 = var2_4.create((String)var3_5, (MediaType)var1_1);
                var2_4 = this.c();
                var3_5 = vg.a.a;
                var3_5 = var3_5.a();
                var7_9.label = var10_12;
                var5_7 = var2_4.d((String)var3_5, (RequestBody)var1_1, (Continuation)var7_9);
                if (var5_7 != var11_13) return (BaseDto)var5_7;
                return var11_13;
            }
        }
        var2_4 = Result.Companion;
        var1_3 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.a(var1_2)));
        if (var1_3 == null) {
            var1_3 = new KotlinNothingValueException();
            throw var1_3;
        }
        var13_14 = var1_3 instanceof HttpException;
        if (var13_14) {
            var2_4 = d.a;
            var3_5 = this.b();
            var4_6 = var1_3;
            var4_6 = (HttpException)var1_3;
            var14_16 = var4_6.code();
            var7_9 = var4_6.message();
            var11_13 = new StringBuilder();
            var11_13.append((String)var3_5);
            var11_13.append(" --> paymentOrderCreate4Paynicorn() --> code = ");
            var11_13.append(var14_16);
            var11_13.append(" -- message = ");
            var11_13.append((String)var7_9);
            var3_5 = var11_13.toString();
            var2_4.b((String)var3_5);
            var1_3 = String.valueOf(((Throwable)var1_3).getMessage());
            var3_5 = String.valueOf(var4_6.code());
            return new BaseDto((String)var1_3, (String)var3_5, null, "");
        }
        var2_4 = d.a;
        var3_5 = this.b();
        var1_3 = var1_3.getMessage();
        var4_6 = new StringBuilder();
        var4_6.append((String)var3_5);
        var4_6.append(" --> paymentOrderCreate4Paynicorn() --> error = ");
        var4_6.append((String)var1_3);
        var1_3 = var4_6.toString();
        var2_4.b((String)var1_3);
        return null;
    }
}

