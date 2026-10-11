package com.transsion.ad.monopoly.intercept;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.p;

/* compiled from: source */
public final class ValidDispatchTimeHandler extends a {

    /* renamed from: b  reason: collision with root package name */
    public static final b f51498b = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final a f51499c = new a();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final ConcurrentHashMap f51500d = new ConcurrentHashMap();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static volatile String f51501e = "";

    /* compiled from: source */
    public static final class a extends ThreadLocal {
        a() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
        }
    }

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final Pair b(String str, String str2) {
            Object obj;
            Date parse;
            String c11 = p.f63667a.c();
            if (!Intrinsics.c(ValidDispatchTimeHandler.f51501e, c11)) {
                ValidDispatchTimeHandler.f51500d.clear();
                ValidDispatchTimeHandler.f51501e = c11;
            }
            String str3 = str + "_" + str2;
            Pair pair = (Pair) ValidDispatchTimeHandler.f51500d.get(str3);
            if (pair != null) {
                return pair;
            }
            try {
                Result.Companion companion = Result.Companion;
                SimpleDateFormat simpleDateFormat = (SimpleDateFormat) ValidDispatchTimeHandler.f51499c.get();
                if (simpleDateFormat == null) {
                    return null;
                }
                Calendar instance = Calendar.getInstance();
                Date parse2 = simpleDateFormat.parse(str);
                if (parse2 == null || (parse = simpleDateFormat.parse(str2)) == null) {
                    return null;
                }
                Object clone = instance.clone();
                Intrinsics.f(clone, "null cannot be cast to non-null type java.util.Calendar");
                Calendar calendar = (Calendar) clone;
                calendar.setTime(parse2);
                calendar.set(1, instance.get(1));
                calendar.set(2, instance.get(2));
                calendar.set(5, instance.get(5));
                long timeInMillis = calendar.getTimeInMillis();
                Object clone2 = instance.clone();
                Intrinsics.f(clone2, "null cannot be cast to non-null type java.util.Calendar");
                Calendar calendar2 = (Calendar) clone2;
                calendar2.setTime(parse);
                calendar2.set(1, instance.get(1));
                calendar2.set(2, instance.get(2));
                calendar2.set(5, instance.get(5));
                obj = Result.m1constructorimpl(new Pair(Long.valueOf(timeInMillis), Long.valueOf(calendar2.getTimeInMillis())));
                if (Result.m7isFailureimpl(obj)) {
                    obj = null;
                }
                Pair pair2 = (Pair) obj;
                if (pair2 == null) {
                    return null;
                }
                ValidDispatchTimeHandler.f51500d.put(str3, pair2);
                return pair2;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
        }

        private b() {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(java.lang.String r11, com.transsion.ad.db.plan.MbAdDbPlans r12, java.util.Map r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler$doHandle$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler$doHandle$1 r0 = (com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler$doHandle$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler$doHandle$1 r0 = new com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler$doHandle$1
            r0.<init>(r10, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r5) goto L_0x003c
            if (r2 == r4) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            kotlin.ResultKt.b(r14)
            goto L_0x00b6
        L_0x0030:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0038:
            kotlin.ResultKt.b(r14)
            goto L_0x007c
        L_0x003c:
            kotlin.ResultKt.b(r14)
            goto L_0x00d7
        L_0x0041:
            kotlin.ResultKt.b(r14)
            r14 = 0
            if (r12 == 0) goto L_0x004c
            java.lang.String r2 = r12.getDispatchTimeStart()
            goto L_0x004d
        L_0x004c:
            r2 = r14
        L_0x004d:
            if (r12 == 0) goto L_0x0053
            java.lang.String r14 = r12.getDispatchTimeEnd()
        L_0x0053:
            if (r2 == 0) goto L_0x00c8
            boolean r6 = kotlin.text.StringsKt.q0(r2)
            if (r6 == 0) goto L_0x005c
            goto L_0x00c8
        L_0x005c:
            if (r14 == 0) goto L_0x00c8
            boolean r6 = kotlin.text.StringsKt.q0(r14)
            if (r6 == 0) goto L_0x0065
            goto L_0x00c8
        L_0x0065:
            com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler$b r5 = f51498b
            kotlin.Pair r14 = r5.b(r2, r14)
            if (r14 != 0) goto L_0x0085
            com.transsion.ad.monopoly.intercept.a r14 = r10.c()
            if (r14 == 0) goto L_0x0080
            r0.label = r4
            java.lang.Object r14 = r14.b(r11, r12, r13, r0)
            if (r14 != r1) goto L_0x007c
            return r1
        L_0x007c:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r14 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r14
            if (r14 != 0) goto L_0x0084
        L_0x0080:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r14 = r10.e()
        L_0x0084:
            return r14
        L_0x0085:
            java.lang.Object r2 = r14.getFirst()
            java.lang.Number r2 = (java.lang.Number) r2
            long r4 = r2.longValue()
            java.lang.Object r14 = r14.getSecond()
            java.lang.Number r14 = (java.lang.Number) r14
            long r6 = r14.longValue()
            ti.p r14 = ti.p.f63667a
            long r8 = r14.d()
            int r14 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r14 > 0) goto L_0x00bf
            int r14 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r14 > 0) goto L_0x00bf
            com.transsion.ad.monopoly.intercept.a r14 = r10.c()
            if (r14 == 0) goto L_0x00ba
            r0.label = r3
            java.lang.Object r14 = r14.b(r11, r12, r13, r0)
            if (r14 != r1) goto L_0x00b6
            return r1
        L_0x00b6:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r14 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r14
            if (r14 != 0) goto L_0x00c7
        L_0x00ba:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r14 = r10.e()
            goto L_0x00c7
        L_0x00bf:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r14 = new com.transsion.ad.monopoly.model.AdPlansHitResponse
            r11 = 0
            java.lang.String r12 = "当前不在展示时间内--时间段"
            r14.<init>(r11, r12)
        L_0x00c7:
            return r14
        L_0x00c8:
            com.transsion.ad.monopoly.intercept.a r14 = r10.c()
            if (r14 == 0) goto L_0x00db
            r0.label = r5
            java.lang.Object r14 = r14.b(r11, r12, r13, r0)
            if (r14 != r1) goto L_0x00d7
            return r1
        L_0x00d7:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r14 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r14
            if (r14 != 0) goto L_0x00df
        L_0x00db:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r14 = r10.e()
        L_0x00df:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler.b(java.lang.String, com.transsion.ad.db.plan.MbAdDbPlans, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
