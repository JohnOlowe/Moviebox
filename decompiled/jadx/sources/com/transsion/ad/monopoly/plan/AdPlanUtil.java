package com.transsion.ad.monopoly.plan;

import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: source */
public final class AdPlanUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final AdPlanUtil f51525a = new AdPlanUtil();

    private AdPlanUtil() {
    }

    public final AdMaterialList a(AdPlans adPlans) {
        List<AdMaterialList> adMaterialList;
        List<AdMaterialList> adMaterialList2;
        if (adPlans == null || (adMaterialList = adPlans.getAdMaterialList()) == null || !(!adMaterialList.isEmpty()) || (adMaterialList2 = adPlans.getAdMaterialList()) == null) {
            return null;
        }
        return (AdMaterialList) CollectionsKt.k0(adMaterialList2);
    }

    public final AdPlans b(List list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        return (AdPlans) CollectionsKt.x0(list, new AdPlanUtil$getHighestEcpmAdPlan$$inlined$thenBy$1(new AdPlanUtil$getHighestEcpmAdPlan$$inlined$compareByDescending$1()));
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.transsion.ad.ps.model.RecommendInfo c(com.transsion.ad.monopoly.model.AdPlans r4) {
        /*
            r3 = this;
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0014 }
            com.transsion.ad.monopoly.plan.AdPlanSourceManager r1 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.f51524a     // Catch:{ all -> 0x0014 }
            boolean r2 = r1.j(r4)     // Catch:{ all -> 0x0014 }
            if (r2 != 0) goto L_0x0016
            boolean r1 = r1.l(r4)     // Catch:{ all -> 0x0014 }
            if (r1 == 0) goto L_0x0012
            goto L_0x0016
        L_0x0012:
            r4 = r0
            goto L_0x0035
        L_0x0014:
            r4 = move-exception
            goto L_0x003a
        L_0x0016:
            if (r4 == 0) goto L_0x001d
            java.util.List r4 = r4.getAdMaterialList()     // Catch:{ all -> 0x0014 }
            goto L_0x001e
        L_0x001d:
            r4 = r0
        L_0x001e:
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1     // Catch:{ all -> 0x0014 }
            if (r1 == 0) goto L_0x0012
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0014 }
            if (r1 == 0) goto L_0x002a
            goto L_0x0012
        L_0x002a:
            r1 = 0
            java.lang.Object r4 = r4.get(r1)     // Catch:{ all -> 0x0014 }
            com.transsion.ad.monopoly.model.AdMaterialList r4 = (com.transsion.ad.monopoly.model.AdMaterialList) r4     // Catch:{ all -> 0x0014 }
            com.transsion.ad.ps.model.RecommendInfo r4 = r4.getPsRecommendInfo()     // Catch:{ all -> 0x0014 }
        L_0x0035:
            java.lang.Object r4 = kotlin.Result.m1constructorimpl(r4)     // Catch:{ all -> 0x0014 }
            goto L_0x0044
        L_0x003a:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.m1constructorimpl(r4)
        L_0x0044:
            java.lang.Throwable r1 = kotlin.Result.m4exceptionOrNullimpl(r4)
            if (r1 != 0) goto L_0x004b
            r0 = r4
        L_0x004b:
            com.transsion.ad.ps.model.RecommendInfo r0 = (com.transsion.ad.ps.model.RecommendInfo) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.plan.AdPlanUtil.c(com.transsion.ad.monopoly.model.AdPlans):com.transsion.ad.ps.model.RecommendInfo");
    }
}
