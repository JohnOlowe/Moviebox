package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.a;
import kotlin.Lazy;
import kotlin.LazyKt;

/* compiled from: source */
public final class AdPlanIntercept {

    /* renamed from: a  reason: collision with root package name */
    public static final AdPlanIntercept f51484a = new AdPlanIntercept();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f51485b = LazyKt.b(new b());

    private AdPlanIntercept() {
    }

    private final a b() {
        return (a) f51485b.getValue();
    }

    /* access modifiers changed from: private */
    public static final a c() {
        a b11 = new a.C0658a().a(new ShowOnNetworkStateHandler()).a(new SceneInWhitelistHandler()).a(new CountryInWhitelistHandler()).a(new InDenyBrandHandler()).a(new BrandInWhitelistHandler()).a(new InDenyModelHandler()).a(new ModelInWhitelistHandler()).a(new ValidTimeHandler()).a(new ValidDispatchTimeHandler()).a(new ValidTimesHandler()).a(new g()).a(new f()).a(new AdResourceDownloadedHandler()).b();
        if (b11 != null) {
            return b11;
        }
        throw new IllegalStateException("AdPlanIntercept: handler chain build failed");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(java.lang.String r5, com.transsion.ad.db.plan.MbAdDbPlans r6, java.util.Map r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.transsion.ad.monopoly.intercept.AdPlanIntercept$isHit$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsion.ad.monopoly.intercept.AdPlanIntercept$isHit$1 r0 = (com.transsion.ad.monopoly.intercept.AdPlanIntercept$isHit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.intercept.AdPlanIntercept$isHit$1 r0 = new com.transsion.ad.monopoly.intercept.AdPlanIntercept$isHit$1
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0029 }
            goto L_0x0045
        L_0x0029:
            r5 = move-exception
            goto L_0x004c
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch:{ all -> 0x0029 }
            com.transsion.ad.monopoly.intercept.a r8 = r4.b()     // Catch:{ all -> 0x0029 }
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r8 = r8.b(r5, r6, r7, r0)     // Catch:{ all -> 0x0029 }
            if (r8 != r1) goto L_0x0045
            return r1
        L_0x0045:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r8 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r8     // Catch:{ all -> 0x0029 }
            java.lang.Object r5 = kotlin.Result.m1constructorimpl(r8)     // Catch:{ all -> 0x0029 }
            goto L_0x0056
        L_0x004c:
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.a(r5)
            java.lang.Object r5 = kotlin.Result.m1constructorimpl(r5)
        L_0x0056:
            java.lang.Throwable r6 = kotlin.Result.m4exceptionOrNullimpl(r5)
            if (r6 != 0) goto L_0x005d
            goto L_0x0067
        L_0x005d:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r5 = new com.transsion.ad.monopoly.model.AdPlansHitResponse
            r7 = 0
            java.lang.String r6 = r6.getMessage()
            r5.<init>(r7, r6)
        L_0x0067:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.AdPlanIntercept.d(java.lang.String, com.transsion.ad.db.plan.MbAdDbPlans, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
