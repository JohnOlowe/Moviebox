package com.transsion.ad.monopoly.intercept;

import android.text.TextUtils;
import com.transsion.ad.db.plan.MbAdDbPlans;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import lg.a;
import org.mvel2.d;

/* compiled from: source */
public abstract class BaseAdSceneCtxExprHandler extends a {

    /* renamed from: b  reason: collision with root package name */
    public static final a f51489b = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private static final Regex f51490c = new Regex("\\b([a-zA-Z_][a-zA-Z0-9_]*)\\b");

    /* renamed from: d  reason: collision with root package name */
    private static final ConcurrentHashMap f51491d = new ConcurrentHashMap();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object i(com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler r26, java.lang.String r27, com.transsion.ad.db.plan.MbAdDbPlans r28, java.util.Map r29, kotlin.coroutines.Continuation r30) {
        /*
            r0 = r26
            r1 = r27
            r2 = r28
            r3 = r29
            r4 = r30
            boolean r5 = r4 instanceof com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler$doHandle$1
            if (r5 == 0) goto L_0x001d
            r5 = r4
            com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler$doHandle$1 r5 = (com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler$doHandle$1) r5
            int r6 = r5.label
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L_0x001d
            int r6 = r6 - r7
            r5.label = r6
            goto L_0x0022
        L_0x001d:
            com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler$doHandle$1 r5 = new com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler$doHandle$1
            r5.<init>(r0, r4)
        L_0x0022:
            java.lang.Object r4 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r7 = r5.label
            r8 = 3
            r9 = 2
            r10 = 1
            if (r7 == 0) goto L_0x0056
            if (r7 == r10) goto L_0x004e
            if (r7 == r9) goto L_0x0046
            if (r7 != r8) goto L_0x003e
            java.lang.Object r0 = r5.L$0
            com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler r0 = (com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler) r0
            kotlin.ResultKt.b(r4)
            goto L_0x0134
        L_0x003e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0046:
            java.lang.Object r0 = r5.L$0
            com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler r0 = (com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler) r0
            kotlin.ResultKt.b(r4)
            goto L_0x0098
        L_0x004e:
            java.lang.Object r0 = r5.L$0
            com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler r0 = (com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler) r0
            kotlin.ResultKt.b(r4)
            goto L_0x0070
        L_0x0056:
            kotlin.ResultKt.b(r4)
            boolean r4 = r29.isEmpty()
            if (r4 == 0) goto L_0x0079
            com.transsion.ad.monopoly.intercept.a r4 = r26.c()
            if (r4 == 0) goto L_0x0074
            r5.L$0 = r0
            r5.label = r10
            java.lang.Object r4 = r4.b(r1, r2, r3, r5)
            if (r4 != r6) goto L_0x0070
            return r6
        L_0x0070:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r4 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r4
            if (r4 != 0) goto L_0x0078
        L_0x0074:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r4 = r0.e()
        L_0x0078:
            return r4
        L_0x0079:
            java.lang.String r4 = r26.j(r27, r28, r29)
            if (r4 != 0) goto L_0x0081
            java.lang.String r4 = ""
        L_0x0081:
            boolean r7 = android.text.TextUtils.isEmpty(r4)
            if (r7 == 0) goto L_0x00a1
            com.transsion.ad.monopoly.intercept.a r4 = r26.c()
            if (r4 == 0) goto L_0x009c
            r5.L$0 = r0
            r5.label = r9
            java.lang.Object r4 = r4.b(r1, r2, r3, r5)
            if (r4 != r6) goto L_0x0098
            return r6
        L_0x0098:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r4 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r4
            if (r4 != 0) goto L_0x00a0
        L_0x009c:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r4 = r0.e()
        L_0x00a0:
            return r4
        L_0x00a1:
            java.lang.String r7 = "genre"
            java.lang.Object r11 = r3.get(r7)
            boolean r12 = r11 instanceof java.lang.String
            r13 = 0
            if (r12 == 0) goto L_0x00b0
            java.lang.String r11 = (java.lang.String) r11
            r14 = r11
            goto L_0x00b1
        L_0x00b0:
            r14 = r13
        L_0x00b1:
            boolean r11 = android.text.TextUtils.isEmpty(r14)
            r12 = 0
            if (r11 != 0) goto L_0x0119
            java.lang.String r11 = ","
            if (r14 == 0) goto L_0x00c5
            java.lang.String r15 = ", "
            boolean r15 = kotlin.text.StringsKt.c0(r14, r15, r12, r9, r13)
            if (r15 != r10) goto L_0x00c5
            goto L_0x00cd
        L_0x00c5:
            if (r14 == 0) goto L_0x0119
            boolean r9 = kotlin.text.StringsKt.c0(r14, r11, r12, r9, r13)
            if (r9 != r10) goto L_0x0119
        L_0x00cd:
            r18 = 4
            r19 = 0
            java.lang.String r15 = " "
            java.lang.String r16 = ""
            r17 = 0
            java.lang.String r20 = kotlin.text.StringsKt.Q(r14, r15, r16, r17, r18, r19)
            java.lang.String[] r21 = new java.lang.String[]{r11}
            r24 = 6
            r25 = 0
            r22 = 0
            r23 = 0
            java.util.List r9 = kotlin.text.StringsKt.S0(r20, r21, r22, r23, r24, r25)
            kotlin.jvm.internal.Ref$BooleanRef r11 = new kotlin.jvm.internal.Ref$BooleanRef
            r11.<init>()
            java.util.LinkedHashMap r13 = new java.util.LinkedHashMap
            r13.<init>()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L_0x00fb:
            boolean r14 = r9.hasNext()
            if (r14 == 0) goto L_0x0116
            java.lang.Object r14 = r9.next()
            java.lang.String r14 = (java.lang.String) r14
            r13.putAll(r3)
            r13.put(r7, r14)
            boolean r14 = r0.n(r4, r13)
            if (r14 == 0) goto L_0x00fb
            r11.element = r10
            goto L_0x00fb
        L_0x0116:
            boolean r4 = r11.element
            goto L_0x011d
        L_0x0119:
            boolean r4 = r0.n(r4, r3)
        L_0x011d:
            boolean r7 = r0.m(r4)
            if (r7 == 0) goto L_0x013d
            com.transsion.ad.monopoly.intercept.a r4 = r26.c()
            if (r4 == 0) goto L_0x0138
            r5.L$0 = r0
            r5.label = r8
            java.lang.Object r4 = r4.b(r1, r2, r3, r5)
            if (r4 != r6) goto L_0x0134
            return r6
        L_0x0134:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r4 = (com.transsion.ad.monopoly.model.AdPlansHitResponse) r4
            if (r4 != 0) goto L_0x014e
        L_0x0138:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r4 = r0.e()
            goto L_0x014e
        L_0x013d:
            com.transsion.ad.monopoly.model.AdPlansHitResponse r1 = new com.transsion.ad.monopoly.model.AdPlansHitResponse
            if (r4 == 0) goto L_0x0146
            java.lang.String r0 = r26.k()
            goto L_0x014a
        L_0x0146:
            java.lang.String r0 = r26.l()
        L_0x014a:
            r1.<init>(r12, r0)
            r4 = r1
        L_0x014e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler.i(com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler, java.lang.String, com.transsion.ad.db.plan.MbAdDbPlans, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean n(String str, Map map) {
        Object obj;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            Result.Companion companion = Result.Companion;
            Object a11 = f51491d.computeIfAbsent(str, new i(new h()));
            Intrinsics.g(a11, "computeIfAbsent(...)");
            Serializable serializable = (Serializable) a11;
            HashMap hashMap = new HashMap(map);
            for (MatchResult a12 : Regex.findAll$default(f51490c, str, 0, 2, (Object) null)) {
                String str2 = (String) a12.a().get(1);
                if (!hashMap.containsKey(str2)) {
                    hashMap.put(str2, (Object) null);
                }
            }
            Object v11 = d.v(serializable, hashMap);
            Intrinsics.f(v11, "null cannot be cast to non-null type kotlin.Boolean");
            Boolean bool = (Boolean) v11;
            bool.booleanValue();
            obj = Result.m1constructorimpl(bool);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r22 = Result.m4exceptionOrNullimpl(obj);
        if (r22 != null) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.i("sampler", "Eval --> safeEval() --> it = " + r22 + " --> rule = " + str + " --> safeVars = " + map, true);
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final Serializable o(String str) {
        Intrinsics.h(str, "it");
        return d.d(str);
    }

    /* access modifiers changed from: private */
    public static final Serializable p(Function1 function1, Object obj) {
        return (Serializable) function1.invoke(obj);
    }

    public Object b(String str, MbAdDbPlans mbAdDbPlans, Map map, Continuation continuation) {
        return i(this, str, mbAdDbPlans, map, continuation);
    }

    public abstract String j(String str, MbAdDbPlans mbAdDbPlans, Map map);

    public abstract String k();

    public abstract String l();

    public abstract boolean m(boolean z10);
}
