package com.transsion.ad.monopoly.intercept;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.h;

/* compiled from: source */
public final class AdResourceDownloadedHandler extends a {

    /* renamed from: b  reason: collision with root package name */
    public static final a f51486b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final ConcurrentHashMap f51487c = new ConcurrentHashMap();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static volatile long f51488d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final boolean d(String str) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - AdResourceDownloadedHandler.f51488d > 5000) {
                AdResourceDownloadedHandler.f51487c.clear();
                AdResourceDownloadedHandler.f51488d = elapsedRealtime;
            }
            Object a11 = AdResourceDownloadedHandler.f51487c.computeIfAbsent(str, new e(new d()));
            Intrinsics.g(a11, "computeIfAbsent(...)");
            return ((Boolean) a11).booleanValue();
        }

        /* access modifiers changed from: private */
        public static final Boolean e(String str) {
            Intrinsics.h(str, "it");
            return Boolean.valueOf(h.f63660a.h(str));
        }

        /* access modifiers changed from: private */
        public static final Boolean f(Function1 function1, Object obj) {
            return (Boolean) function1.invoke(obj);
        }

        private a() {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0033  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(java.lang.String r19, com.transsion.ad.db.plan.MbAdDbPlans r20, java.util.Map r21, kotlin.coroutines.Continuation r22) {
        /*
            r18 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            boolean r4 = r3 instanceof com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler$doHandle$1
            if (r4 == 0) goto L_0x001d
            r4 = r3
            com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler$doHandle$1 r4 = (com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler$doHandle$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001d
            int r5 = r5 - r6
            r4.label = r5
            r5 = r18
            goto L_0x0024
        L_0x001d:
            com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler$doHandle$1 r4 = new com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler$doHandle$1
            r5 = r18
            r4.<init>(r5, r3)
        L_0x0024:
            java.lang.Object r3 = r4.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r7 = r4.label
            r8 = 5
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 1
            if (r7 == 0) goto L_0x005b
            if (r7 == r12) goto L_0x0057
            if (r7 == r11) goto L_0x0053
            if (r7 == r10) goto L_0x004f
            if (r7 == r9) goto L_0x004a
            if (r7 != r8) goto L_0x0042
            kotlin.ResultKt.b(r3)
            goto L_0x0180
        L_0x0042:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x004a:
            kotlin.ResultKt.b(r3)
            goto L_0x00d4
        L_0x004f:
            kotlin.ResultKt.b(r3)
            goto L_0x00b6
        L_0x0053:
            kotlin.ResultKt.b(r3)
            goto L_0x0098
        L_0x0057:
            kotlin.ResultKt.b(r3)
            goto L_0x007a
        L_0x005b:
            kotlin.ResultKt.b(r3)
            kotlin.jvm.internal.Ref$BooleanRef r3 = new kotlin.jvm.internal.Ref$BooleanRef
            r3.<init>()
            com.transsion.ad.monopoly.plan.AdPlanSourceManager r7 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.f51524a
            boolean r13 = r7.d(r1)
            if (r13 == 0) goto L_0x0083
            com.transsion.ad.monopoly.intercept.a r3 = r18.c()
            if (r3 == 0) goto L_0x007e
            r4.label = r12
            java.lang.Object r3 = r3.b(r0, r1, r2, r4)
            if (r3 != r6) goto L_0x007a
            return r6
        L_0x007a:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r3
            if (r3 != 0) goto L_0x0082
        L_0x007e:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = r18.e()
        L_0x0082:
            return r3
        L_0x0083:
            boolean r12 = r7.i(r1)
            if (r12 == 0) goto L_0x00a1
            com.transsion.ad.monopoly.intercept.a r3 = r18.c()
            if (r3 == 0) goto L_0x009c
            r4.label = r11
            java.lang.Object r3 = r3.b(r0, r1, r2, r4)
            if (r3 != r6) goto L_0x0098
            return r6
        L_0x0098:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r3
            if (r3 != 0) goto L_0x00a0
        L_0x009c:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = r18.e()
        L_0x00a0:
            return r3
        L_0x00a1:
            boolean r11 = r7.k(r1)
            if (r11 == 0) goto L_0x00bf
            com.transsion.ad.monopoly.intercept.a r3 = r18.c()
            if (r3 == 0) goto L_0x00ba
            r4.label = r10
            java.lang.Object r3 = r3.b(r0, r1, r2, r4)
            if (r3 != r6) goto L_0x00b6
            return r6
        L_0x00b6:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r3
            if (r3 != 0) goto L_0x00be
        L_0x00ba:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = r18.e()
        L_0x00be:
            return r3
        L_0x00bf:
            boolean r7 = r7.f(r1)
            if (r7 == 0) goto L_0x00dd
            com.transsion.ad.monopoly.intercept.a r3 = r18.c()
            if (r3 == 0) goto L_0x00d8
            r4.label = r9
            java.lang.Object r3 = r3.b(r0, r1, r2, r4)
            if (r3 != r6) goto L_0x00d4
            return r6
        L_0x00d4:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r3
            if (r3 != 0) goto L_0x00dc
        L_0x00d8:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = r18.e()
        L_0x00dc:
            return r3
        L_0x00dd:
            com.transsion.ad.monopoly.plan.AdPlansTransform r7 = com.transsion.ad.monopoly.plan.AdPlansTransform.f51526a
            com.transsion.ad.monopoly.model.AdPlans r7 = r7.b(r1)
            java.lang.String r9 = ""
            if (r7 == 0) goto L_0x0135
            java.util.List r7 = r7.getAdMaterialList()
            if (r7 == 0) goto L_0x0135
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L_0x00f3:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto L_0x0135
            java.lang.Object r10 = r7.next()
            com.transsion.ad.monopoly.model.AdMaterialList r10 = (com.transsion.ad.monopoly.model.AdMaterialList) r10
            java.lang.String r11 = r10.getType()
            java.lang.String r12 = "TextAdMaterial"
            boolean r11 = kotlin.jvm.internal.Intrinsics.c(r11, r12)
            if (r11 == 0) goto L_0x011f
            com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler$a r11 = f51486b
            com.transsion.ad.monopoly.model.MbAdImage r10 = r10.getImage()
            if (r10 == 0) goto L_0x0119
            java.lang.String r10 = r10.getPath()
            if (r10 != 0) goto L_0x011a
        L_0x0119:
            r10 = r9
        L_0x011a:
            boolean r10 = r11.d(r10)
            goto L_0x0132
        L_0x011f:
            com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler$a r11 = f51486b
            com.transsion.ad.monopoly.model.MbAdVideo r10 = r10.getVideo()
            if (r10 == 0) goto L_0x012d
            java.lang.String r10 = r10.getPath()
            if (r10 != 0) goto L_0x012e
        L_0x012d:
            r10 = r9
        L_0x012e:
            boolean r10 = r11.d(r10)
        L_0x0132:
            r3.element = r10
            goto L_0x00f3
        L_0x0135:
            boolean r7 = r3.element
            if (r7 != 0) goto L_0x016d
            com.transsion.ad.monopoly.plan.AdPlanSourceManager r7 = com.transsion.ad.monopoly.plan.AdPlanSourceManager.f51524a
            boolean r7 = r7.a(r1)
            if (r7 == 0) goto L_0x016d
            com.transsion.ad.strategy.f r7 = com.transsion.ad.strategy.f.f51590a
            com.tencent.mmkv.MMKV r7 = r7.c()
            java.lang.String r10 = "non_ad_plan_version"
            r7.putString(r10, r9)
            oi.a r11 = oi.a.f62864a
            java.lang.String r7 = r18.d()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r7)
            java.lang.String r7 = " --> hasResource() --> 用户可能手动将文件删除了，这个时候需要重新请求。 --> 包断广告版本号 重置"
            r9.append(r7)
            java.lang.String r13 = r9.toString()
            r16 = 13
            r17 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            oi.a.g(r11, r12, r13, r14, r15, r16, r17)
        L_0x016d:
            boolean r3 = r3.element
            if (r3 == 0) goto L_0x0189
            com.transsion.ad.monopoly.intercept.a r3 = r18.c()
            if (r3 == 0) goto L_0x0184
            r4.label = r8
            java.lang.Object r3 = r3.b(r0, r1, r2, r4)
            if (r3 != r6) goto L_0x0180
            return r6
        L_0x0180:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r3
            if (r3 != 0) goto L_0x0191
        L_0x0184:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = r18.e()
            goto L_0x0191
        L_0x0189:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r3 = new com.transsion.ad.monopoly.model.AdPlansHitResponse
            r0 = 0
            java.lang.String r1 = "广告资源未下载完成"
            r3.<init>(r0, r1)
        L_0x0191:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler.b(java.lang.String, com.transsion.ad.db.plan.MbAdDbPlans, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
