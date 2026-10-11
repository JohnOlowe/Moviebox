package com.transsion.ad.strategy;

import android.net.Uri;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class AdUrlParameterManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AdUrlParameterManager f51571a = new AdUrlParameterManager();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/ad/strategy/AdUrlParameterManager$UrlParameterReplaceEnum;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "GAID", "CUSTOM_USER_ID", "TIME_STAMP", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum UrlParameterReplaceEnum {
        GAID("GAID"),
        CUSTOM_USER_ID("CUSTOM_USER_ID"),
        TIME_STAMP("TIME_STAMP");
        
        private final String value;

        static {
            UrlParameterReplaceEnum[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        private UrlParameterReplaceEnum(String str) {
            this.value = str;
        }

        public static EnumEntries<UrlParameterReplaceEnum> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f51572a;

        /* renamed from: b  reason: collision with root package name */
        private final String f51573b;

        /* renamed from: c  reason: collision with root package name */
        private final String f51574c;

        public a(String str, String str2, String str3) {
            Intrinsics.h(str, "key");
            Intrinsics.h(str2, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            Intrinsics.h(str3, NativeComponentConstants.KEY_COMPONENT_TYPE);
            this.f51572a = str;
            this.f51573b = str2;
            this.f51574c = str3;
        }

        public final String a() {
            return this.f51572a;
        }

        public final String b() {
            return this.f51574c;
        }

        public final String c() {
            return this.f51573b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f51572a, aVar.f51572a) && Intrinsics.c(this.f51573b, aVar.f51573b) && Intrinsics.c(this.f51574c, aVar.f51574c)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((this.f51572a.hashCode() * 31) + this.f51573b.hashCode()) * 31) + this.f51574c.hashCode();
        }

        public String toString() {
            String str = this.f51572a;
            String str2 = this.f51573b;
            String str3 = this.f51574c;
            return "UrlParameterReplaceEntity(key=" + str + ", value=" + str2 + ", type=" + str3 + ")";
        }
    }

    private AdUrlParameterManager() {
    }

    public final boolean a(String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            boolean z10 = false;
            if (str != null) {
                if (str.length() != 0) {
                    String queryParameter = Uri.parse(str).getQueryParameter("mb_system_browser");
                    if (queryParameter != null && StringsKt.H(queryParameter, "true", true)) {
                        z10 = true;
                    }
                    obj = Result.m1constructorimpl(Boolean.valueOf(z10));
                    if (Result.m4exceptionOrNullimpl(obj) != null) {
                        obj = Boolean.FALSE;
                    }
                    return ((Boolean) obj).booleanValue();
                }
            }
            return false;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.h(r13, r0)
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x007d }
            boolean r0 = android.text.TextUtils.isEmpty(r13)     // Catch:{ all -> 0x007d }
            if (r0 == 0) goto L_0x000e
            return r13
        L_0x000e:
            com.transsion.ad.scene.b r0 = com.transsion.ad.scene.b.f51560a     // Catch:{ all -> 0x007d }
            java.util.List r0 = r0.g()     // Catch:{ all -> 0x007d }
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x007d }
            if (r1 == 0) goto L_0x001b
            return r13
        L_0x001b:
            android.net.Uri r1 = android.net.Uri.parse(r13)     // Catch:{ all -> 0x007d }
            java.lang.String r2 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)     // Catch:{ all -> 0x007d }
            java.util.Set r2 = r1.getQueryParameterNames()     // Catch:{ all -> 0x007d }
            r3 = r0
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch:{ all -> 0x007d }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x007d }
            r4 = r13
        L_0x0030:
            boolean r5 = r3.hasNext()     // Catch:{ all -> 0x007d }
            if (r5 == 0) goto L_0x00ba
            java.lang.Object r5 = r3.next()     // Catch:{ all -> 0x007d }
            com.transsion.ad.strategy.AdUrlParameterManager$a r5 = (com.transsion.ad.strategy.AdUrlParameterManager.a) r5     // Catch:{ all -> 0x007d }
            java.lang.String r6 = r5.a()     // Catch:{ all -> 0x007d }
            boolean r6 = r2.contains(r6)     // Catch:{ all -> 0x007d }
            if (r6 == 0) goto L_0x0030
            java.lang.String r6 = r5.a()     // Catch:{ all -> 0x007d }
            java.lang.String r6 = r1.getQueryParameter(r6)     // Catch:{ all -> 0x007d }
            java.lang.String r7 = r5.c()     // Catch:{ all -> 0x007d }
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)     // Catch:{ all -> 0x007d }
            if (r6 == 0) goto L_0x0030
            java.lang.String r6 = r5.b()     // Catch:{ all -> 0x007d }
            com.transsion.ad.strategy.AdUrlParameterManager$UrlParameterReplaceEnum r7 = com.transsion.ad.strategy.AdUrlParameterManager.UrlParameterReplaceEnum.GAID     // Catch:{ all -> 0x007d }
            java.lang.String r7 = r7.getValue()     // Catch:{ all -> 0x007d }
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r6, r7)     // Catch:{ all -> 0x007d }
            if (r7 == 0) goto L_0x007f
            java.lang.String r5 = r5.c()     // Catch:{ all -> 0x007d }
            java.lang.String r6 = com.cloud.sdk.commonutil.util.DeviceUtil.e()     // Catch:{ all -> 0x007d }
            java.lang.String r7 = "getGAId(...)"
            kotlin.jvm.internal.Intrinsics.g(r6, r7)     // Catch:{ all -> 0x007d }
            r8 = 4
            r9 = 0
            r7 = 0
            java.lang.String r4 = kotlin.text.StringsKt.Q(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x007d }
            goto L_0x0030
        L_0x007d:
            r14 = move-exception
            goto L_0x00eb
        L_0x007f:
            com.transsion.ad.strategy.AdUrlParameterManager$UrlParameterReplaceEnum r7 = com.transsion.ad.strategy.AdUrlParameterManager.UrlParameterReplaceEnum.CUSTOM_USER_ID     // Catch:{ all -> 0x007d }
            java.lang.String r7 = r7.getValue()     // Catch:{ all -> 0x007d }
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r6, r7)     // Catch:{ all -> 0x007d }
            if (r7 == 0) goto L_0x0099
            java.lang.String r5 = r5.c()     // Catch:{ all -> 0x007d }
            java.lang.String r6 = "custom_use_id_ashdjhv1234dhb"
            r8 = 4
            r9 = 0
            r7 = 0
            java.lang.String r4 = kotlin.text.StringsKt.Q(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x007d }
            goto L_0x0030
        L_0x0099:
            com.transsion.ad.strategy.AdUrlParameterManager$UrlParameterReplaceEnum r7 = com.transsion.ad.strategy.AdUrlParameterManager.UrlParameterReplaceEnum.TIME_STAMP     // Catch:{ all -> 0x007d }
            java.lang.String r7 = r7.getValue()     // Catch:{ all -> 0x007d }
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)     // Catch:{ all -> 0x007d }
            if (r6 == 0) goto L_0x0030
            java.lang.String r5 = r5.c()     // Catch:{ all -> 0x007d }
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x007d }
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x007d }
            r8 = 4
            r9 = 0
            r7 = 0
            java.lang.String r4 = kotlin.text.StringsKt.Q(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x007d }
            goto L_0x0030
        L_0x00ba:
            oi.a r5 = oi.a.f62864a     // Catch:{ all -> 0x007d }
            if (r14 != 0) goto L_0x00c0
            java.lang.String r14 = ""
        L_0x00c0:
            r6 = r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x007d }
            r14.<init>()     // Catch:{ all -> 0x007d }
            java.lang.String r1 = "AdUrlParameterReplaceManager --> replaceParameter() --> url = "
            r14.append(r1)     // Catch:{ all -> 0x007d }
            r14.append(r13)     // Catch:{ all -> 0x007d }
            java.lang.String r1 = " --> replaceList = "
            r14.append(r1)     // Catch:{ all -> 0x007d }
            r14.append(r0)     // Catch:{ all -> 0x007d }
            java.lang.String r0 = " --> newUrl = "
            r14.append(r0)     // Catch:{ all -> 0x007d }
            r14.append(r4)     // Catch:{ all -> 0x007d }
            java.lang.String r7 = r14.toString()     // Catch:{ all -> 0x007d }
            r10 = 12
            r11 = 0
            r8 = 0
            r9 = 0
            oi.a.o(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x007d }
            return r4
        L_0x00eb:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r14 = kotlin.ResultKt.a(r14)
            java.lang.Object r14 = kotlin.Result.m1constructorimpl(r14)
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r14)
            if (r0 != 0) goto L_0x00fc
            r13 = r14
        L_0x00fc:
            java.lang.String r13 = (java.lang.String) r13
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.strategy.AdUrlParameterManager.b(java.lang.String, java.lang.String):java.lang.String");
    }
}
