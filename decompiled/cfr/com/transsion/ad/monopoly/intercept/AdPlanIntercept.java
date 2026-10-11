/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.AdPlanIntercept$isHit$1;
import com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler;
import com.transsion.ad.monopoly.intercept.BrandInWhitelistHandler;
import com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler;
import com.transsion.ad.monopoly.intercept.InDenyBrandHandler;
import com.transsion.ad.monopoly.intercept.InDenyModelHandler;
import com.transsion.ad.monopoly.intercept.ModelInWhitelistHandler;
import com.transsion.ad.monopoly.intercept.SceneInWhitelistHandler;
import com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler;
import com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler;
import com.transsion.ad.monopoly.intercept.ValidTimeHandler;
import com.transsion.ad.monopoly.intercept.ValidTimesHandler;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.intercept.a$a;
import com.transsion.ad.monopoly.intercept.b;
import com.transsion.ad.monopoly.intercept.f;
import com.transsion.ad.monopoly.intercept.g;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;

public final class AdPlanIntercept {
    public static final AdPlanIntercept a;
    private static final Lazy b;

    static {
        Object object = new AdPlanIntercept();
        a = object;
        object = new b();
        b = LazyKt.b((Function0)object);
    }

    private AdPlanIntercept() {
    }

    public static /* synthetic */ a a() {
        return AdPlanIntercept.c();
    }

    private final a b() {
        return (a)b.getValue();
    }

    private static final a c() {
        Object object = new a$a();
        a a9 = new ShowOnNetworkStateHandler();
        object = ((a$a)object).a(a9);
        a9 = new SceneInWhitelistHandler();
        object = ((a$a)object).a(a9);
        a9 = new CountryInWhitelistHandler();
        object = ((a$a)object).a(a9);
        a9 = new InDenyBrandHandler();
        object = ((a$a)object).a(a9);
        a9 = new BrandInWhitelistHandler();
        object = ((a$a)object).a(a9);
        a9 = new InDenyModelHandler();
        object = ((a$a)object).a(a9);
        a9 = new ModelInWhitelistHandler();
        object = ((a$a)object).a(a9);
        a9 = new ValidTimeHandler();
        object = ((a$a)object).a(a9);
        a9 = new ValidDispatchTimeHandler();
        object = ((a$a)object).a(a9);
        a9 = new ValidTimesHandler();
        object = ((a$a)object).a(a9);
        a9 = new g();
        object = ((a$a)object).a(a9);
        a9 = new f();
        object = ((a$a)object).a(a9);
        a9 = new AdResourceDownloadedHandler();
        if ((object = ((a$a)object).a(a9).b()) != null) {
            return object;
        }
        object = new IllegalStateException("AdPlanIntercept: handler chain build failed");
        throw object;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object d(String var1_1, MbAdDbPlans var2_3, Map var3_4, Continuation var4_5) {
        block11: {
            block10: {
                var5_6 = var4_5 instanceof AdPlanIntercept$isHit$1;
                if (!var5_6) ** GOTO lbl-1000
                var6_7 = var4_5;
                var6_7 = (AdPlanIntercept$isHit$1)var4_5;
                var7_8 = var6_7.label;
                var8_9 = -1 << -1;
                var9_10 = var7_8 & var8_9;
                if (var9_10 != 0) {
                    var6_7.label = var7_8 -= var8_9;
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = new AdPlanIntercept$isHit$1(this, (Continuation)var4_5);
                }
                var4_5 = var6_7.result;
                var10_11 = IntrinsicsKt.f();
                var8_9 = var6_7.label;
                var9_10 = 1;
                if (var8_9 != 0) {
                    if (var8_9 != var9_10) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    try {
                        ResultKt.b(var4_5);
                        break block10;
                    }
                    finally {
                        break block11;
                    }
                }
                ResultKt.b(var4_5);
                try {
                    var4_5 = Result.Companion;
                    var4_5 = this.b();
                    var6_7.label = var9_10;
                    var4_5 = var4_5.b((String)var1_1, (MbAdDbPlans)var2_3, var3_4, var6_7);
                    if (var4_5 != var10_11) break block10;
                    return var10_11;
                }
                catch (Throwable var1_2) {}
            }
            var4_5 = (AdPlansHitResponse)var4_5;
            return Result.constructor-impl(var4_5);
        }
        var2_3 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var2_3 = Result.exceptionOrNull-impl(var1_1);
        if (var2_3 == null) {
            return var1_1;
        }
        var3_4 = null;
        var2_3 = var2_3.getMessage();
        return new AdPlansHitResponse(false, (String)var2_3);
    }
}

