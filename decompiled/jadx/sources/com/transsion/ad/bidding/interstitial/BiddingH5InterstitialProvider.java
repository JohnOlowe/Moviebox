package com.transsion.ad.bidding.interstitial;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: source */
public final class BiddingH5InterstitialProvider {

    /* renamed from: a  reason: collision with root package name */
    public static final Companion f51322a = new Companion((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0051  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x006f  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0072  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00ac  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00cf  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a(java.lang.String r21, kotlin.coroutines.Continuation r22) {
            /*
                r20 = this;
                r0 = r21
                r1 = r22
                boolean r2 = r1 instanceof com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion$preloadWebview$1
                if (r2 == 0) goto L_0x0019
                r2 = r1
                com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion$preloadWebview$1 r2 = (com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion$preloadWebview$1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L_0x0019
                int r3 = r3 - r4
                r2.label = r3
                r3 = r20
                goto L_0x0020
            L_0x0019:
                com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion$preloadWebview$1 r2 = new com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion$preloadWebview$1
                r3 = r20
                r2.<init>(r3, r1)
            L_0x0020:
                java.lang.Object r1 = r2.result
                java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r4 = r2.label
                r11 = 3
                r5 = 1
                r6 = 2
                r12 = 0
                if (r4 == 0) goto L_0x0051
                if (r4 == r5) goto L_0x0049
                if (r4 == r6) goto L_0x0041
                if (r4 != r11) goto L_0x0039
                kotlin.ResultKt.b(r1)
                goto L_0x0120
            L_0x0039:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0041:
                java.lang.Object r0 = r2.L$0
                java.lang.String r0 = (java.lang.String) r0
                kotlin.ResultKt.b(r1)
                goto L_0x0099
            L_0x0049:
                java.lang.Object r0 = r2.L$0
                java.lang.String r0 = (java.lang.String) r0
                kotlin.ResultKt.b(r1)
                goto L_0x0061
            L_0x0051:
                kotlin.ResultKt.b(r1)
                com.transsion.ad.scene.SceneInterceptManager r1 = com.transsion.ad.scene.SceneInterceptManager.f51558a
                r2.L$0 = r0
                r2.label = r5
                java.lang.Object r1 = r1.a(r0, r2)
                if (r1 != r10) goto L_0x0061
                return r10
            L_0x0061:
                kotlin.Pair r1 = (kotlin.Pair) r1
                java.lang.Object r1 = r1.getFirst()
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L_0x0072
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            L_0x0072:
                com.transsion.ad.scene.c r1 = com.transsion.ad.scene.c.f51561a
                r4 = 0
                boolean r1 = com.transsion.ad.scene.c.b(r1, r0, r4, r6, r12)
                if (r1 == 0) goto L_0x007e
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            L_0x007e:
                com.transsion.ad.monopoly.manager.AdPlansStorageManager r1 = com.transsion.ad.monopoly.manager.AdPlansStorageManager.f51511a
                java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
                r7.<init>()
                com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum[] r8 = new com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum[r4]
                r2.L$0 = r0
                r2.label = r6
                java.lang.String r9 = "H5_PRELOAD"
                r4 = r1
                r5 = r0
                r6 = r7
                r7 = r9
                r9 = r2
                java.lang.Object r1 = r4.h(r5, r6, r7, r8, r9)
                if (r1 != r10) goto L_0x0099
                return r10
            L_0x0099:
                java.util.List r1 = (java.util.List) r1
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r1 = r1.iterator()
            L_0x00a6:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L_0x00c7
                java.lang.Object r5 = r1.next()
                r6 = r5
                com.transsion.ad.monopoly.model.AdPlans r6 = (com.transsion.ad.monopoly.model.AdPlans) r6
                java.lang.String r6 = r6.getAdSource()
                com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum r7 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_H5
                java.lang.String r7 = r7.getValue()
                boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)
                if (r6 == 0) goto L_0x00a6
                r4.add(r5)
                goto L_0x00a6
            L_0x00c7:
                com.transsion.ad.monopoly.plan.AdPlanUtil r1 = com.transsion.ad.monopoly.plan.AdPlanUtil.f51525a
                com.transsion.ad.monopoly.model.AdPlans r4 = r1.b(r4)
                if (r4 == 0) goto L_0x0120
                com.transsion.ad.monopoly.model.AdMaterialList r1 = r1.a(r4)
                if (r1 == 0) goto L_0x00da
                java.lang.String r1 = r1.getH5Link()
                goto L_0x00db
            L_0x00da:
                r1 = r12
            L_0x00db:
                if (r1 != 0) goto L_0x00df
                java.lang.String r1 = ""
            L_0x00df:
                boolean r4 = android.text.TextUtils.isEmpty(r1)
                if (r4 != 0) goto L_0x0120
                com.transsion.ad.monopoly.manager.AdPlansAssetsManager r13 = com.transsion.ad.monopoly.manager.AdPlansAssetsManager.f51507b
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "BiddingH5InterstitialProvider() preloadWebview --> sceneId="
                r4.append(r5)
                r4.append(r0)
                java.lang.String r0 = " ## url = "
                r4.append(r0)
                r4.append(r1)
                java.lang.String r15 = r4.toString()
                r18 = 4
                r19 = 0
                r14 = 6
                r16 = 0
                r17 = 0
                oi.b.a.c(r13, r14, r15, r16, r17, r18, r19)
                kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()
                com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion$preloadWebview$2$1 r4 = new com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion$preloadWebview$2$1
                r4.<init>(r1, r12)
                r2.L$0 = r12
                r2.label = r11
                java.lang.Object r0 = kotlinx.coroutines.i.g(r0, r4, r2)
                if (r0 != r10) goto L_0x0120
                return r10
            L_0x0120:
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider.Companion.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        private Companion() {
        }
    }
}
