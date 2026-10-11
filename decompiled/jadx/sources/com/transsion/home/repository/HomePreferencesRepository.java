package com.transsion.home.repository;

import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesIntervalTime;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ol.b;

/* compiled from: source */
public final class HomePreferencesRepository {

    /* renamed from: c  reason: collision with root package name */
    public static final a f54630c = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    public static final int f54631d = 8;

    /* renamed from: a  reason: collision with root package name */
    private final b f54632a;

    /* renamed from: b  reason: collision with root package name */
    private final mj.a f54633b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public HomePreferencesRepository(b bVar, AppDatabase appDatabase) {
        Intrinsics.h(bVar, OfflineConstantsKt.TRIGGER_API);
        Intrinsics.h(appDatabase, "appDatabase");
        this.f54632a = bVar;
        this.f54633b = appDatabase.r1();
    }

    private final boolean e(long j11, HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, HomePreferencesIntervalTime homePreferencesIntervalTime) {
        long j12;
        long j13;
        boolean z10;
        long j14 = j11;
        if (homePreferencesIntervalTimeDbBean == null) {
            return true;
        }
        long showInterval = homePreferencesIntervalTime.getShowInterval();
        long closeInterval = homePreferencesIntervalTime.getCloseInterval();
        long chooseInterval = homePreferencesIntervalTime.getChooseInterval();
        if (homePreferencesIntervalTimeDbBean.getShowTime() <= 0 || showInterval <= 0) {
            j13 = 0;
            j12 = 0;
        } else {
            long showTime = homePreferencesIntervalTimeDbBean.getShowTime() + (showInterval * ((long) 1000));
            j13 = 0;
            j12 = Math.max(0, showTime);
        }
        if (homePreferencesIntervalTimeDbBean.getCloseTime() > j13 && closeInterval > j13) {
            j12 = Math.max(j12, homePreferencesIntervalTimeDbBean.getCloseTime() + (closeInterval * ((long) 1000)));
        }
        if (homePreferencesIntervalTimeDbBean.getChooseTime() > 0 && chooseInterval > 0) {
            j12 = Math.max(j12, homePreferencesIntervalTimeDbBean.getChooseTime() + (chooseInterval * ((long) 1000)));
        }
        a.C0299a aVar = lg.a.f27369a;
        int i11 = (j14 > j12 ? 1 : (j14 == j12 ? 0 : -1));
        if (i11 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.C0299a.l(aVar, "HomePreferencesRepository", "----canShow:>>>> " + z10 + " <<<<<, id:" + homePreferencesIntervalTimeDbBean.getId() + ",now:" + j14 + ", showTime:" + homePreferencesIntervalTimeDbBean.getShowTime() + ", closeTime:" + homePreferencesIntervalTimeDbBean.getCloseTime() + ", chooseTime:" + homePreferencesIntervalTimeDbBean.getChooseTime(), false, 4, (Object) null);
        if (i11 >= 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final Unit h(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, long j11) {
        Intrinsics.h(homePreferencesIntervalTimeDbBean, "bean");
        homePreferencesIntervalTimeDbBean.setChooseTime(j11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit j(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, long j11) {
        Intrinsics.h(homePreferencesIntervalTimeDbBean, "bean");
        homePreferencesIntervalTimeDbBean.setCloseTime(j11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, long j11) {
        Intrinsics.h(homePreferencesIntervalTimeDbBean, "bean");
        homePreferencesIntervalTimeDbBean.setShowTime(j11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00db A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object n(com.transsion.home.bean.HomePreferencesConfig r41, kotlin.jvm.functions.Function2 r42, kotlin.coroutines.Continuation r43) {
        /*
            r40 = this;
            r0 = r40
            r1 = r43
            boolean r2 = r1 instanceof com.transsion.home.repository.HomePreferencesRepository$updateIntervalRecord$1
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.transsion.home.repository.HomePreferencesRepository$updateIntervalRecord$1 r2 = (com.transsion.home.repository.HomePreferencesRepository$updateIntervalRecord$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            com.transsion.home.repository.HomePreferencesRepository$updateIntervalRecord$1 r2 = new com.transsion.home.repository.HomePreferencesRepository$updateIntervalRecord$1
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r2.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x004c
            if (r4 == r6) goto L_0x0039
            if (r4 != r5) goto L_0x0031
            kotlin.ResultKt.b(r1)
            goto L_0x00dc
        L_0x0031:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0039:
            long r6 = r2.J$0
            java.lang.Object r4 = r2.L$2
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r8 = r2.L$1
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r9 = r2.L$0
            com.transsion.home.bean.HomePreferencesConfig r9 = (com.transsion.home.bean.HomePreferencesConfig) r9
            kotlin.ResultKt.b(r1)
            r11 = r4
            goto L_0x0071
        L_0x004c:
            kotlin.ResultKt.b(r1)
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.String r4 = r41.getLabelId()
            mj.a r1 = r0.f54633b
            r9 = r41
            r2.L$0 = r9
            r10 = r42
            r2.L$1 = r10
            r2.L$2 = r4
            r2.J$0 = r7
            r2.label = r6
            java.lang.Object r1 = r1.b(r4, r2)
            if (r1 != r3) goto L_0x006e
            return r3
        L_0x006e:
            r11 = r4
            r6 = r7
            r8 = r10
        L_0x0071:
            com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean r1 = (com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean) r1
            if (r1 != 0) goto L_0x0099
            com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean r1 = new com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean
            com.transsion.home.bean.HomePreferencesIntervalTime r4 = r9.getIntervalTime()
            long r18 = r4.getShowInterval()
            com.transsion.home.bean.HomePreferencesIntervalTime r4 = r9.getIntervalTime()
            long r20 = r4.getCloseInterval()
            com.transsion.home.bean.HomePreferencesIntervalTime r4 = r9.getIntervalTime()
            long r22 = r4.getChooseInterval()
            r12 = 0
            r14 = 0
            r16 = 0
            r10 = r1
            r10.<init>(r11, r12, r14, r16, r18, r20, r22)
        L_0x0099:
            r24 = r1
            com.transsion.home.bean.HomePreferencesIntervalTime r1 = r9.getIntervalTime()
            long r32 = r1.getShowInterval()
            com.transsion.home.bean.HomePreferencesIntervalTime r1 = r9.getIntervalTime()
            long r34 = r1.getCloseInterval()
            com.transsion.home.bean.HomePreferencesIntervalTime r1 = r9.getIntervalTime()
            long r36 = r1.getChooseInterval()
            r38 = 15
            r39 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r30 = 0
            com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean r1 = com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean.copy$default(r24, r25, r26, r28, r30, r32, r34, r36, r38, r39)
            java.lang.Long r4 = kotlin.coroutines.jvm.internal.Boxing.e(r6)
            r8.invoke(r1, r4)
            mj.a r4 = r0.f54633b
            r6 = 0
            r2.L$0 = r6
            r2.L$1 = r6
            r2.L$2 = r6
            r2.label = r5
            java.lang.Object r1 = r4.a(r1, r2)
            if (r1 != r3) goto L_0x00dc
            return r3
        L_0x00dc:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.repository.HomePreferencesRepository.n(com.transsion.home.bean.HomePreferencesConfig, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0130 A[Catch:{ all -> 0x0046 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0170  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01a9  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01fd  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(java.lang.String r20, kotlin.coroutines.Continuation r21) {
        /*
            r19 = this;
            r1 = r19
            r0 = r21
            boolean r2 = r0 instanceof com.transsion.home.repository.HomePreferencesRepository$loadPreferencesState$1
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.transsion.home.repository.HomePreferencesRepository$loadPreferencesState$1 r2 = (com.transsion.home.repository.HomePreferencesRepository$loadPreferencesState$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            com.transsion.home.repository.HomePreferencesRepository$loadPreferencesState$1 r2 = new com.transsion.home.repository.HomePreferencesRepository$loadPreferencesState$1
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r2.label
            r5 = 2
            java.lang.String r6 = "HomePreferencesRepository"
            r7 = 0
            r8 = 1
            if (r4 == 0) goto L_0x0059
            if (r4 == r8) goto L_0x0051
            if (r4 != r5) goto L_0x0049
            long r9 = r2.J$0
            java.lang.Object r4 = r2.L$3
            com.transsion.home.repository.HomePreferencesRepository r4 = (com.transsion.home.repository.HomePreferencesRepository) r4
            java.lang.Object r7 = r2.L$2
            com.transsion.home.bean.HomePreferencesConfig r7 = (com.transsion.home.bean.HomePreferencesConfig) r7
            java.lang.Object r11 = r2.L$1
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r12 = r2.L$0
            java.util.List r12 = (java.util.List) r12
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x0046 }
            goto L_0x0124
        L_0x0046:
            r0 = move-exception
            goto L_0x0160
        L_0x0049:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0051:
            java.lang.Object r4 = r2.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.b(r0)
            goto L_0x006b
        L_0x0059:
            kotlin.ResultKt.b(r0)
            ol.b r0 = r1.f54632a
            r4 = r20
            r2.L$0 = r4
            r2.label = r8
            java.lang.Object r0 = ol.b.a.a(r0, r7, r2, r8, r7)
            if (r0 != r3) goto L_0x006b
            return r3
        L_0x006b:
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0
            java.lang.Object r0 = r0.getData()
            com.transsion.home.bean.HomePreferencesList r0 = (com.transsion.home.bean.HomePreferencesList) r0
            if (r0 == 0) goto L_0x0079
            java.util.List r7 = r0.getPreferences()
        L_0x0079:
            if (r7 != 0) goto L_0x007f
            java.util.List r7 = kotlin.collections.CollectionsKt.l()
        L_0x007f:
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L_0x00a2
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r2 = "loadPreferencesState config is empty ~"
            r0.i(r6, r2, r8)
            com.transsion.home.bean.HomePreferencesState r0 = new com.transsion.home.bean.HomePreferencesState
            java.util.List r2 = kotlin.collections.CollectionsKt.l()
            java.util.List r3 = kotlin.collections.CollectionsKt.l()
            java.util.List r4 = kotlin.collections.CollectionsKt.l()
            java.util.List r5 = kotlin.collections.CollectionsKt.l()
            r0.<init>(r2, r3, r4, r5)
            return r0
        L_0x00a2:
            lg.a$a r0 = lg.a.f27369a
            int r9 = r7.size()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "loadPreferencesState success "
            r10.append(r11)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r0.c(r6, r9, r8)
            long r9 = java.lang.System.currentTimeMillis()
            if (r4 == 0) goto L_0x00f0
            int r0 = r4.length()
            if (r0 != 0) goto L_0x00c9
            goto L_0x00f0
        L_0x00c9:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x00d4:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L_0x00ef
            java.lang.Object r11 = r7.next()
            r12 = r11
            com.transsion.home.bean.HomePreferencesConfig r12 = (com.transsion.home.bean.HomePreferencesConfig) r12
            java.lang.String r12 = r12.getTabCode()
            boolean r12 = kotlin.text.StringsKt.H(r12, r4, r8)
            if (r12 == 0) goto L_0x00d4
            r0.add(r11)
            goto L_0x00d4
        L_0x00ef:
            r7 = r0
        L_0x00f0:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r7.iterator()
            r12 = r0
            r11 = r4
        L_0x00fb:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x0197
            java.lang.Object r0 = r11.next()
            r7 = r0
            com.transsion.home.bean.HomePreferencesConfig r7 = (com.transsion.home.bean.HomePreferencesConfig) r7
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0046 }
            java.lang.String r0 = r7.getLabelId()     // Catch:{ all -> 0x0046 }
            mj.a r4 = r1.f54633b     // Catch:{ all -> 0x0046 }
            r2.L$0 = r12     // Catch:{ all -> 0x0046 }
            r2.L$1 = r11     // Catch:{ all -> 0x0046 }
            r2.L$2 = r7     // Catch:{ all -> 0x0046 }
            r2.L$3 = r1     // Catch:{ all -> 0x0046 }
            r2.J$0 = r9     // Catch:{ all -> 0x0046 }
            r2.label = r5     // Catch:{ all -> 0x0046 }
            java.lang.Object r0 = r4.b(r0, r2)     // Catch:{ all -> 0x0046 }
            if (r0 != r3) goto L_0x0123
            return r3
        L_0x0123:
            r4 = r1
        L_0x0124:
            com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean r0 = (com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean) r0     // Catch:{ all -> 0x0046 }
            com.transsion.home.bean.HomePreferencesIntervalTime r13 = r7.getIntervalTime()     // Catch:{ all -> 0x0046 }
            boolean r0 = r4.e(r9, r0, r13)     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x0159
            r12.add(r7)     // Catch:{ all -> 0x0046 }
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x0046 }
            java.lang.String r4 = r7.getTabCode()     // Catch:{ all -> 0x0046 }
            java.lang.String r13 = r7.getShowStyle()     // Catch:{ all -> 0x0046 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x0046 }
            r14.<init>()     // Catch:{ all -> 0x0046 }
            java.lang.String r15 = "loadPreferencesState  tabCode:"
            r14.append(r15)     // Catch:{ all -> 0x0046 }
            r14.append(r4)     // Catch:{ all -> 0x0046 }
            java.lang.String r4 = ", showStyle:"
            r14.append(r4)     // Catch:{ all -> 0x0046 }
            r14.append(r13)     // Catch:{ all -> 0x0046 }
            java.lang.String r4 = r14.toString()     // Catch:{ all -> 0x0046 }
            r0.c(r6, r4, r8)     // Catch:{ all -> 0x0046 }
        L_0x0159:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0046 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0046 }
            goto L_0x016a
        L_0x0160:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x016a:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00fb
            lg.a$a r13 = lg.a.f27369a
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r14 = "loadPreferencesState canShow error: "
            r4.append(r14)
            r4.append(r0)
            java.lang.String r15 = r4.toString()
            r17 = 4
            r18 = 0
            java.lang.String r14 = "HomePreferencesRepository"
            r16 = 0
            lg.a.C0299a.l(r13, r14, r15, r16, r17, r18)
            r12.add(r7)
            goto L_0x00fb
        L_0x0197:
            r0 = r12
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r0.iterator()
        L_0x01a3:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x01c4
            java.lang.Object r4 = r3.next()
            r5 = r4
            com.transsion.home.bean.HomePreferencesConfig r5 = (com.transsion.home.bean.HomePreferencesConfig) r5
            java.lang.String r5 = r5.getShowStyle()
            com.transsion.home.bean.HomePreferencesShowStyle r6 = com.transsion.home.bean.HomePreferencesShowStyle.OPT_INSERT
            java.lang.String r6 = r6.getValue()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r6)
            if (r5 == 0) goto L_0x01a3
            r2.add(r4)
            goto L_0x01a3
        L_0x01c4:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r0.iterator()
        L_0x01cd:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x01ee
            java.lang.Object r5 = r4.next()
            r6 = r5
            com.transsion.home.bean.HomePreferencesConfig r6 = (com.transsion.home.bean.HomePreferencesConfig) r6
            java.lang.String r6 = r6.getShowStyle()
            com.transsion.home.bean.HomePreferencesShowStyle r7 = com.transsion.home.bean.HomePreferencesShowStyle.POPUP
            java.lang.String r7 = r7.getValue()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)
            if (r6 == 0) goto L_0x01cd
            r3.add(r5)
            goto L_0x01cd
        L_0x01ee:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x01f7:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x0218
            java.lang.Object r5 = r0.next()
            r6 = r5
            com.transsion.home.bean.HomePreferencesConfig r6 = (com.transsion.home.bean.HomePreferencesConfig) r6
            java.lang.String r6 = r6.getShowStyle()
            com.transsion.home.bean.HomePreferencesShowStyle r7 = com.transsion.home.bean.HomePreferencesShowStyle.ENTER_POP
            java.lang.String r7 = r7.getValue()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)
            if (r6 == 0) goto L_0x01f7
            r4.add(r5)
            goto L_0x01f7
        L_0x0218:
            com.transsion.home.bean.HomePreferencesState r0 = new com.transsion.home.bean.HomePreferencesState
            r0.<init>(r12, r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.repository.HomePreferencesRepository.f(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object g(HomePreferencesConfig homePreferencesConfig, Continuation continuation) {
        Object n11 = n(homePreferencesConfig, new b(), continuation);
        if (n11 == IntrinsicsKt.f()) {
            return n11;
        }
        return Unit.f74408a;
    }

    public final Object i(HomePreferencesConfig homePreferencesConfig, Continuation continuation) {
        Object n11 = n(homePreferencesConfig, new a(), continuation);
        if (n11 == IntrinsicsKt.f()) {
            return n11;
        }
        return Unit.f74408a;
    }

    public final Object k(HomePreferencesConfig homePreferencesConfig, Continuation continuation) {
        Object n11 = n(homePreferencesConfig, new c(), continuation);
        if (n11 == IntrinsicsKt.f()) {
            return n11;
        }
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v9, resolved type: java.util.List} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(java.lang.String r12, java.util.List r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.transsion.home.repository.HomePreferencesRepository$submitPreferences$1
            if (r0 == 0) goto L_0x0014
            r0 = r14
            com.transsion.home.repository.HomePreferencesRepository$submitPreferences$1 r0 = (com.transsion.home.repository.HomePreferencesRepository$submitPreferences$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.home.repository.HomePreferencesRepository$submitPreferences$1 r0 = new com.transsion.home.repository.HomePreferencesRepository$submitPreferences$1
            r0.<init>(r11, r14)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r14 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x003e
            if (r1 != r2) goto L_0x0036
            java.lang.Object r12 = r4.L$1
            r13 = r12
            java.util.List r13 = (java.util.List) r13
            java.lang.Object r12 = r4.L$0
            java.lang.String r12 = (java.lang.String) r12
            kotlin.ResultKt.b(r14)     // Catch:{ all -> 0x0034 }
            goto L_0x007e
        L_0x0034:
            r14 = move-exception
            goto L_0x0085
        L_0x0036:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x003e:
            kotlin.ResultKt.b(r14)
            boolean r14 = r13.isEmpty()
            if (r14 == 0) goto L_0x0065
            lg.a$a r5 = lg.a.f27369a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "submitPreferences skip: empty options, labelId="
            r13.append(r14)
            r13.append(r12)
            java.lang.String r7 = r13.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "HomePreferencesRepository"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        L_0x0065:
            com.transsion.home.bean.HomePreferencesSubmitRequest r3 = new com.transsion.home.bean.HomePreferencesSubmitRequest
            r3.<init>(r12, r13)
            kotlin.Result$Companion r14 = kotlin.Result.Companion     // Catch:{ all -> 0x0034 }
            ol.b r1 = r11.f54632a     // Catch:{ all -> 0x0034 }
            r4.L$0 = r12     // Catch:{ all -> 0x0034 }
            r4.L$1 = r13     // Catch:{ all -> 0x0034 }
            r4.label = r2     // Catch:{ all -> 0x0034 }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r14 = ol.b.a.c(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0034 }
            if (r14 != r0) goto L_0x007e
            return r0
        L_0x007e:
            com.tn.lib.net.bean.BaseDto r14 = (com.tn.lib.net.bean.BaseDto) r14     // Catch:{ all -> 0x0034 }
            java.lang.Object r14 = kotlin.Result.m1constructorimpl(r14)     // Catch:{ all -> 0x0034 }
            goto L_0x008f
        L_0x0085:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r14 = kotlin.ResultKt.a(r14)
            java.lang.Object r14 = kotlin.Result.m1constructorimpl(r14)
        L_0x008f:
            boolean r0 = kotlin.Result.m8isSuccessimpl(r14)
            if (r0 == 0) goto L_0x00bf
            r0 = r14
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0
            lg.a$a r1 = lg.a.f27369a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "submitPreferences success, labelId="
            r0.append(r2)
            r0.append(r12)
            java.lang.String r2 = ", options="
            r0.append(r2)
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            java.lang.String[] r3 = new java.lang.String[]{r13}
            r5 = 4
            r6 = 0
            java.lang.String r2 = "HomePreferencesRepository"
            r4 = 0
            lg.a.C0299a.r(r1, r2, r3, r4, r5, r6)
        L_0x00bf:
            java.lang.Throwable r13 = kotlin.Result.m4exceptionOrNullimpl(r14)
            if (r13 == 0) goto L_0x00ec
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r13 = r13.getMessage()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r1 = "submitPreferences error, labelId="
            r14.append(r1)
            r14.append(r12)
            java.lang.String r12 = ", msg="
            r14.append(r12)
            r14.append(r13)
            java.lang.String r2 = r14.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "HomePreferencesRepository"
            r3 = 0
            lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)
        L_0x00ec:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.repository.HomePreferencesRepository.m(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
