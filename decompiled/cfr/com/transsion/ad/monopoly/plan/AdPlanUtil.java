/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.plan;

import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanUtil$getHighestEcpmAdPlan$$inlined$compareByDescending$1;
import com.transsion.ad.monopoly.plan.AdPlanUtil$getHighestEcpmAdPlan$$inlined$thenBy$1;
import com.transsion.ad.ps.model.RecommendInfo;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;

public final class AdPlanUtil {
    public static final AdPlanUtil a;

    static {
        AdPlanUtil adPlanUtil;
        a = adPlanUtil = new AdPlanUtil();
    }

    private AdPlanUtil() {
    }

    public final AdMaterialList a(AdPlans object) {
        Collection collection;
        Object object2 = null;
        if (object != null && (collection = ((AdPlans)object).getAdMaterialList()) != null) {
            collection = collection;
            boolean bl = collection.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2 && (object = ((AdPlans)object).getAdMaterialList()) != null) {
                object2 = object = CollectionsKt.k0((List)object);
                object2 = (AdMaterialList)object;
            }
        }
        return object2;
    }

    public final AdPlans b(List iterable) {
        boolean bl;
        Object object = iterable;
        object = iterable;
        if (object != null && !(bl = object.isEmpty())) {
            iterable = iterable;
            object = new AdPlanUtil$getHighestEcpmAdPlan$$inlined$compareByDescending$1();
            AdPlanUtil$getHighestEcpmAdPlan$$inlined$thenBy$1 adPlanUtil$getHighestEcpmAdPlan$$inlined$thenBy$1 = new AdPlanUtil$getHighestEcpmAdPlan$$inlined$thenBy$1((Comparator)object);
            return (AdPlans)CollectionsKt.x0(iterable, adPlanUtil$getHighestEcpmAdPlan$$inlined$thenBy$1);
        }
        return null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final RecommendInfo c(AdPlans var1_1) {
        block7: {
            block6: {
                var2_3 = null;
                try {
                    var3_4 = Result.Companion;
                    var3_4 = AdPlanSourceManager.a;
                    var4_5 = var3_4.j((AdPlans)var1_1);
                    if (var4_5 || (var5_6 = var3_4.l((AdPlans)var1_1))) {
                    }
                    ** GOTO lbl-1000
                }
                catch (Throwable var1_2) {
                    break block6;
                }
                var1_1 = var1_1 != null ? var1_1.getAdMaterialList() : null;
                var3_4 = var1_1;
                var3_4 = var1_1;
                if (var3_4 == null || (var5_6 = var3_4.isEmpty())) lbl-1000:
                // 2 sources

                {
                    var1_1 = null;
                } else {
                    var5_6 = false;
                    var3_4 = null;
                    var1_1 = var1_1.get(0);
                    var1_1 = (AdMaterialList)var1_1;
                    var1_1 = var1_1.getPsRecommendInfo();
                }
                var1_1 = Result.constructor-impl(var1_1);
                break block7;
            }
            var3_4 = Result.Companion;
            var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        }
        var3_4 = Result.exceptionOrNull-impl(var1_1);
        if (var3_4 == null) {
            var2_3 = var1_1;
        }
        return (RecommendInfo)var2_3;
    }
}

