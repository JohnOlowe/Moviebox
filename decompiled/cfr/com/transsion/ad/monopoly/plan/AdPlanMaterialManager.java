/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.plan;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.plan.AdPlanMaterialManager$hasPsOffer$1;
import com.transsion.ad.monopoly.plan.AdPlanMaterialManager$hasPsOffer$2;
import com.transsion.ad.monopoly.plan.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import mi.l;

public final class AdPlanMaterialManager {
    public static final AdPlanMaterialManager a;
    private static final Lazy b;

    static {
        Object object = new AdPlanMaterialManager();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
    }

    private AdPlanMaterialManager() {
    }

    public static /* synthetic */ l a() {
        return AdPlanMaterialManager.e();
    }

    public static final /* synthetic */ l b(AdPlanMaterialManager adPlanMaterialManager) {
        return adPlanMaterialManager.c();
    }

    private final l c() {
        return (l)b.getValue();
    }

    private static final l e() {
        MbAdDatabase$n mbAdDatabase$n = MbAdDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return mbAdDatabase$n.b(application).A0();
    }

    /*
     * Unable to fully structure code
     */
    public final Object d(MbAdDbPlans var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof AdPlanMaterialManager$hasPsOffer$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (AdPlanMaterialManager$hasPsOffer$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new AdPlanMaterialManager$hasPsOffer$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl23
        if (var6_6 == var7_7) {
            var1_1 = (Ref$BooleanRef)var4_4.L$0;
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var2_2);
            var2_2 = new Ref$BooleanRef();
            var9_9 = y0.b();
            var10_10 = new AdPlanMaterialManager$hasPsOffer$2((MbAdDbPlans)var1_1, (Ref$BooleanRef)var2_2, null);
            var4_4.L$0 = var2_2;
            var4_4.label = var7_7;
            var1_1 = i.g(var9_9, var10_10, var4_4);
            if (var1_1 == var8_8) {
                return var8_8;
            }
            var1_1 = var2_2;
        }
        return Boxing.a(var1_1.element);
    }
}

