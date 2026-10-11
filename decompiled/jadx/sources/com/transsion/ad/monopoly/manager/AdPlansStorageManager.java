package com.transsion.ad.monopoly.manager;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.a;
import kotlinx.coroutines.sync.g;
import li.b;

/* compiled from: source */
public final class AdPlansStorageManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AdPlansStorageManager f51511a = new AdPlansStorageManager();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f51512b = LazyKt.b(new b());

    /* renamed from: c  reason: collision with root package name */
    private static volatile List f51513c;

    /* renamed from: d  reason: collision with root package name */
    private static final Map f51514d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    private static final a f51515e = g.b(false, 1, (Object) null);

    private AdPlansStorageManager() {
    }

    /* access modifiers changed from: private */
    public static final b e() {
        MbAdDatabase.n nVar = MbAdDatabase.f51428p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return nVar.b(a11).z0();
    }

    private final List g(List list, String str) {
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            List<String> scenes = ((MbAdDbPlans) next).getScenes();
            Collection collection = scenes;
            if (collection == null || collection.isEmpty()) {
                arrayList.add(next);
            } else {
                Iterable iterable = scenes;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (StringsKt.H((String) it.next(), str, true)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ Object i(AdPlansStorageManager adPlansStorageManager, String str, Map map, String str2, AdPlanSourceManager.AdPlanEnum[] adPlanEnumArr, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        return adPlansStorageManager.h(str, map, str2, adPlanEnumArr, continuation);
    }

    private final b k() {
        return (b) f51512b.getValue();
    }

    public static /* synthetic */ Object m(AdPlansStorageManager adPlansStorageManager, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return adPlansStorageManager.l(str, continuation);
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object r(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.transsion.ad.monopoly.manager.AdPlansStorageManager$invalidatePlanCache$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$invalidatePlanCache$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansStorageManager$invalidatePlanCache$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$invalidatePlanCache$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansStorageManager$invalidatePlanCache$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.a r0 = (kotlinx.coroutines.sync.a) r0
            kotlin.ResultKt.b(r6)
            goto L_0x0047
        L_0x002e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0036:
            kotlin.ResultKt.b(r6)
            kotlinx.coroutines.sync.a r6 = f51515e
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r0 = r6.h(r4, r0)
            if (r0 != r1) goto L_0x0046
            return r1
        L_0x0046:
            r0 = r6
        L_0x0047:
            f51513c = r4     // Catch:{ all -> 0x0056 }
            java.util.Map r6 = f51514d     // Catch:{ all -> 0x0056 }
            r6.clear()     // Catch:{ all -> 0x0056 }
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0056 }
            r0.unlock(r4)
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        L_0x0056:
            r6 = move-exception
            r0.unlock(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansStorageManager.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object s(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            long r1 = r0.J$0
            java.lang.Object r8 = r0.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r9)
            goto L_0x0059
        L_0x002f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0037:
            kotlin.ResultKt.b(r9)
            long r4 = android.os.SystemClock.elapsedRealtime()
            li.b r9 = r7.k()
            java.lang.String r2 = com.blankj.utilcode.util.o.j(r8)
            java.lang.String r6 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r6)
            r0.L$0 = r8
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r9 = r9.c(r2, r0)
            if (r9 != r1) goto L_0x0058
            return r1
        L_0x0058:
            r1 = r4
        L_0x0059:
            java.util.List r9 = (java.util.List) r9
            oi.a r0 = oi.a.f62864a
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r3 = r3 - r1
            if (r9 == 0) goto L_0x006d
            int r1 = r9.size()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r1)
            goto L_0x006e
        L_0x006d:
            r1 = 0
        L_0x006e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "AdPlansStorageManager --> getAllAdPlans() --> sceneId = "
            r2.append(r5)
            r2.append(r8)
            java.lang.String r8 = " --> dbCost = "
            r2.append(r8)
            r2.append(r3)
            java.lang.String r8 = "ms --> size = "
            r2.append(r8)
            r2.append(r1)
            java.lang.String r8 = r2.toString()
            r1 = 3
            r2 = 0
            r0.b(r8, r1, r2)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansStorageManager.s(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object t(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAllAdPlansFromDb$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAllAdPlansFromDb$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAllAdPlansFromDb$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAllAdPlansFromDb$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAllAdPlansFromDb$1
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            long r0 = r0.J$0
            kotlin.ResultKt.b(r7)
            goto L_0x004a
        L_0x002b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0033:
            kotlin.ResultKt.b(r7)
            long r4 = android.os.SystemClock.elapsedRealtime()
            li.b r7 = r6.k()
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r1) goto L_0x0049
            return r1
        L_0x0049:
            r0 = r4
        L_0x004a:
            java.util.List r7 = (java.util.List) r7
            oi.a r2 = oi.a.f62864a
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r3 = r3 - r0
            if (r7 == 0) goto L_0x005e
            int r0 = r7.size()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.d(r0)
            goto L_0x005f
        L_0x005e:
            r0 = 0
        L_0x005f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = "AdPlansStorageManager --> getAllAdPlans() --> dbCost = "
            r1.append(r5)
            r1.append(r3)
            java.lang.String r3 = "ms --> size = "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 3
            r3 = 0
            r2.b(r0, r1, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansStorageManager.t(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0050 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsion.ad.monopoly.manager.AdPlansStorageManager$deleteExpireVersion$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$deleteExpireVersion$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansStorageManager$deleteExpireVersion$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$deleteExpireVersion$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansStorageManager$deleteExpireVersion$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.b(r7)
            goto L_0x0051
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.ResultKt.b(r7)
            goto L_0x0048
        L_0x0038:
            kotlin.ResultKt.b(r7)
            li.b r7 = r5.k()
            r0.label = r4
            java.lang.Object r6 = r7.f(r6, r0)
            if (r6 != r1) goto L_0x0048
            return r1
        L_0x0048:
            r0.label = r3
            java.lang.Object r6 = r5.r(r0)
            if (r6 != r1) goto L_0x0051
            return r1
        L_0x0051:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansStorageManager.f(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object h(java.lang.String r21, java.util.Map r22, java.lang.String r23, com.transsion.ad.monopoly.plan.AdPlanSourceManager.AdPlanEnum[] r24, kotlin.coroutines.Continuation r25) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r24
            r3 = r25
            boolean r4 = r3 instanceof com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAdPlan$1
            if (r4 == 0) goto L_0x001b
            r4 = r3
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAdPlan$1 r4 = (com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAdPlan$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.label = r5
            goto L_0x0020
        L_0x001b:
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAdPlan$1 r4 = new com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAdPlan$1
            r4.<init>(r0, r3)
        L_0x0020:
            java.lang.Object r3 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r6 = r4.label
            r7 = 0
            r8 = 2
            r9 = 0
            r10 = 1
            if (r6 == 0) goto L_0x0073
            if (r6 == r10) goto L_0x005a
            if (r6 != r8) goto L_0x0052
            java.lang.Object r1 = r4.L$5
            com.transsion.ad.db.plan.MbAdDbPlans r1 = (com.transsion.ad.db.plan.MbAdDbPlans) r1
            java.lang.Object r2 = r4.L$4
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r6 = r4.L$3
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.Object r7 = r4.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r11 = r4.L$1
            java.util.Map r11 = (java.util.Map) r11
            java.lang.Object r12 = r4.L$0
            java.lang.String r12 = (java.lang.String) r12
            kotlin.ResultKt.b(r3)
        L_0x004d:
            r18 = r11
            r15 = r12
            goto L_0x0141
        L_0x0052:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x005a:
            java.lang.Object r1 = r4.L$3
            java.util.Set r1 = (java.util.Set) r1
            java.lang.Object r2 = r4.L$2
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r6 = r4.L$1
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r11 = r4.L$0
            java.lang.String r11 = (java.lang.String) r11
            kotlin.ResultKt.b(r3)
            r19 = r6
            r6 = r3
            r3 = r19
            goto L_0x00b6
        L_0x0073:
            kotlin.ResultKt.b(r3)
            int r3 = r2.length
            if (r3 != 0) goto L_0x007b
            r2 = r9
            goto L_0x009a
        L_0x007b:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r6 = r2.length
            r11 = r7
        L_0x0082:
            if (r11 >= r6) goto L_0x0096
            r12 = r2[r11]
            if (r12 == 0) goto L_0x008d
            java.lang.String r12 = r12.getValue()
            goto L_0x008e
        L_0x008d:
            r12 = r9
        L_0x008e:
            if (r12 == 0) goto L_0x0093
            r3.add(r12)
        L_0x0093:
            int r11 = r11 + 1
            goto L_0x0082
        L_0x0096:
            java.util.Set r2 = kotlin.collections.CollectionsKt.W0(r3)
        L_0x009a:
            r4.L$0 = r1
            r3 = r22
            r4.L$1 = r3
            r6 = r23
            r4.L$2 = r6
            r4.L$3 = r2
            r4.label = r10
            java.lang.Object r11 = r0.l(r1, r4)
            if (r11 != r5) goto L_0x00af
            return r5
        L_0x00af:
            r19 = r11
            r11 = r1
            r1 = r2
            r2 = r6
            r6 = r19
        L_0x00b6:
            java.util.List r6 = (java.util.List) r6
            oi.a r12 = oi.a.f62864a
            if (r6 == 0) goto L_0x00c5
            int r13 = r6.size()
            java.lang.Integer r13 = kotlin.coroutines.jvm.internal.Boxing.d(r13)
            goto L_0x00c6
        L_0x00c5:
            r13 = r9
        L_0x00c6:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r15 = "AdPlansStorageManager --> getAdPlan() --> sceneId = "
            r14.append(r15)
            r14.append(r11)
            java.lang.String r15 = " --> allPlans = "
            r14.append(r15)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            r14 = 5
            r12.n(r2, r13, r14, r7)
            if (r6 == 0) goto L_0x01b2
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x00f0:
            boolean r12 = r6.hasNext()
            if (r12 == 0) goto L_0x0110
            java.lang.Object r12 = r6.next()
            r13 = r12
            com.transsion.ad.db.plan.MbAdDbPlans r13 = (com.transsion.ad.db.plan.MbAdDbPlans) r13
            if (r1 == 0) goto L_0x010c
            r14 = r1
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.lang.String r13 = r13.getAdSource()
            boolean r13 = kotlin.collections.CollectionsKt.b0(r14, r13)
            if (r13 == 0) goto L_0x00f0
        L_0x010c:
            r7.add(r12)
            goto L_0x00f0
        L_0x0110:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r6 = r7.iterator()
            r7 = r2
            r2 = r6
            r12 = r11
            r6 = r1
            r11 = r3
        L_0x011e:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L_0x01a5
            java.lang.Object r1 = r2.next()
            com.transsion.ad.db.plan.MbAdDbPlans r1 = (com.transsion.ad.db.plan.MbAdDbPlans) r1
            com.transsion.ad.monopoly.intercept.AdPlanIntercept r3 = com.transsion.ad.monopoly.intercept.AdPlanIntercept.f51484a
            r4.L$0 = r12
            r4.L$1 = r11
            r4.L$2 = r7
            r4.L$3 = r6
            r4.L$4 = r2
            r4.L$5 = r1
            r4.label = r8
            java.lang.Object r3 = r3.d(r12, r1, r11, r4)
            if (r3 != r5) goto L_0x004d
            return r5
        L_0x0141:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r3
            boolean r11 = r3.isHit()
            if (r11 == 0) goto L_0x0151
            com.transsion.ad.monopoly.plan.AdPlansTransform r3 = com.transsion.ad.monopoly.plan.AdPlansTransform.f51526a
            com.transsion.ad.monopoly.model.AdPlans r1 = r3.b(r1)
            r3 = r15
            goto L_0x019b
        L_0x0151:
            hi.f r11 = hi.f.f61639a
            java.lang.Boolean r11 = r11.d()
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.a(r10)
            boolean r11 = kotlin.jvm.internal.Intrinsics.c(r11, r12)
            if (r11 == 0) goto L_0x0199
            oi.a r11 = oi.a.f62864a
            java.lang.String r3 = r3.getRejectMsg()
            java.lang.String r1 = r1.getName()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "AdPlansStorageManager --> sceneId = "
            r12.append(r13)
            r12.append(r15)
            java.lang.String r13 = " --> rejectMsg = "
            r12.append(r13)
            r12.append(r3)
            java.lang.String r3 = " --> dbPlans.name = "
            r12.append(r3)
            r12.append(r1)
            java.lang.String r13 = r12.toString()
            r16 = 8
            r17 = 0
            r14 = 5
            r1 = 0
            r12 = r7
            r3 = r15
            r15 = r1
            oi.a.o(r11, r12, r13, r14, r15, r16, r17)
            goto L_0x019a
        L_0x0199:
            r3 = r15
        L_0x019a:
            r1 = r9
        L_0x019b:
            if (r1 == 0) goto L_0x01a0
            r6.add(r1)
        L_0x01a0:
            r12 = r3
            r11 = r18
            goto L_0x011e
        L_0x01a5:
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L_0x01b2
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.List r1 = kotlin.collections.CollectionsKt.U0(r6)
            if (r1 == 0) goto L_0x01b2
            goto L_0x01b7
        L_0x01b2:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x01b7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansStorageManager.h(java.lang.String, java.util.Map, java.lang.String, com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object j(Continuation continuation) {
        return k().d(continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a5 A[Catch:{ all -> 0x003c }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b9 A[Catch:{ all -> 0x003c }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00de A[Catch:{ all -> 0x005c }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00ef A[Catch:{ all -> 0x005c }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object l(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAllAdPlans$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAllAdPlans$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAllAdPlans$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAllAdPlans$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAllAdPlans$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L_0x0068
            if (r2 == r6) goto L_0x005f
            if (r2 == r5) goto L_0x0053
            if (r2 == r4) goto L_0x0047
            if (r2 != r3) goto L_0x003f
            java.lang.Object r9 = r0.L$1
            kotlinx.coroutines.sync.a r9 = (kotlinx.coroutines.sync.a) r9
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x003c }
            goto L_0x00b5
        L_0x003c:
            r10 = move-exception
            goto L_0x00c4
        L_0x003f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0047:
            java.lang.Object r9 = r0.L$1
            kotlinx.coroutines.sync.a r9 = (kotlinx.coroutines.sync.a) r9
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.b(r10)
            goto L_0x009b
        L_0x0053:
            java.lang.Object r9 = r0.L$0
            kotlinx.coroutines.sync.a r9 = (kotlinx.coroutines.sync.a) r9
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x005c }
            goto L_0x00eb
        L_0x005c:
            r10 = move-exception
            goto L_0x00f7
        L_0x005f:
            java.lang.Object r9 = r0.L$0
            kotlinx.coroutines.sync.a r9 = (kotlinx.coroutines.sync.a) r9
            kotlin.ResultKt.b(r10)
            goto L_0x00da
        L_0x0068:
            kotlin.ResultKt.b(r10)
            if (r9 == 0) goto L_0x00c8
            boolean r10 = kotlin.text.StringsKt.q0(r9)
            if (r10 == 0) goto L_0x0074
            goto L_0x00c8
        L_0x0074:
            java.util.List r10 = f51513c
            if (r10 == 0) goto L_0x007f
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r0 = f51511a
            java.util.List r9 = r0.g(r10, r9)
            return r9
        L_0x007f:
            java.util.Locale r10 = java.util.Locale.ROOT
            java.lang.String r9 = r9.toLowerCase(r10)
            java.lang.String r10 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.g(r9, r10)
            kotlinx.coroutines.sync.a r10 = f51515e
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r4
            java.lang.Object r2 = r10.h(r7, r0)
            if (r2 != r1) goto L_0x0099
            return r1
        L_0x0099:
            r2 = r9
            r9 = r10
        L_0x009b:
            java.util.Map r10 = f51514d     // Catch:{ all -> 0x003c }
            java.lang.Object r10 = r10.get(r2)     // Catch:{ all -> 0x003c }
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x003c }
            if (r10 != 0) goto L_0x00c0
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r10 = f51511a     // Catch:{ all -> 0x003c }
            r0.L$0 = r2     // Catch:{ all -> 0x003c }
            r0.L$1 = r9     // Catch:{ all -> 0x003c }
            r0.label = r3     // Catch:{ all -> 0x003c }
            java.lang.Object r10 = r10.s(r2, r0)     // Catch:{ all -> 0x003c }
            if (r10 != r1) goto L_0x00b4
            return r1
        L_0x00b4:
            r0 = r2
        L_0x00b5:
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x003c }
            if (r10 == 0) goto L_0x00bf
            java.util.Map r1 = f51514d     // Catch:{ all -> 0x003c }
            r1.put(r0, r10)     // Catch:{ all -> 0x003c }
            goto L_0x00c0
        L_0x00bf:
            r10 = r7
        L_0x00c0:
            r9.unlock(r7)
            return r10
        L_0x00c4:
            r9.unlock(r7)
            throw r10
        L_0x00c8:
            java.util.List r9 = f51513c
            if (r9 == 0) goto L_0x00cd
            return r9
        L_0x00cd:
            kotlinx.coroutines.sync.a r9 = f51515e
            r0.L$0 = r9
            r0.label = r6
            java.lang.Object r10 = r9.h(r7, r0)
            if (r10 != r1) goto L_0x00da
            return r1
        L_0x00da:
            java.util.List r10 = f51513c     // Catch:{ all -> 0x005c }
            if (r10 != 0) goto L_0x00f3
            com.transsion.ad.monopoly.manager.AdPlansStorageManager r10 = f51511a     // Catch:{ all -> 0x005c }
            r0.L$0 = r9     // Catch:{ all -> 0x005c }
            r0.label = r5     // Catch:{ all -> 0x005c }
            java.lang.Object r10 = r10.t(r0)     // Catch:{ all -> 0x005c }
            if (r10 != r1) goto L_0x00eb
            return r1
        L_0x00eb:
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x005c }
            if (r10 == 0) goto L_0x00f2
            f51513c = r10     // Catch:{ all -> 0x005c }
            goto L_0x00f3
        L_0x00f2:
            r10 = r7
        L_0x00f3:
            r9.unlock(r7)
            return r10
        L_0x00f7:
            r9.unlock(r7)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansStorageManager.l(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object n(String str, Continuation continuation) {
        return k().h(str, continuation);
    }

    public final Object o(String str, Continuation continuation) {
        return k().j(str, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0050 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object p(com.transsion.ad.db.plan.MbAdDbPlans r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.b(r7)
            goto L_0x0051
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.ResultKt.b(r7)
            goto L_0x0048
        L_0x0038:
            kotlin.ResultKt.b(r7)
            li.b r7 = r5.k()
            r0.label = r4
            java.lang.Object r6 = r7.e(r6, r0)
            if (r6 != r1) goto L_0x0048
            return r1
        L_0x0048:
            r0.label = r3
            java.lang.Object r6 = r5.r(r0)
            if (r6 != r1) goto L_0x0051
            return r1
        L_0x0051:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansStorageManager.p(com.transsion.ad.db.plan.MbAdDbPlans, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0050 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object q(java.util.List r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$2
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$2 r0 = (com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$2 r0 = new com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$2
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.b(r7)
            goto L_0x0051
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.ResultKt.b(r7)
            goto L_0x0048
        L_0x0038:
            kotlin.ResultKt.b(r7)
            li.b r7 = r5.k()
            r0.label = r4
            java.lang.Object r6 = r7.a(r6, r0)
            if (r6 != r1) goto L_0x0048
            return r1
        L_0x0048:
            r0.label = r3
            java.lang.Object r6 = r5.r(r0)
            if (r6 != r1) goto L_0x0051
            return r1
        L_0x0051:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansStorageManager.q(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0050 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object u(boolean r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.transsion.ad.monopoly.manager.AdPlansStorageManager$updateAllValid$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$updateAllValid$1 r0 = (com.transsion.ad.monopoly.manager.AdPlansStorageManager$updateAllValid$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.manager.AdPlansStorageManager$updateAllValid$1 r0 = new com.transsion.ad.monopoly.manager.AdPlansStorageManager$updateAllValid$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.b(r8)
            goto L_0x0051
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.ResultKt.b(r8)
            goto L_0x0048
        L_0x0038:
            kotlin.ResultKt.b(r8)
            li.b r8 = r5.k()
            r0.label = r4
            java.lang.Object r6 = r8.g(r6, r7, r0)
            if (r6 != r1) goto L_0x0048
            return r1
        L_0x0048:
            r0.label = r3
            java.lang.Object r6 = r5.r(r0)
            if (r6 != r1) goto L_0x0051
            return r1
        L_0x0051:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.manager.AdPlansStorageManager.u(boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
