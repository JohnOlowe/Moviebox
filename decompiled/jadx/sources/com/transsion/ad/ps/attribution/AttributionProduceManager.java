package com.transsion.ad.ps.attribution;

import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.ps.model.RecommendInfo;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class AttributionProduceManager extends BaseAttributionProvider {

    /* renamed from: c  reason: collision with root package name */
    public static final AttributionProduceManager f51538c = new AttributionProduceManager();

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f51539a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.ad.db.pslink.AttributionPoint$AttributionType[] r0 = com.transsion.ad.db.pslink.AttributionPoint.AttributionType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.ad.db.pslink.AttributionPoint$AttributionType r1 = com.transsion.ad.db.pslink.AttributionPoint.AttributionType.DISPLAY     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.ad.db.pslink.AttributionPoint$AttributionType r1 = com.transsion.ad.db.pslink.AttributionPoint.AttributionType.CLICK     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.ad.db.pslink.AttributionPoint$AttributionType r1 = com.transsion.ad.db.pslink.AttributionPoint.AttributionType.GP_CLICK     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f51539a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.attribution.AttributionProduceManager.a.<clinit>():void");
        }
    }

    private AttributionProduceManager() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0056, code lost:
        if (r0 != null) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void k(com.transsion.ad.monopoly.model.AdPlans r4, com.transsion.ad.db.pslink.AttributionPoint.AttributionType r5) {
        /*
            r3 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0009 }
            if (r4 == 0) goto L_0x000b
            java.util.List r4 = r4.getAdMaterialList()     // Catch:{ all -> 0x0009 }
            goto L_0x000c
        L_0x0009:
            r4 = move-exception
            goto L_0x0063
        L_0x000b:
            r4 = 0
        L_0x000c:
            if (r4 == 0) goto L_0x005d
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0     // Catch:{ all -> 0x0009 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0009 }
            r1 = 1
            r0 = r0 ^ r1
            if (r0 != r1) goto L_0x005d
            r0 = 0
            java.lang.Object r4 = r4.get(r0)     // Catch:{ all -> 0x0009 }
            com.transsion.ad.monopoly.model.AdMaterialList r4 = (com.transsion.ad.monopoly.model.AdMaterialList) r4     // Catch:{ all -> 0x0009 }
            com.transsion.ad.ps.model.RecommendInfo r4 = r4.getPsRecommendInfo()     // Catch:{ all -> 0x0009 }
            int[] r0 = com.transsion.ad.ps.attribution.AttributionProduceManager.a.f51539a     // Catch:{ all -> 0x0009 }
            int r2 = r5.ordinal()     // Catch:{ all -> 0x0009 }
            r0 = r0[r2]     // Catch:{ all -> 0x0009 }
            java.lang.String r2 = ""
            if (r0 == r1) goto L_0x0050
            r1 = 2
            if (r0 == r1) goto L_0x0047
            r1 = 3
            if (r0 != r1) goto L_0x0041
            if (r4 == 0) goto L_0x0058
            java.lang.String r0 = r4.getGpAttributionLink()     // Catch:{ all -> 0x0009 }
            if (r0 != 0) goto L_0x003f
            goto L_0x0058
        L_0x003f:
            r2 = r0
            goto L_0x0058
        L_0x0041:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException     // Catch:{ all -> 0x0009 }
            r4.<init>()     // Catch:{ all -> 0x0009 }
            throw r4     // Catch:{ all -> 0x0009 }
        L_0x0047:
            if (r4 == 0) goto L_0x0058
            java.lang.String r0 = r4.getAttributionLink()     // Catch:{ all -> 0x0009 }
            if (r0 != 0) goto L_0x003f
            goto L_0x0058
        L_0x0050:
            if (r4 == 0) goto L_0x0058
            java.lang.String r0 = r4.getShowAttributionLink()     // Catch:{ all -> 0x0009 }
            if (r0 != 0) goto L_0x003f
        L_0x0058:
            com.transsion.ad.ps.attribution.AttributionProduceManager r0 = f51538c     // Catch:{ all -> 0x0009 }
            r0.n(r4, r5, r2)     // Catch:{ all -> 0x0009 }
        L_0x005d:
            kotlin.Unit r4 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0009 }
            kotlin.Result.m1constructorimpl(r4)     // Catch:{ all -> 0x0009 }
            goto L_0x006c
        L_0x0063:
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            kotlin.Result.m1constructorimpl(r4)
        L_0x006c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.attribution.AttributionProduceManager.k(com.transsion.ad.monopoly.model.AdPlans, com.transsion.ad.db.pslink.AttributionPoint$AttributionType):void");
    }

    private final void n(RecommendInfo recommendInfo, AttributionPoint.AttributionType attributionType, String str) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AttributionProduceManager$reportUrl$1(str, recommendInfo, attributionType, (Continuation<? super AttributionProduceManager$reportUrl$1>) null), 3, (Object) null);
    }

    public final void l(AdPlans adPlans, AttributionPoint.AttributionType attributionType) {
        Intrinsics.h(attributionType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.f51524a;
        if (adPlanSourceManager.j(adPlans) || adPlanSourceManager.l(adPlans)) {
            k(adPlans, attributionType);
        }
    }

    public final void m(AdPlans adPlans) {
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.f51524a;
        if (adPlanSourceManager.j(adPlans) || adPlanSourceManager.l(adPlans)) {
            k(adPlans, AttributionPoint.AttributionType.DISPLAY);
        }
    }
}
