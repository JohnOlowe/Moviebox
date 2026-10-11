/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper$checkDadaSetDefault$1;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper$claimReward$1;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper$fetchAdTaskInfo$1;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemLottery$1;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper$redeemProduct$1;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper$startClaim$1;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper$submitClaimReceiverInfo$1;
import com.transsion.rewardscenter.utils.g;
import com.transsion.rewardscenter.utils.h;
import com.transsion.rewardscenter.utils.i;
import com.transsion.rewardscenter.utils.j;
import com.transsion.rewardscenter.utils.k;
import com.transsion.rewardscenter.utils.l;
import com.transsion.rewardscenter.utils.m;
import com.transsion.rewardscenter.utils.n;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import com.transsion.rewardscenterapi.PhoneInfo;
import ih.b;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import org.json.JSONArray;
import org.json.JSONObject;
import up.a;
import up.a$a;
import zg.c;

public final class RewardsCenterApiHelper {
    public static final RewardsCenterApiHelper a;
    private static final Lazy b;
    public static final int c;

    static {
        Object object = new RewardsCenterApiHelper();
        a = object;
        object = new g();
        b = LazyKt.b((Function0)object);
        c = 8;
    }

    private RewardsCenterApiHelper() {
    }

    public static /* synthetic */ Unit a(String string2, JSONObject jSONObject) {
        return RewardsCenterApiHelper.m(string2, jSONObject);
    }

    public static /* synthetic */ Unit b(String string2, JSONObject jSONObject) {
        return RewardsCenterApiHelper.v(string2, jSONObject);
    }

    public static /* synthetic */ Unit c(String string2, JSONObject jSONObject) {
        return RewardsCenterApiHelper.r(string2, jSONObject);
    }

    public static /* synthetic */ Unit d(ClaimReceiverRequest claimReceiverRequest, JSONObject jSONObject) {
        return RewardsCenterApiHelper.x(claimReceiverRequest, jSONObject);
    }

    public static /* synthetic */ Unit e(String string2, JSONObject jSONObject) {
        return RewardsCenterApiHelper.t(string2, jSONObject);
    }

    public static /* synthetic */ a f() {
        return RewardsCenterApiHelper.h();
    }

    public static /* synthetic */ Unit g(JSONObject jSONObject) {
        return RewardsCenterApiHelper.k(jSONObject);
    }

    private static final a h() {
        return (a)zg.c.e.a().h(a.class);
    }

    private final RequestBody i(Function1 object) {
        RequestBody$Companion requestBody$Companion = RequestBody.Companion;
        Object object2 = new JSONObject();
        object.invoke(object2);
        object = ((JSONObject)object2).toString();
        Intrinsics.g(object, "toString(...)");
        object2 = MediaType.Companion.parse("application/json");
        return requestBody$Companion.create((String)object, (MediaType)object2);
    }

    private static final Unit k(JSONObject jSONObject) {
        Intrinsics.h(jSONObject, "$this$buildBody");
        String string2 = ih.b.a.i();
        jSONObject.put("gaid", string2);
        return Unit.a;
    }

    private static final Unit m(String string2, JSONObject jSONObject) {
        Intrinsics.h(jSONObject, "$this$buildBody");
        jSONObject.put("drawResultId", string2);
        return Unit.a;
    }

    public static /* synthetic */ Object o(RewardsCenterApiHelper rewardsCenterApiHelper, Function2 function2, Function1 function1, Continuation continuation, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            function2 = null;
        }
        return rewardsCenterApiHelper.n(function2, function1, continuation);
    }

    private final a p() {
        return (a)b.getValue();
    }

    private static final Unit r(String string2, JSONObject jSONObject) {
        Intrinsics.h(jSONObject, "$this$buildBody");
        jSONObject.put("activityId", string2);
        jSONObject.put("num", 1);
        return Unit.a;
    }

    private static final Unit t(String string2, JSONObject jSONObject) {
        Intrinsics.h(jSONObject, "$this$buildBody");
        jSONObject.put("skuId", string2);
        string2 = UUID.randomUUID().toString();
        jSONObject.put("clientOrderId", string2);
        return Unit.a;
    }

    private static final Unit v(String string2, JSONObject jSONObject) {
        String string3 = "$this$buildBody";
        Intrinsics.h(jSONObject, string3);
        if (string2 == null) {
            string2 = "";
        }
        jSONObject.put("taskId", string2);
        string2 = ih.b.a.i();
        jSONObject.put("gaid", string2);
        return Unit.a;
    }

    private static final Unit x(ClaimReceiverRequest object, JSONObject jSONObject) {
        boolean bl;
        Intrinsics.h(jSONObject, "$this$buildBody");
        Object object2 = ((ClaimReceiverRequest)object).getDrawResultId();
        Object object3 = "";
        if (object2 == null) {
            object2 = object3;
        }
        Object object4 = "drawResultId";
        jSONObject.put((String)object4, object2);
        object2 = ((ClaimReceiverRequest)object).getReceiverName();
        if (object2 == null) {
            object2 = object3;
        }
        jSONObject.put("receiverName", object2);
        object2 = new JSONArray();
        object4 = ((ClaimReceiverRequest)object).getPhone();
        if (object4 != null) {
            boolean bl2;
            object4 = ((Iterable)object4).iterator();
            while (bl2 = object4.hasNext()) {
                Object object5 = (PhoneInfo)object4.next();
                JSONObject jSONObject2 = new JSONObject();
                Object object6 = ((PhoneInfo)object5).getCountryNo();
                if (object6 == null) {
                    object6 = object3;
                }
                String string2 = "countryNo";
                jSONObject2.put(string2, object6);
                object6 = ((PhoneInfo)object5).getNumber();
                if (object6 == null) {
                    object6 = object3;
                }
                string2 = "number";
                jSONObject2.put(string2, object6);
                object5 = ((PhoneInfo)object5).getCountryCode();
                if (object5 == null) {
                    object5 = object3;
                }
                object6 = "countryCode";
                jSONObject2.put((String)object6, object5);
                ((JSONArray)object2).put(jSONObject2);
            }
        }
        object4 = Unit.a;
        object4 = "phone";
        jSONObject.put((String)object4, object2);
        object2 = ((ClaimReceiverRequest)object).getAddress();
        if (object2 != null) {
            object3 = object2;
        }
        jSONObject.put("address", object3);
        object2 = ((ClaimReceiverRequest)object).getEmail();
        if (object2 != null && !(bl = StringsKt.q0((CharSequence)object2))) {
            object2 = "email";
            object3 = ((ClaimReceiverRequest)object).getEmail();
            jSONObject.put((String)object2, object3);
        }
        if ((object2 = ((ClaimReceiverRequest)object).getPostCode()) != null && !(bl = StringsKt.q0((CharSequence)object2))) {
            object2 = "postCode";
            object = ((ClaimReceiverRequest)object).getPostCode();
            jSONObject.put((String)object2, object);
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object j(Function2 var1_1, Function1 var2_2, Continuation var3_3) {
        block14: {
            block13: {
                var4_5 = var3_3 instanceof RewardsCenterApiHelper$checkDadaSetDefault$1;
                if (!var4_5) ** GOTO lbl-1000
                var5_6 = var3_3;
                var5_6 = (RewardsCenterApiHelper$checkDadaSetDefault$1)var3_3;
                var6_7 = var5_6.label;
                var7_8 = -1 << -1;
                var8_9 = var6_7 & var7_8;
                if (var8_9 != 0) {
                    var5_6.label = var6_7 -= var7_8;
                } else lbl-1000:
                // 2 sources

                {
                    var5_6 = new RewardsCenterApiHelper$checkDadaSetDefault$1(this, (Continuation)var3_3);
                }
                var9_10 = var5_6;
                var3_3 = var5_6.result;
                var5_6 = IntrinsicsKt.f();
                var6_7 = var9_10.label;
                var7_8 = 1;
                if (var6_7 != 0) {
                    if (var6_7 != var7_8) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var2_2 = var1_1 = var9_10.L$1;
                    var2_2 = (Function1)var1_1;
                    var1_1 = (Function2)var9_10.L$0;
                    try {
                        ResultKt.b(var3_3);
                        break block13;
                    }
                    finally {
                        break block14;
                    }
                }
                ResultKt.b(var3_3);
                var3_3 = new i();
                var10_11 = this.i((Function1)var3_3);
                try {
                    var3_3 = Result.Companion;
                    var11_12 = this.p();
                    var9_10.L$0 = var1_1;
                    var9_10.L$1 = var2_2;
                    var9_10.label = var7_8;
                    var7_8 = 0;
                    var12_13 = 1;
                    var3_3 = a$a.a(var11_12, null, var10_11, var9_10, var12_13, null);
                    if (var3_3 != var5_6) break block13;
                    return var5_6;
                }
                catch (Throwable var3_4) {}
            }
            var3_3 = (BaseDto)var3_3;
            return Result.constructor-impl(var3_3);
        }
        var5_6 = Result.Companion;
        var3_3 = Result.constructor-impl(ResultKt.a(var3_4));
        var4_5 = Result.isSuccess-impl(var3_3);
        if (var4_5) {
            var5_6 = var3_3;
            var5_6 = (BaseDto)var3_3;
            var6_7 = (int)n.a((BaseDto)var5_6);
            if (var6_7 != 0) {
                var5_6 = var5_6.getData();
                var2_2.invoke(var5_6);
            } else if (var1_1 != null) {
                var2_2 = var5_6.getCode();
                var5_6 = var5_6.getMsg();
                var1_1.invoke(var2_2, var5_6);
            }
        }
        if ((var2_2 = Result.exceptionOrNull-impl(var3_3)) == null) return Unit.a;
        if (var1_1 == null) return Unit.a;
        var3_3 = null;
        var2_2 = var2_2.getMessage();
        var1_1.invoke(null, var2_2);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object l(String var1_1, Function2 var2_3, Function1 var3_4, Continuation var4_5) {
        block14: {
            block13: {
                var5_6 = var4_5 instanceof RewardsCenterApiHelper$claimReward$1;
                if (!var5_6) ** GOTO lbl-1000
                var6_7 = var4_5;
                var6_7 = (RewardsCenterApiHelper$claimReward$1)var4_5;
                var7_8 = var6_7.label;
                var8_9 = -1 << -1;
                var9_10 = var7_8 & var8_9;
                if (var9_10 != 0) {
                    var6_7.label = var7_8 -= var8_9;
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = new RewardsCenterApiHelper$claimReward$1(this, (Continuation)var4_5);
                }
                var10_11 = var6_7;
                var4_5 = var6_7.result;
                var6_7 = IntrinsicsKt.f();
                var7_8 = var10_11.label;
                var8_9 = 1;
                if (var7_8 != 0) {
                    if (var7_8 != var8_9) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var3_4 = var1_1 = var10_11.L$1;
                    var3_4 = (Function1)var1_1;
                    var2_3 = var1_1 = var10_11.L$0;
                    var2_3 = (Function2)var1_1;
                    try {
                        ResultKt.b(var4_5);
                        break block13;
                    }
                    finally {
                        break block14;
                    }
                }
                ResultKt.b(var4_5);
                var4_5 = new k((String)var1_1);
                var11_12 = this.i((Function1)var4_5);
                try {
                    var1_1 = Result.Companion;
                    var12_13 = this.p();
                    var10_11.L$0 = var2_3;
                    var10_11.L$1 = var3_4;
                    var10_11.label = var8_9;
                    var8_9 = 0;
                    var13_14 = 1;
                    var4_5 = a$a.b(var12_13, null, var11_12, var10_11, var13_14, null);
                    if (var4_5 != var6_7) break block13;
                    return var6_7;
                }
                catch (Throwable var1_2) {}
            }
            var4_5 = (BaseDto)var4_5;
            return Result.constructor-impl(var4_5);
        }
        var4_5 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var14_15 = Result.isSuccess-impl(var1_1);
        if (var14_15) {
            var4_5 = var1_1;
            var4_5 = (BaseDto)var1_1;
            var5_6 = n.a((BaseDto)var4_5);
            if (var5_6) {
                var4_5 = var4_5.getData();
                var3_4.invoke(var4_5);
            } else if (var2_3 != null) {
                var3_4 = var4_5.getCode();
                var4_5 = var4_5.getMsg();
                var2_3.invoke(var3_4, var4_5);
            }
        }
        if ((var1_1 = Result.exceptionOrNull-impl(var1_1)) == null) return Unit.a;
        if (var2_3 == null) return Unit.a;
        var3_4 = null;
        var1_1 = var1_1.getMessage();
        var2_3.invoke(null, var1_1);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object n(Function2 var1_1, Function1 var2_2, Continuation var3_3) {
        block14: {
            block13: {
                var4_5 = var3_3 instanceof RewardsCenterApiHelper$fetchAdTaskInfo$1;
                if (!var4_5) ** GOTO lbl-1000
                var5_6 = var3_3;
                var5_6 = (RewardsCenterApiHelper$fetchAdTaskInfo$1)var3_3;
                var6_7 = var5_6.label;
                var7_8 = -1 << -1;
                var8_9 = var6_7 & var7_8;
                if (var8_9 != 0) {
                    var5_6.label = var6_7 -= var7_8;
                } else lbl-1000:
                // 2 sources

                {
                    var5_6 = new RewardsCenterApiHelper$fetchAdTaskInfo$1(this, (Continuation)var3_3);
                }
                var3_3 = var5_6.result;
                var9_10 = IntrinsicsKt.f();
                var7_8 = var5_6.label;
                var8_9 = 0;
                var10_11 = 1;
                if (var7_8 != 0) {
                    if (var7_8 != var10_11) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var2_2 = var1_1 = var5_6.L$1;
                    var2_2 = (Function1)var1_1;
                    var1_1 = (Function2)var5_6.L$0;
                    try {
                        ResultKt.b(var3_3);
                        break block13;
                    }
                    finally {
                        break block14;
                    }
                }
                ResultKt.b(var3_3);
                try {
                    var3_3 = Result.Companion;
                    var3_3 = this.p();
                    var5_6.L$0 = var1_1;
                    var5_6.L$1 = var2_2;
                    var5_6.label = var10_11;
                    var3_3 = a$a.c((a)var3_3, null, (Continuation)var5_6, var10_11, null);
                    if (var3_3 != var9_10) break block13;
                    return var9_10;
                }
                catch (Throwable var3_4) {}
            }
            var3_3 = (BaseDto)var3_3;
            return Result.constructor-impl(var3_3);
        }
        var5_6 = Result.Companion;
        var3_3 = Result.constructor-impl(ResultKt.a(var3_4));
        var4_5 = Result.isSuccess-impl(var3_3);
        if (var4_5) {
            var5_6 = var3_3;
            var5_6 = (BaseDto)var3_3;
            var6_7 = (int)n.a((BaseDto)var5_6);
            if (var6_7 != 0) {
                var5_6 = var5_6.getData();
                var2_2.invoke(var5_6);
            } else if (var1_1 != null) {
                var2_2 = var5_6.getCode();
                var5_6 = var5_6.getMsg();
                var1_1.invoke(var2_2, var5_6);
            }
        }
        if ((var2_2 = Result.exceptionOrNull-impl(var3_3)) == null) return Unit.a;
        if (var1_1 == null) return Unit.a;
        var2_2 = var2_2.getMessage();
        var1_1.invoke(null, var2_2);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object q(String var1_1, Function2 var2_3, Function1 var3_4, Continuation var4_5) {
        block14: {
            block13: {
                var5_6 = var4_5 instanceof RewardsCenterApiHelper$redeemLottery$1;
                if (!var5_6) ** GOTO lbl-1000
                var6_7 = var4_5;
                var6_7 = (RewardsCenterApiHelper$redeemLottery$1)var4_5;
                var7_8 = var6_7.label;
                var8_9 = -1 << -1;
                var9_10 = var7_8 & var8_9;
                if (var9_10 != 0) {
                    var6_7.label = var7_8 -= var8_9;
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = new RewardsCenterApiHelper$redeemLottery$1(this, (Continuation)var4_5);
                }
                var10_11 = var6_7;
                var4_5 = var6_7.result;
                var6_7 = IntrinsicsKt.f();
                var7_8 = var10_11.label;
                var8_9 = 1;
                if (var7_8 != 0) {
                    if (var7_8 != var8_9) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var3_4 = var1_1 = var10_11.L$1;
                    var3_4 = (Function1)var1_1;
                    var2_3 = var1_1 = var10_11.L$0;
                    var2_3 = (Function2)var1_1;
                    try {
                        ResultKt.b(var4_5);
                        break block13;
                    }
                    finally {
                        break block14;
                    }
                }
                ResultKt.b(var4_5);
                var4_5 = new m((String)var1_1);
                var11_12 = this.i((Function1)var4_5);
                try {
                    var1_1 = Result.Companion;
                    var12_13 = this.p();
                    var10_11.L$0 = var2_3;
                    var10_11.L$1 = var3_4;
                    var10_11.label = var8_9;
                    var8_9 = 0;
                    var13_14 = 1;
                    var4_5 = a$a.g(var12_13, null, var11_12, var10_11, var13_14, null);
                    if (var4_5 != var6_7) break block13;
                    return var6_7;
                }
                catch (Throwable var1_2) {}
            }
            var4_5 = (BaseDto)var4_5;
            return Result.constructor-impl(var4_5);
        }
        var4_5 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var14_15 = Result.isSuccess-impl(var1_1);
        if (var14_15) {
            var4_5 = var1_1;
            var4_5 = (BaseDto)var1_1;
            var5_6 = n.a((BaseDto)var4_5);
            if (var5_6) {
                var4_5 = var4_5.getData();
                var3_4.invoke(var4_5);
            } else if (var2_3 != null) {
                var3_4 = var4_5.getCode();
                var4_5 = var4_5.getMsg();
                var2_3.invoke(var3_4, var4_5);
            }
        }
        if ((var1_1 = Result.exceptionOrNull-impl(var1_1)) == null) return Unit.a;
        if (var2_3 == null) return Unit.a;
        var3_4 = null;
        var1_1 = var1_1.getMessage();
        var2_3.invoke(null, var1_1);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object s(String var1_1, Function2 var2_3, Function1 var3_4, Continuation var4_5) {
        block14: {
            block13: {
                var5_6 = var4_5 instanceof RewardsCenterApiHelper$redeemProduct$1;
                if (!var5_6) ** GOTO lbl-1000
                var6_7 = var4_5;
                var6_7 = (RewardsCenterApiHelper$redeemProduct$1)var4_5;
                var7_8 = var6_7.label;
                var8_9 = -1 << -1;
                var9_10 = var7_8 & var8_9;
                if (var9_10 != 0) {
                    var6_7.label = var7_8 -= var8_9;
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = new RewardsCenterApiHelper$redeemProduct$1(this, (Continuation)var4_5);
                }
                var10_11 = var6_7;
                var4_5 = var6_7.result;
                var6_7 = IntrinsicsKt.f();
                var7_8 = var10_11.label;
                var8_9 = 1;
                if (var7_8 != 0) {
                    if (var7_8 != var8_9) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var3_4 = var1_1 = var10_11.L$1;
                    var3_4 = (Function1)var1_1;
                    var2_3 = var1_1 = var10_11.L$0;
                    var2_3 = (Function2)var1_1;
                    try {
                        ResultKt.b(var4_5);
                        break block13;
                    }
                    finally {
                        break block14;
                    }
                }
                ResultKt.b(var4_5);
                var4_5 = new h((String)var1_1);
                var11_12 = this.i((Function1)var4_5);
                try {
                    var1_1 = Result.Companion;
                    var12_13 = this.p();
                    var10_11.L$0 = var2_3;
                    var10_11.L$1 = var3_4;
                    var10_11.label = var8_9;
                    var8_9 = 0;
                    var13_14 = 1;
                    var4_5 = a$a.h(var12_13, null, var11_12, var10_11, var13_14, null);
                    if (var4_5 != var6_7) break block13;
                    return var6_7;
                }
                catch (Throwable var1_2) {}
            }
            var4_5 = (BaseDto)var4_5;
            return Result.constructor-impl(var4_5);
        }
        var4_5 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var14_15 = Result.isSuccess-impl(var1_1);
        if (var14_15) {
            var4_5 = var1_1;
            var4_5 = (BaseDto)var1_1;
            var5_6 = n.a((BaseDto)var4_5);
            if (var5_6) {
                var4_5 = var4_5.getData();
                var3_4.invoke(var4_5);
            } else if (var2_3 != null) {
                var3_4 = var4_5.getCode();
                var4_5 = var4_5.getMsg();
                var2_3.invoke(var3_4, var4_5);
            }
        }
        if ((var1_1 = Result.exceptionOrNull-impl(var1_1)) == null) return Unit.a;
        if (var2_3 == null) return Unit.a;
        var3_4 = null;
        var1_1 = var1_1.getMessage();
        var2_3.invoke(null, var1_1);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object u(String var1_1, Function2 var2_3, Function1 var3_4, Continuation var4_5) {
        block13: {
            block12: {
                var5_6 = var4_5 instanceof RewardsCenterApiHelper$startClaim$1;
                if (!var5_6) ** GOTO lbl-1000
                var6_7 = var4_5;
                var6_7 = (RewardsCenterApiHelper$startClaim$1)var4_5;
                var7_8 = var6_7.label;
                var8_9 = -1 << -1;
                var9_10 = var7_8 & var8_9;
                if (var9_10 != 0) {
                    var6_7.label = var7_8 -= var8_9;
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = new RewardsCenterApiHelper$startClaim$1(this, (Continuation)var4_5);
                }
                var10_11 = var6_7;
                var4_5 = var6_7.result;
                var6_7 = IntrinsicsKt.f();
                var7_8 = var10_11.label;
                var8_9 = 1;
                if (var7_8 != 0) {
                    if (var7_8 != var8_9) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var3_4 = var1_1 = var10_11.L$1;
                    var3_4 = (Function1)var1_1;
                    var2_3 = var1_1 = var10_11.L$0;
                    var2_3 = (Function2)var1_1;
                    try {
                        ResultKt.b(var4_5);
                        break block12;
                    }
                    finally {
                        break block13;
                    }
                }
                ResultKt.b(var4_5);
                var4_5 = new j((String)var1_1);
                var11_12 = this.i((Function1)var4_5);
                try {
                    var1_1 = Result.Companion;
                    var12_13 = this.p();
                    var10_11.L$0 = var2_3;
                    var10_11.L$1 = var3_4;
                    var10_11.label = var8_9;
                    var8_9 = 0;
                    var13_14 = 1;
                    var4_5 = a$a.f(var12_13, null, var11_12, var10_11, var13_14, null);
                    if (var4_5 != var6_7) break block12;
                    return var6_7;
                }
                catch (Throwable var1_2) {}
            }
            var4_5 = (BaseDto)var4_5;
            return Result.constructor-impl(var4_5);
        }
        var4_5 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var14_15 = Result.isSuccess-impl(var1_1);
        if (var14_15) {
            var4_5 = var1_1;
            var4_5 = (BaseDto)var1_1;
            var5_6 = n.a((BaseDto)var4_5);
            if (var5_6) {
                var4_5 = var4_5.getData();
                var3_4.invoke(var4_5);
            } else {
                var3_4 = var4_5.getCode();
                var4_5 = var4_5.getMsg();
                var2_3.invoke(var3_4, var4_5);
            }
        }
        if ((var1_1 = Result.exceptionOrNull-impl(var1_1)) == null) return Unit.a;
        var3_4 = null;
        var1_1 = var1_1.getMessage();
        var2_3.invoke(null, var1_1);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object w(ClaimReceiverRequest var1_1, Function2 var2_3, Function1 var3_4, Continuation var4_5) {
        block14: {
            block13: {
                var5_6 = var4_5 instanceof RewardsCenterApiHelper$submitClaimReceiverInfo$1;
                if (!var5_6) ** GOTO lbl-1000
                var6_7 = var4_5;
                var6_7 = (RewardsCenterApiHelper$submitClaimReceiverInfo$1)var4_5;
                var7_8 = var6_7.label;
                var8_9 = -1 << -1;
                var9_10 = var7_8 & var8_9;
                if (var9_10 != 0) {
                    var6_7.label = var7_8 -= var8_9;
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = new RewardsCenterApiHelper$submitClaimReceiverInfo$1(this, (Continuation)var4_5);
                }
                var10_11 = var6_7;
                var4_5 = var6_7.result;
                var6_7 = IntrinsicsKt.f();
                var7_8 = var10_11.label;
                var8_9 = 1;
                if (var7_8 != 0) {
                    if (var7_8 != var8_9) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var3_4 = var1_1 = var10_11.L$1;
                    var3_4 = (Function1)var1_1;
                    var2_3 = var1_1 = var10_11.L$0;
                    var2_3 = (Function2)var1_1;
                    try {
                        ResultKt.b(var4_5);
                        break block13;
                    }
                    finally {
                        break block14;
                    }
                }
                ResultKt.b(var4_5);
                var4_5 = new l((ClaimReceiverRequest)var1_1);
                var11_12 = this.i((Function1)var4_5);
                try {
                    var1_1 = Result.Companion;
                    var12_13 = this.p();
                    var10_11.L$0 = var2_3;
                    var10_11.L$1 = var3_4;
                    var10_11.label = var8_9;
                    var8_9 = 0;
                    var13_14 = 1;
                    var4_5 = a$a.i(var12_13, null, var11_12, var10_11, var13_14, null);
                    if (var4_5 != var6_7) break block13;
                    return var6_7;
                }
                catch (Throwable var1_2) {}
            }
            var4_5 = (BaseDto)var4_5;
            return Result.constructor-impl(var4_5);
        }
        var4_5 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var14_15 = Result.isSuccess-impl(var1_1);
        if (var14_15) {
            var4_5 = var1_1;
            var4_5 = (BaseDto)var1_1;
            var5_6 = n.a((BaseDto)var4_5);
            if (var5_6) {
                var4_5 = var4_5.getData();
                var3_4.invoke(var4_5);
            } else if (var2_3 != null) {
                var3_4 = var4_5.getCode();
                var4_5 = var4_5.getMsg();
                var2_3.invoke(var3_4, var4_5);
            }
        }
        if ((var1_1 = Result.exceptionOrNull-impl(var1_1)) == null) return Unit.a;
        if (var2_3 == null) return Unit.a;
        var3_4 = null;
        var1_1 = var1_1.getMessage();
        var2_3.invoke(null, var1_1);
        return Unit.a;
    }
}

