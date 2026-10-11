package com.transsion.ad.bidding.icon;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.tracking.TrackingKey;
import com.hisavana.mediation.ad.TNativeAd;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.scene.d;
import com.transsion.ad.strategy.b;
import di.a;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ri.c;

/* compiled from: source */
public final class BiddingIconAdManager extends a {

    /* renamed from: s  reason: collision with root package name */
    public static final Companion f51295s = new Companion((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private List f51296d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private List f51297e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private List f51298f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private String f51299g;

    /* renamed from: h  reason: collision with root package name */
    private a f51300h;

    /* renamed from: i  reason: collision with root package name */
    private int f51301i;

    /* renamed from: j  reason: collision with root package name */
    private AtomicBoolean f51302j = new AtomicBoolean(false);

    /* renamed from: k  reason: collision with root package name */
    private AdPlans f51303k;

    /* renamed from: l  reason: collision with root package name */
    private AdPlans f51304l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f51305m = LazyKt.b(new b());

    /* renamed from: n  reason: collision with root package name */
    private final Runnable f51306n = new c(this);

    /* renamed from: o  reason: collision with root package name */
    private BiddingHiSavanaIconAdManager f51307o;

    /* renamed from: p  reason: collision with root package name */
    private f f51308p;

    /* renamed from: q  reason: collision with root package name */
    private final Set f51309q = new LinkedHashSet();

    /* renamed from: r  reason: collision with root package name */
    private String f51310r = "";

    /* compiled from: source */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(Companion companion, String str, Map map, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                map = null;
            }
            companion.a(str, map);
        }

        public final void a(String str, Map map) {
            Intrinsics.h(str, "sceneId");
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new BiddingIconAdManager$Companion$preLoadAd$1(str, map, (Continuation<? super BiddingIconAdManager$Companion$preLoadAd$1>) null), 3, (Object) null);
        }

        private Companion() {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x006b A[Catch:{ all -> 0x0034 }, LOOP:0: B:23:0x0065->B:25:0x006b, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0083 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0086 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e1 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00e5 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00ee A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f7 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00fe A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0103 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x010a A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x010f A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0116 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x011d A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0177 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0187 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x018e A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x019a A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01ac A[Catch:{ all -> 0x0034 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void F(java.lang.String r28) {
        /*
            r27 = this;
            r1 = r27
            android.os.Handler r0 = r27.L()
            r2 = 0
            r0.removeCallbacksAndMessages(r2)
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.f51302j
            boolean r0 = r0.get()
            if (r0 != 0) goto L_0x0013
            return
        L_0x0013:
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.f51302j
            r3 = 0
            r0.set(r3)
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0034 }
            boolean r0 = r27.Q()     // Catch:{ all -> 0x0034 }
            java.util.List r0 = r1.G(r0)     // Catch:{ all -> 0x0034 }
            java.lang.Object r3 = kotlin.collections.CollectionsKt.k0(r0)     // Catch:{ all -> 0x0034 }
            com.transsion.ad.bidding.icon.BiddingWrapperIconBean r3 = (com.transsion.ad.bidding.icon.BiddingWrapperIconBean) r3     // Catch:{ all -> 0x0034 }
            if (r3 == 0) goto L_0x0037
            int r4 = r3.getType()     // Catch:{ all -> 0x0034 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0034 }
            goto L_0x0038
        L_0x0034:
            r0 = move-exception
            goto L_0x01c4
        L_0x0037:
            r4 = r2
        L_0x0038:
            if (r4 != 0) goto L_0x003b
            goto L_0x0045
        L_0x003b:
            int r5 = r4.intValue()     // Catch:{ all -> 0x0034 }
            r6 = 2
            if (r5 != r6) goto L_0x0045
            com.transsion.ad.monopoly.model.AdPlans r4 = r1.f51303k     // Catch:{ all -> 0x0034 }
            goto L_0x0053
        L_0x0045:
            if (r4 != 0) goto L_0x0048
            goto L_0x0052
        L_0x0048:
            int r4 = r4.intValue()     // Catch:{ all -> 0x0034 }
            r5 = 1
            if (r4 != r5) goto L_0x0052
            com.transsion.ad.monopoly.model.AdPlans r4 = r1.f51304l     // Catch:{ all -> 0x0034 }
            goto L_0x0053
        L_0x0052:
            r4 = r2
        L_0x0053:
            r5 = r0
            java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch:{ all -> 0x0034 }
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x0034 }
            r7 = 10
            int r7 = kotlin.collections.CollectionsKt.v(r5, r7)     // Catch:{ all -> 0x0034 }
            r6.<init>(r7)     // Catch:{ all -> 0x0034 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x0034 }
        L_0x0065:
            boolean r7 = r5.hasNext()     // Catch:{ all -> 0x0034 }
            if (r7 == 0) goto L_0x007d
            java.lang.Object r7 = r5.next()     // Catch:{ all -> 0x0034 }
            com.transsion.ad.bidding.icon.BiddingWrapperIconBean r7 = (com.transsion.ad.bidding.icon.BiddingWrapperIconBean) r7     // Catch:{ all -> 0x0034 }
            double r7 = r7.getEcpm()     // Catch:{ all -> 0x0034 }
            java.lang.Double r7 = java.lang.Double.valueOf(r7)     // Catch:{ all -> 0x0034 }
            r6.add(r7)     // Catch:{ all -> 0x0034 }
            goto L_0x0065
        L_0x007d:
            boolean r5 = r0.isEmpty()     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x0086
            java.lang.String r5 = "竞价失败 --> 无广告数据"
            goto L_0x00cb
        L_0x0086:
            if (r3 == 0) goto L_0x0091
            double r7 = r3.getEcpm()     // Catch:{ all -> 0x0034 }
            java.lang.Double r5 = java.lang.Double.valueOf(r7)     // Catch:{ all -> 0x0034 }
            goto L_0x0092
        L_0x0091:
            r5 = r2
        L_0x0092:
            if (r4 == 0) goto L_0x0099
            java.lang.String r7 = r4.getId()     // Catch:{ all -> 0x0034 }
            goto L_0x009a
        L_0x0099:
            r7 = r2
        L_0x009a:
            if (r4 == 0) goto L_0x00a1
            java.lang.String r8 = r4.getName()     // Catch:{ all -> 0x0034 }
            goto L_0x00a2
        L_0x00a1:
            r8 = r2
        L_0x00a2:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r9.<init>()     // Catch:{ all -> 0x0034 }
            java.lang.String r10 = "竞价成功 --> ecpmList = "
            r9.append(r10)     // Catch:{ all -> 0x0034 }
            r9.append(r6)     // Catch:{ all -> 0x0034 }
            java.lang.String r10 = " --> max item: ecpm = "
            r9.append(r10)     // Catch:{ all -> 0x0034 }
            r9.append(r5)     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = ", plans.id = "
            r9.append(r5)     // Catch:{ all -> 0x0034 }
            r9.append(r7)     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = ", plans.name = "
            r9.append(r5)     // Catch:{ all -> 0x0034 }
            r9.append(r8)     // Catch:{ all -> 0x0034 }
            java.lang.String r5 = r9.toString()     // Catch:{ all -> 0x0034 }
        L_0x00cb:
            ri.c r7 = ri.c.f63032a     // Catch:{ all -> 0x0034 }
            java.lang.String r8 = r27.O()     // Catch:{ all -> 0x0034 }
            java.lang.String r9 = r27.getSceneId()     // Catch:{ all -> 0x0034 }
            java.lang.String r20 = ""
            if (r9 != 0) goto L_0x00db
            r9 = r20
        L_0x00db:
            boolean r10 = r0.isEmpty()     // Catch:{ all -> 0x0034 }
            if (r10 == 0) goto L_0x00e5
            com.transsion.ad.report.BiddingStateEnum r10 = com.transsion.ad.report.BiddingStateEnum.BIDDING_REPORT_BIDDING_FAIL     // Catch:{ all -> 0x0034 }
        L_0x00e3:
            r12 = r10
            goto L_0x00e8
        L_0x00e5:
            com.transsion.ad.report.BiddingStateEnum r10 = com.transsion.ad.report.BiddingStateEnum.BIDDING_REPORT_BIDDING_SUCCESS     // Catch:{ all -> 0x0034 }
            goto L_0x00e3
        L_0x00e8:
            java.lang.String r14 = r6.toString()     // Catch:{ all -> 0x0034 }
            if (r3 == 0) goto L_0x00f7
            double r10 = r3.getEcpm()     // Catch:{ all -> 0x0034 }
            java.lang.Double r3 = java.lang.Double.valueOf(r10)     // Catch:{ all -> 0x0034 }
            goto L_0x00f8
        L_0x00f7:
            r3 = r2
        L_0x00f8:
            java.lang.String r15 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x0103
            java.lang.String r3 = r4.getId()     // Catch:{ all -> 0x0034 }
            goto L_0x0104
        L_0x0103:
            r3 = r2
        L_0x0104:
            java.lang.String r16 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x010f
            java.lang.String r3 = r4.getName()     // Catch:{ all -> 0x0034 }
            goto L_0x0110
        L_0x010f:
            r3 = r2
        L_0x0110:
            java.lang.String r17 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x011d
            java.lang.String r3 = r4.getAdSource()     // Catch:{ all -> 0x0034 }
            r19 = r3
            goto L_0x011f
        L_0x011d:
            r19 = r2
        L_0x011f:
            r3 = 106(0x6a, float:1.49E-43)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0034 }
            java.lang.String r18 = ""
            r11 = 6
            r13 = r5
            r7.e(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0034 }
            oi.a r21 = oi.a.f62864a     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = r27.getClassTag()     // Catch:{ all -> 0x0034 }
            java.lang.String r4 = r27.getSceneId()     // Catch:{ all -> 0x0034 }
            int r6 = r1.f51301i     // Catch:{ all -> 0x0034 }
            int r7 = r0.size()     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r8.<init>()     // Catch:{ all -> 0x0034 }
            r8.append(r3)     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = " --> sceneId = "
            r8.append(r3)     // Catch:{ all -> 0x0034 }
            r8.append(r4)     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = " --> onBiddingLoad() --> "
            r8.append(r3)     // Catch:{ all -> 0x0034 }
            r8.append(r5)     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = " --> targetNum = "
            r8.append(r3)     // Catch:{ all -> 0x0034 }
            r8.append(r6)     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = " --> data.size = "
            r8.append(r3)     // Catch:{ all -> 0x0034 }
            r8.append(r7)     // Catch:{ all -> 0x0034 }
            java.lang.String r22 = r8.toString()     // Catch:{ all -> 0x0034 }
            r25 = 2
            r26 = 0
            r23 = 0
            r24 = 0
            oi.a.i(r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x0034 }
            int r3 = r1.f51301i     // Catch:{ all -> 0x0034 }
            if (r3 <= 0) goto L_0x0183
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ all -> 0x0034 }
            java.util.List r0 = kotlin.collections.CollectionsKt.K0(r0, r3)     // Catch:{ all -> 0x0034 }
            java.util.Collection r0 = (java.util.Collection) r0     // Catch:{ all -> 0x0034 }
            java.util.List r0 = kotlin.collections.CollectionsKt.U0(r0)     // Catch:{ all -> 0x0034 }
        L_0x0183:
            java.util.List r3 = r1.f51298f     // Catch:{ all -> 0x0034 }
            if (r3 == 0) goto L_0x018a
            r3.clear()     // Catch:{ all -> 0x0034 }
        L_0x018a:
            java.util.List r3 = r1.f51298f     // Catch:{ all -> 0x0034 }
            if (r3 == 0) goto L_0x0194
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4     // Catch:{ all -> 0x0034 }
            r3.addAll(r4)     // Catch:{ all -> 0x0034 }
        L_0x0194:
            boolean r3 = r0.isEmpty()     // Catch:{ all -> 0x0034 }
            if (r3 == 0) goto L_0x01ac
            di.a r0 = r1.f51300h     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x01c0
            com.hisavana.common.bean.TAdErrorCode r2 = new com.hisavana.common.bean.TAdErrorCode     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = "values is empty"
            r4 = -1
            r2.<init>(r4, r3)     // Catch:{ all -> 0x0034 }
            r0.i(r2)     // Catch:{ all -> 0x0034 }
            kotlin.Unit r2 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0034 }
            goto L_0x01c0
        L_0x01ac:
            di.a r2 = r1.f51300h     // Catch:{ all -> 0x0034 }
            if (r2 == 0) goto L_0x01b3
            r2.w(r0)     // Catch:{ all -> 0x0034 }
        L_0x01b3:
            com.transsion.ad.scene.AdSceneDisplayLimitManager r0 = com.transsion.ad.scene.AdSceneDisplayLimitManager.f51557a     // Catch:{ all -> 0x0034 }
            java.lang.String r2 = r1.f51299g     // Catch:{ all -> 0x0034 }
            if (r2 != 0) goto L_0x01bb
            r2 = r20
        L_0x01bb:
            r0.b(r2)     // Catch:{ all -> 0x0034 }
            kotlin.Unit r2 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0034 }
        L_0x01c0:
            kotlin.Result.m1constructorimpl(r2)     // Catch:{ all -> 0x0034 }
            goto L_0x01cd
        L_0x01c4:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            kotlin.Result.m1constructorimpl(r0)
        L_0x01cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.icon.BiddingIconAdManager.F(java.lang.String):void");
    }

    private final List G(boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (TAdNativeInfo J : this.f51296d) {
            arrayList.add(J(J));
        }
        for (RecommendInfo N : this.f51297e) {
            arrayList.add(N(N));
        }
        CollectionsKt.A(arrayList, new BiddingIconAdManager$combineAndRetrieveData$$inlined$thenBy$1(new BiddingIconAdManager$combineAndRetrieveData$$inlined$compareByDescending$1(), z10));
        this.f51296d.clear();
        this.f51297e.clear();
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final void H(BiddingIconAdManager biddingIconAdManager) {
        biddingIconAdManager.F("竞价时间到");
    }

    private final BiddingWrapperIconBean J(TAdNativeInfo tAdNativeInfo) {
        return new BiddingWrapperIconBean(2, (RecommendInfo) null, tAdNativeInfo, tAdNativeInfo.getEcpmPrice(), false, 16, (DefaultConstructorMarker) null);
    }

    private final Handler L() {
        return (Handler) this.f51305m.getValue();
    }

    private final BiddingWrapperIconBean N(RecommendInfo recommendInfo) {
        double d11;
        Double bidEcpmCent;
        AdPlans adPlans = this.f51304l;
        if (adPlans == null || (bidEcpmCent = adPlans.getBidEcpmCent()) == null) {
            d11 = 0.0d;
        } else {
            d11 = bidEcpmCent.doubleValue();
        }
        return new BiddingWrapperIconBean(1, recommendInfo, (TAdNativeInfo) null, d11, false, 16, (DefaultConstructorMarker) null);
    }

    private final String O() {
        return this.f51310r;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object P(java.lang.String r18, boolean r19, java.util.List r20, kotlin.coroutines.Continuation r21) {
        /*
            r17 = this;
            r1 = r17
            r4 = r18
            r0 = r21
            java.lang.String r2 = "Collection contains no element matching the predicate."
            boolean r3 = r0 instanceof com.transsion.ad.bidding.icon.BiddingIconAdManager$innerLoadAd$1
            if (r3 == 0) goto L_0x001c
            r3 = r0
            com.transsion.ad.bidding.icon.BiddingIconAdManager$innerLoadAd$1 r3 = (com.transsion.ad.bidding.icon.BiddingIconAdManager$innerLoadAd$1) r3
            int r5 = r3.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001c
            int r5 = r5 - r6
            r3.label = r5
        L_0x001a:
            r6 = r3
            goto L_0x0022
        L_0x001c:
            com.transsion.ad.bidding.icon.BiddingIconAdManager$innerLoadAd$1 r3 = new com.transsion.ad.bidding.icon.BiddingIconAdManager$innerLoadAd$1
            r3.<init>(r1, r0)
            goto L_0x001a
        L_0x0022:
            java.lang.Object r0 = r6.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r3 = r6.label
            r5 = 1
            if (r3 == 0) goto L_0x003e
            if (r3 != r5) goto L_0x0036
            int r2 = r6.I$0
            kotlin.ResultKt.b(r0)
            goto L_0x0198
        L_0x0036:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x003e:
            kotlin.ResultKt.b(r0)
            com.transsion.ad.scene.a r0 = com.transsion.ad.scene.a.f51559a
            r3 = 2
            int r10 = r0.b(r4, r3)
            oi.a r11 = oi.a.f62864a
            java.lang.String r0 = r17.getClassTag()
            java.lang.String r7 = r17.getSceneId()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r0)
            java.lang.String r15 = " --> sceneId = "
            r8.append(r15)
            r8.append(r7)
            java.lang.String r0 = " --> loadAd() --> 开始加载广告 --> biddingTime = "
            r8.append(r0)
            r8.append(r10)
            java.lang.String r12 = r8.toString()
            r0 = 2
            r16 = 0
            r13 = 0
            r14 = 0
            r7 = r15
            r15 = r0
            oi.a.i(r11, r12, r13, r14, r15, r16)
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x00a6 }
            r0 = r20
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ all -> 0x00a6 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x00a6 }
        L_0x0082:
            boolean r8 = r0.hasNext()     // Catch:{ all -> 0x00a6 }
            if (r8 == 0) goto L_0x00a8
            java.lang.Object r8 = r0.next()     // Catch:{ all -> 0x00a6 }
            r11 = r8
            com.transsion.ad.monopoly.model.AdPlans r11 = (com.transsion.ad.monopoly.model.AdPlans) r11     // Catch:{ all -> 0x00a6 }
            java.lang.String r11 = r11.getAdSource()     // Catch:{ all -> 0x00a6 }
            com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum r12 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_HI     // Catch:{ all -> 0x00a6 }
            java.lang.String r12 = r12.getValue()     // Catch:{ all -> 0x00a6 }
            boolean r11 = kotlin.jvm.internal.Intrinsics.c(r11, r12)     // Catch:{ all -> 0x00a6 }
            if (r11 == 0) goto L_0x0082
            com.transsion.ad.monopoly.model.AdPlans r8 = (com.transsion.ad.monopoly.model.AdPlans) r8     // Catch:{ all -> 0x00a6 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r8)     // Catch:{ all -> 0x00a6 }
            goto L_0x00b8
        L_0x00a6:
            r0 = move-exception
            goto L_0x00ae
        L_0x00a8:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException     // Catch:{ all -> 0x00a6 }
            r0.<init>(r2)     // Catch:{ all -> 0x00a6 }
            throw r0     // Catch:{ all -> 0x00a6 }
        L_0x00ae:
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x00b8:
            boolean r8 = kotlin.Result.m7isFailureimpl(r0)
            r11 = 0
            if (r8 == 0) goto L_0x00c0
            r0 = r11
        L_0x00c0:
            com.transsion.ad.monopoly.model.AdPlans r0 = (com.transsion.ad.monopoly.model.AdPlans) r0
            r1.f51303k = r0
            r8 = 5
            r12 = 0
            if (r0 == 0) goto L_0x00f4
            com.transsion.ad.scene.c r0 = com.transsion.ad.scene.c.f51561a
            boolean r0 = com.transsion.ad.scene.c.b(r0, r4, r12, r3, r11)
            if (r0 != 0) goto L_0x00f4
            com.transsion.ad.bidding.icon.BiddingHiSavanaIconAdManager r0 = r1.f51307o
            if (r0 != 0) goto L_0x00e5
            com.transsion.ad.bidding.icon.BiddingHiSavanaIconAdManager r0 = new com.transsion.ad.bidding.icon.BiddingHiSavanaIconAdManager
            r0.<init>()
            r1.f51307o = r0
            r0.g(r4)
            com.transsion.ad.bidding.icon.BiddingHiSavanaIconAdManager r0 = r1.f51307o
            if (r0 == 0) goto L_0x00e5
            r0.f(r1)
        L_0x00e5:
            com.transsion.ad.bidding.icon.BiddingHiSavanaIconAdManager r0 = r1.f51307o
            if (r0 == 0) goto L_0x00ec
            r0.e()
        L_0x00ec:
            com.transsion.ad.bidding.icon.BiddingHiSavanaIconAdManager r0 = r1.f51307o
            if (r0 == 0) goto L_0x0118
            r0.c(r4)
            goto L_0x0118
        L_0x00f4:
            oi.a r0 = oi.a.f62864a
            java.lang.String r13 = r17.getClassTag()
            java.lang.String r14 = r17.getSceneId()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r13)
            r15.append(r7)
            r15.append(r14)
            java.lang.String r13 = " --> innerLoadAd() --> 程序化广告无计划或场景关闭"
            r15.append(r13)
            java.lang.String r13 = r15.toString()
            r0.h(r13, r8, r12)
        L_0x0118:
            r0 = r20
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ all -> 0x0144 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0144 }
        L_0x0120:
            boolean r13 = r0.hasNext()     // Catch:{ all -> 0x0144 }
            if (r13 == 0) goto L_0x0146
            java.lang.Object r13 = r0.next()     // Catch:{ all -> 0x0144 }
            r14 = r13
            com.transsion.ad.monopoly.model.AdPlans r14 = (com.transsion.ad.monopoly.model.AdPlans) r14     // Catch:{ all -> 0x0144 }
            java.lang.String r14 = r14.getAdSource()     // Catch:{ all -> 0x0144 }
            com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum r15 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_ICON     // Catch:{ all -> 0x0144 }
            java.lang.String r15 = r15.getValue()     // Catch:{ all -> 0x0144 }
            boolean r14 = kotlin.jvm.internal.Intrinsics.c(r14, r15)     // Catch:{ all -> 0x0144 }
            if (r14 == 0) goto L_0x0120
            com.transsion.ad.monopoly.model.AdPlans r13 = (com.transsion.ad.monopoly.model.AdPlans) r13     // Catch:{ all -> 0x0144 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r13)     // Catch:{ all -> 0x0144 }
            goto L_0x0156
        L_0x0144:
            r0 = move-exception
            goto L_0x014c
        L_0x0146:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException     // Catch:{ all -> 0x0144 }
            r0.<init>(r2)     // Catch:{ all -> 0x0144 }
            throw r0     // Catch:{ all -> 0x0144 }
        L_0x014c:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x0156:
            boolean r2 = kotlin.Result.m7isFailureimpl(r0)
            if (r2 == 0) goto L_0x015d
            r0 = r11
        L_0x015d:
            com.transsion.ad.monopoly.model.AdPlans r0 = (com.transsion.ad.monopoly.model.AdPlans) r0
            r1.f51304l = r0
            if (r0 == 0) goto L_0x019a
            com.transsion.ad.scene.c r0 = com.transsion.ad.scene.c.f51561a
            boolean r0 = com.transsion.ad.scene.c.d(r0, r4, r12, r3, r11)
            if (r0 != 0) goto L_0x019a
            com.transsion.ad.bidding.icon.f r0 = r1.f51308p
            if (r0 != 0) goto L_0x0182
            com.transsion.ad.bidding.icon.f r0 = new com.transsion.ad.bidding.icon.f
            r0.<init>()
            r1.f51308p = r0
            r0.C(r1)
            com.transsion.ad.bidding.icon.f r0 = r1.f51308p
            if (r0 == 0) goto L_0x0182
            r2 = r19
            r0.B(r2)
        L_0x0182:
            com.transsion.ad.bidding.icon.f r2 = r1.f51308p
            if (r2 == 0) goto L_0x01be
            r6.I$0 = r10
            r6.label = r5
            r3 = 0
            r5 = 0
            r7 = 5
            r8 = 0
            r4 = r18
            java.lang.Object r0 = com.transsion.ad.bidding.icon.f.A(r2, r3, r4, r5, r6, r7, r8)
            if (r0 != r9) goto L_0x0197
            return r9
        L_0x0197:
            r2 = r10
        L_0x0198:
            r10 = r2
            goto L_0x01be
        L_0x019a:
            oi.a r0 = oi.a.f62864a
            java.lang.String r2 = r17.getClassTag()
            java.lang.String r3 = r17.getSceneId()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r7)
            r4.append(r3)
            java.lang.String r2 = " --> innerLoadAd() --> 包断广告无计划或场景关闭"
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r0.h(r2, r8, r12)
        L_0x01be:
            android.os.Handler r0 = r17.L()
            java.lang.Runnable r2 = r1.f51306n
            long r3 = (long) r10
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r0.postDelayed(r2, r3)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.icon.BiddingIconAdManager.P(java.lang.String, boolean, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean Q() {
        String str;
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b(getSceneId());
        if (b11 == null || (jsonElement = b11.get(TrackingKey.PRIORITY)) == null || (str = jsonElement.getAsString()) == null) {
            str = "hi";
        }
        return TextUtils.equals(str, "hi");
    }

    public static /* synthetic */ Object S(BiddingIconAdManager biddingIconAdManager, String str, boolean z10, int i11, a aVar, Map map, Continuation continuation, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            map = null;
        }
        return biddingIconAdManager.R(str, z10, i11, aVar, map, continuation);
    }

    /* access modifiers changed from: private */
    public static final Handler T() {
        return new Handler(Looper.getMainLooper());
    }

    /* access modifiers changed from: private */
    public final void U(a aVar, String str) {
        oi.a.i(oi.a.f62864a, str, 6, false, 4, (Object) null);
        if (aVar != null) {
            aVar.i(new TAdErrorCode(1101, str));
        }
    }

    /* access modifiers changed from: private */
    public static final void V(BiddingIconAdManager biddingIconAdManager) {
        biddingIconAdManager.F("数据都回来了 --> onHiIconAdReady");
    }

    /* access modifiers changed from: private */
    public static final void W(BiddingIconAdManager biddingIconAdManager) {
        biddingIconAdManager.F("数据都回来了 --> onPSDistributionReady");
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = BiddingIconAdManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void E(BiddingWrapperIconView biddingWrapperIconView) {
        Intrinsics.h(biddingWrapperIconView, "iconView");
        this.f51309q.add(biddingWrapperIconView);
    }

    public final void I() {
        L().removeCallbacksAndMessages((Object) null);
        this.f51300h = null;
        this.f51296d.clear();
        this.f51297e.clear();
        f fVar = this.f51308p;
        if (fVar != null) {
            fVar.x();
        }
        for (BiddingWrapperIconView destroy : this.f51309q) {
            destroy.destroy();
        }
        List list = this.f51298f;
        if (list != null) {
            list.clear();
        }
        BiddingHiSavanaIconAdManager biddingHiSavanaIconAdManager = this.f51307o;
        if (biddingHiSavanaIconAdManager != null) {
            biddingHiSavanaIconAdManager.b();
        }
        oi.a aVar = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId = getSceneId();
        oi.a.i(aVar, classTag + " --> sceneId = " + sceneId + " --> destroy() --> 资源回收", 0, false, 2, (Object) null);
    }

    public final TNativeAd M() {
        BiddingHiSavanaIconAdManager biddingHiSavanaIconAdManager = this.f51307o;
        if (biddingHiSavanaIconAdManager != null) {
            return biddingHiSavanaIconAdManager.d();
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object R(java.lang.String r21, boolean r22, int r23, di.a r24, java.util.Map r25, kotlin.coroutines.Continuation r26) {
        /*
            r20 = this;
            r7 = r20
            r0 = r21
            r1 = r26
            boolean r2 = r1 instanceof com.transsion.ad.bidding.icon.BiddingIconAdManager$loadIconAd$1
            if (r2 == 0) goto L_0x001a
            r2 = r1
            com.transsion.ad.bidding.icon.BiddingIconAdManager$loadIconAd$1 r2 = (com.transsion.ad.bidding.icon.BiddingIconAdManager$loadIconAd$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x001a
            int r3 = r3 - r4
            r2.label = r3
        L_0x0018:
            r8 = r2
            goto L_0x0020
        L_0x001a:
            com.transsion.ad.bidding.icon.BiddingIconAdManager$loadIconAd$1 r2 = new com.transsion.ad.bidding.icon.BiddingIconAdManager$loadIconAd$1
            r2.<init>(r7, r1)
            goto L_0x0018
        L_0x0020:
            java.lang.Object r1 = r8.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r8.label
            r10 = 2
            r3 = 1
            if (r2 == 0) goto L_0x0057
            if (r2 == r3) goto L_0x003d
            if (r2 != r10) goto L_0x0035
            kotlin.ResultKt.b(r1)
            goto L_0x00e9
        L_0x0035:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003d:
            int r0 = r8.I$0
            boolean r2 = r8.Z$0
            java.lang.Object r4 = r8.L$2
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r5 = r8.L$1
            di.a r5 = (di.a) r5
            java.lang.Object r6 = r8.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.b(r1)
            r18 = r5
            r5 = r2
            r2 = r4
            r4 = r18
            goto L_0x0081
        L_0x0057:
            kotlin.ResultKt.b(r1)
            com.transsion.ad.scene.SceneInterceptManager r1 = com.transsion.ad.scene.SceneInterceptManager.f51558a
            r8.L$0 = r0
            r2 = r24
            r8.L$1 = r2
            r4 = r25
            r8.L$2 = r4
            r5 = r22
            r8.Z$0 = r5
            r6 = r23
            r8.I$0 = r6
            r8.label = r3
            java.lang.Object r1 = r1.a(r0, r8)
            if (r1 != r9) goto L_0x0077
            return r9
        L_0x0077:
            r18 = r6
            r6 = r0
            r0 = r18
            r19 = r4
            r4 = r2
            r2 = r19
        L_0x0081:
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r11 = r1.getFirst()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x009b
            java.lang.Object r0 = r1.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            r7.U(r4, r0)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x009b:
            java.util.concurrent.atomic.AtomicBoolean r1 = r7.f51302j
            boolean r1 = r1.get()
            if (r1 == 0) goto L_0x00a6
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x00a6:
            java.util.concurrent.atomic.AtomicBoolean r1 = r7.f51302j
            r1.set(r3)
            ti.n r1 = ti.n.f63665a
            java.lang.String r1 = r1.b()
            r7.f51310r = r1
            ri.c r11 = ri.c.f63032a
            java.lang.String r12 = r20.O()
            java.lang.String r16 = ""
            java.lang.String r17 = ""
            r14 = 6
            r15 = 102(0x66, float:1.43E-43)
            r13 = r6
            r11.l(r12, r13, r14, r15, r16, r17)
            r7.f51300h = r4
            r7.f51299g = r6
            r7.f51301i = r0
            kotlinx.coroutines.i0 r11 = kotlinx.coroutines.y0.b()
            com.transsion.ad.bidding.icon.BiddingIconAdManager$loadIconAd$2 r12 = new com.transsion.ad.bidding.icon.BiddingIconAdManager$loadIconAd$2
            r13 = 0
            r0 = r12
            r1 = r6
            r3 = r20
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = 0
            r8.L$0 = r0
            r8.L$1 = r0
            r8.L$2 = r0
            r8.label = r10
            java.lang.Object r0 = kotlinx.coroutines.i.g(r11, r12, r8)
            if (r0 != r9) goto L_0x00e9
            return r9
        L_0x00e9:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.icon.BiddingIconAdManager.R(java.lang.String, boolean, int, di.a, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void e(TAdErrorCode tAdErrorCode, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        super.e(tAdErrorCode, biddingIntermediateMaterialBean);
        oi.a aVar = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId = getSceneId();
        if (tAdErrorCode != null) {
            str = tAdErrorCode.getErrorMessage();
        } else {
            str = null;
        }
        oi.a.i(aVar, classTag + " --> sceneId = " + sceneId + " --> onBiddingBuyOutError() --> errorMessage = " + str, 0, false, 6, (Object) null);
    }

    public final String getSceneId() {
        return this.f51299g;
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Integer num;
        String str;
        TAdNativeInfo tAdNativeInfo2 = tAdNativeInfo;
        AdditionalInfo additionalInfo2 = additionalInfo;
        Intrinsics.h(additionalInfo2, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        c cVar = c.f63032a;
        String O = O();
        String sceneId = getSceneId();
        String str2 = null;
        if (tAdNativeInfo2 != null) {
            num = Integer.valueOf(tAdNativeInfo.getAdSource());
        } else {
            num = null;
        }
        AdPlans adPlans = this.f51303k;
        if (adPlans != null) {
            str = adPlans.getAdSource();
        } else {
            str = null;
        }
        c.b(cVar, O, sceneId, "", num, "", 6, false, (Map) null, (RecommendInfo) null, (Double) null, (Long) null, "", str, 1728, (Object) null);
        a aVar = this.f51300h;
        if (aVar != null) {
            aVar.onClick(tAdNativeInfo2, additionalInfo2);
        }
        oi.a aVar2 = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId2 = getSceneId();
        AdPlans adPlans2 = this.f51303k;
        if (adPlans2 != null) {
            str2 = adPlans2.getName();
        }
        oi.a.i(aVar2, classTag + " --> sceneId = " + sceneId2 + " --> onBiddingWrapperAdClick() --> name = " + str2, 0, false, 2, (Object) null);
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        String str;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        a aVar = this.f51300h;
        if (aVar != null) {
            aVar.onLoadFailure(tAdErrorCode, additionalInfo);
        }
        oi.a aVar2 = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId = getSceneId();
        String placementId = additionalInfo.getPlacementId();
        if (tAdErrorCode != null) {
            str = tAdErrorCode.getErrorMessage();
        } else {
            str = null;
        }
        oi.a.i(aVar2, classTag + " --> sceneId = " + sceneId + " --> onLoadFailure() --> placementId = " + placementId + " --> errorMessage = " + str, 0, false, 6, (Object) null);
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        String str;
        String str2;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        c cVar = c.f63032a;
        String O = O();
        String sceneId = getSceneId();
        AdPlans adPlans = this.f51303k;
        if (adPlans == null || (str = adPlans.getId()) == null) {
            str = "";
        }
        String str3 = str;
        AdPlans adPlans2 = this.f51303k;
        String str4 = null;
        if (adPlans2 != null) {
            str2 = adPlans2.getAdSource();
        } else {
            str2 = null;
        }
        c.h(cVar, O, sceneId, str3, 103, "", 6, false, (Map) null, (RecommendInfo) null, (Double) null, (Long) null, (String) null, str2, 3776, (Object) null);
        oi.a aVar = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId2 = getSceneId();
        AdPlans adPlans3 = this.f51303k;
        if (adPlans3 != null) {
            str4 = adPlans3.getName();
        }
        oi.a.i(aVar, classTag + " --> sceneId = " + sceneId2 + " --> onBiddingWrapperAdDisplay() --> name = " + str4, 0, false, 2, (Object) null);
    }

    public void onShowError(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        String str;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShowError(tAdErrorCode, additionalInfo);
        oi.a aVar = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId = getSceneId();
        AdPlans adPlans = this.f51303k;
        String str2 = null;
        if (adPlans != null) {
            str = adPlans.getName();
        } else {
            str = null;
        }
        if (tAdErrorCode != null) {
            str2 = tAdErrorCode.getErrorMessage();
        }
        oi.a.i(aVar, classTag + " --> sceneId = " + sceneId + " --> onIconShowError() --> name = " + str + ", errorMessage = " + str2, 0, false, 2, (Object) null);
    }

    public void q(List list) {
        Intrinsics.h(list, "tAdNativeInfos");
        super.q(list);
        oi.a aVar = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId = getSceneId();
        int size = list.size();
        oi.a.i(aVar, classTag + " --> sceneId = " + sceneId + " --> onIconAdReady() --> tAdNativeInfos.size = " + size, 0, false, 2, (Object) null);
        this.f51296d.clear();
        this.f51296d.addAll(list);
        if (!this.f51297e.isEmpty()) {
            L().post(new d(this));
        }
    }

    public void r(RecommendInfo recommendInfo) {
        String str;
        Double d11;
        super.r(recommendInfo);
        c cVar = c.f63032a;
        String O = O();
        String sceneId = getSceneId();
        AdPlans adPlans = this.f51304l;
        if (adPlans == null || (str = adPlans.getId()) == null) {
            str = "";
        }
        c.b(cVar, O, sceneId, str, 102, "", 6, false, (Map) null, recommendInfo, (Double) null, (Long) null, "", AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue(), 1728, (Object) null);
        String str2 = null;
        b.f51585a.k((AdPlans) null);
        qi.b bVar = qi.b.f62987a;
        String sceneId2 = getSceneId();
        if (sceneId2 == null) {
            sceneId2 = "";
        }
        AdPlans adPlans2 = this.f51304l;
        if (adPlans2 != null) {
            d11 = adPlans2.getBidEcpmCent();
        } else {
            d11 = null;
        }
        RecommendInfo recommendInfo2 = recommendInfo;
        bVar.a(recommendInfo2, true, sceneId2, d11);
        a aVar = this.f51300h;
        if (aVar != null) {
            aVar.r(recommendInfo2);
        }
        oi.a aVar2 = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId3 = getSceneId();
        AdPlans adPlans3 = this.f51304l;
        if (adPlans3 != null) {
            str2 = adPlans3.getName();
        }
        oi.a.i(aVar2, classTag + " --> sceneId = " + sceneId3 + " --> onBiddingWrapperAdClick() --> name = " + str2, 0, false, 2, (Object) null);
    }

    public void t(RecommendInfo recommendInfo) {
        String str;
        String str2;
        Long l11;
        Long l12;
        super.t(recommendInfo);
        c cVar = c.f63032a;
        String O = O();
        String sceneId = getSceneId();
        AdPlans adPlans = this.f51304l;
        if (adPlans == null || (str = adPlans.getId()) == null) {
            str = "";
        }
        AdPlans adPlans2 = this.f51304l;
        String str3 = null;
        if (adPlans2 != null) {
            str2 = adPlans2.getAdSource();
        } else {
            str2 = null;
        }
        c.h(cVar, O, sceneId, str, 102, "", 6, false, (Map) null, recommendInfo, (Double) null, (Long) null, "", str2, 1728, (Object) null);
        List<BiddingWrapperIconBean> list = this.f51298f;
        if (list != null) {
            for (BiddingWrapperIconBean biddingWrapperIconBean : list) {
                RecommendInfo recommendInfo2 = biddingWrapperIconBean.getRecommendInfo();
                if (recommendInfo2 != null) {
                    l11 = Long.valueOf(recommendInfo2.getId());
                } else {
                    l11 = null;
                }
                if (recommendInfo != null) {
                    l12 = Long.valueOf(recommendInfo.getId());
                } else {
                    l12 = null;
                }
                if (Intrinsics.c(l11, l12)) {
                    biddingWrapperIconBean.setDisplay(true);
                }
            }
        }
        oi.a aVar = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId2 = getSceneId();
        AdPlans adPlans3 = this.f51304l;
        if (adPlans3 != null) {
            str3 = adPlans3.getName();
        }
        oi.a.i(aVar, classTag + " --> sceneId = " + sceneId2 + " --> onBiddingWrapperAdDisplay() --> name = " + str3, 0, false, 2, (Object) null);
    }

    public void u(RecommendInfo recommendInfo) {
        String str;
        super.u(recommendInfo);
        oi.a aVar = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId = getSceneId();
        AdPlans adPlans = this.f51304l;
        if (adPlans != null) {
            str = adPlans.getName();
        } else {
            str = null;
        }
        oi.a.i(aVar, classTag + " --> sceneId = " + sceneId + " --> onIconShowError() --> name = " + str, 0, false, 2, (Object) null);
    }

    public void v(List list) {
        Integer num;
        super.v(list);
        oi.a aVar = oi.a.f62864a;
        String classTag = getClassTag();
        String sceneId = getSceneId();
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        oi.a.i(aVar, classTag + " --> onPSDistributionReady() --> mSceneId = " + sceneId + " --> data.size = " + num, 0, false, 2, (Object) null);
        this.f51297e.clear();
        if (list != null) {
            this.f51297e.addAll(list);
        }
        if (!this.f51296d.isEmpty()) {
            L().post(new e(this));
        }
    }

    public final a K() {
        return this;
    }
}
