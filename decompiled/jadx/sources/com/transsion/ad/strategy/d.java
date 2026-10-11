package com.transsion.ad.strategy;

import com.tencent.mmkv.MMKV;
import com.transsion.ad.monopoly.model.MbAdPlansBean;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oi.a;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f51589a = new d();

    private d() {
    }

    private final List c() {
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            for (String upperCase : StringsKt.S0(b(), new String[]{","}, false, 0, 6, (Object) null)) {
                String upperCase2 = upperCase.toUpperCase(Locale.ROOT);
                Intrinsics.g(upperCase2, "toUpperCase(...)");
                arrayList.add(upperCase2);
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        return arrayList;
    }

    public final Map a(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("genre", str);
        return linkedHashMap;
    }

    public final String b() {
        String string = f.f51590a.c().getString("ad_plan_genre", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0061, code lost:
        if (r10 == null) goto L_0x0063;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(java.util.Map r10) {
        /*
            r9 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0012 }
            if (r10 == 0) goto L_0x0094
            java.lang.String r0 = "genre"
            java.lang.Object r0 = r10.get(r0)     // Catch:{ all -> 0x0012 }
            boolean r1 = r0 instanceof java.lang.String     // Catch:{ all -> 0x0012 }
            r2 = 0
            if (r1 == 0) goto L_0x0015
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0012 }
            goto L_0x0016
        L_0x0012:
            r10 = move-exception
            goto L_0x009e
        L_0x0015:
            r0 = r2
        L_0x0016:
            java.lang.String r1 = "toUpperCase(...)"
            if (r0 == 0) goto L_0x0025
            java.util.Locale r3 = java.util.Locale.ROOT     // Catch:{ all -> 0x0012 }
            java.lang.String r0 = r0.toUpperCase(r3)     // Catch:{ all -> 0x0012 }
            kotlin.jvm.internal.Intrinsics.g(r0, r1)     // Catch:{ all -> 0x0012 }
            r3 = r0
            goto L_0x0026
        L_0x0025:
            r3 = r2
        L_0x0026:
            if (r3 == 0) goto L_0x0035
            java.lang.String r4 = " "
            java.lang.String r5 = ""
            r7 = 4
            r8 = 0
            r6 = 0
            java.lang.String r0 = kotlin.text.StringsKt.Q(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0012 }
            r3 = r0
            goto L_0x0036
        L_0x0035:
            r3 = r2
        L_0x0036:
            if (r3 == 0) goto L_0x0047
            java.lang.String r0 = ","
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch:{ all -> 0x0012 }
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            java.util.List r0 = kotlin.text.StringsKt.S0(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0012 }
            goto L_0x0048
        L_0x0047:
            r0 = r2
        L_0x0048:
            java.lang.String r3 = "channelId"
            java.lang.Object r10 = r10.get(r3)     // Catch:{ all -> 0x0012 }
            boolean r3 = r10 instanceof java.lang.String     // Catch:{ all -> 0x0012 }
            if (r3 == 0) goto L_0x0055
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0012 }
            goto L_0x0056
        L_0x0055:
            r10 = r2
        L_0x0056:
            if (r10 == 0) goto L_0x0063
            java.util.Locale r3 = java.util.Locale.ROOT     // Catch:{ all -> 0x0012 }
            java.lang.String r10 = r10.toUpperCase(r3)     // Catch:{ all -> 0x0012 }
            kotlin.jvm.internal.Intrinsics.g(r10, r1)     // Catch:{ all -> 0x0012 }
            if (r10 != 0) goto L_0x0065
        L_0x0063:
            java.lang.String r10 = ""
        L_0x0065:
            if (r0 == 0) goto L_0x006d
            java.util.Collection r0 = (java.util.Collection) r0     // Catch:{ all -> 0x0012 }
            java.util.List r2 = kotlin.collections.CollectionsKt.U0(r0)     // Catch:{ all -> 0x0012 }
        L_0x006d:
            boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x0012 }
            if (r0 != 0) goto L_0x0078
            if (r2 == 0) goto L_0x0078
            r2.add(r10)     // Catch:{ all -> 0x0012 }
        L_0x0078:
            ti.k r10 = ti.k.f63663a     // Catch:{ all -> 0x0012 }
            if (r2 == 0) goto L_0x0084
            java.util.Collection r2 = (java.util.Collection) r2     // Catch:{ all -> 0x0012 }
            java.util.List r0 = kotlin.collections.CollectionsKt.U0(r2)     // Catch:{ all -> 0x0012 }
            if (r0 != 0) goto L_0x0089
        L_0x0084:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x0012 }
            r0.<init>()     // Catch:{ all -> 0x0012 }
        L_0x0089:
            com.transsion.ad.strategy.d r1 = f51589a     // Catch:{ all -> 0x0012 }
            java.util.List r1 = r1.c()     // Catch:{ all -> 0x0012 }
            boolean r10 = r10.a(r0, r1)     // Catch:{ all -> 0x0012 }
            goto L_0x0095
        L_0x0094:
            r10 = 0
        L_0x0095:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)     // Catch:{ all -> 0x0012 }
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)     // Catch:{ all -> 0x0012 }
            goto L_0x00a8
        L_0x009e:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.a(r10)
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)
        L_0x00a8:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r10)
            if (r0 != 0) goto L_0x00af
            goto L_0x00b1
        L_0x00af:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
        L_0x00b1:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.strategy.d.d(java.util.Map):boolean");
    }

    public final void e(MbAdPlansBean mbAdPlansBean) {
        String str;
        MMKV c11 = f.f51590a.c();
        String str2 = null;
        if (mbAdPlansBean != null) {
            str = mbAdPlansBean.getGenre();
        } else {
            str = null;
        }
        c11.putString("ad_plan_genre", str);
        a aVar = a.f62864a;
        String simpleName = d.class.getSimpleName();
        if (mbAdPlansBean != null) {
            str2 = mbAdPlansBean.getGenre();
        }
        a.c(aVar, simpleName + " --> saveGenre() --> genre = " + str2, 0, false, 6, (Object) null);
    }
}
