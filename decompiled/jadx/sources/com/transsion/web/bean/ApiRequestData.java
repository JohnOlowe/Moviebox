package com.transsion.web.bean;

import androidx.annotation.Keep;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007HÆ\u0003J]\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/transsion/web/bean/ApiRequestData;", "", "host", "", "api", "methods", "headers", "", "queryParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getHost", "()Ljava/lang/String;", "getApi", "getMethods", "getHeaders", "()Ljava/util/Map;", "getQueryParams", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Web_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ApiRequestData {
    private final String api;
    private final Map<String, String> headers;
    private final String host;
    private final String methods;
    private final Map<String, Object> queryParams;

    public ApiRequestData() {
        this((String) null, (String) null, (String) null, (Map) null, (Map) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ApiRequestData copy$default(ApiRequestData apiRequestData, String str, String str2, String str3, Map<String, String> map, Map<String, Object> map2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = apiRequestData.host;
        }
        if ((i11 & 2) != 0) {
            str2 = apiRequestData.api;
        }
        String str4 = str2;
        if ((i11 & 4) != 0) {
            str3 = apiRequestData.methods;
        }
        String str5 = str3;
        if ((i11 & 8) != 0) {
            map = apiRequestData.headers;
        }
        Map<String, String> map3 = map;
        if ((i11 & 16) != 0) {
            map2 = apiRequestData.queryParams;
        }
        return apiRequestData.copy(str, str4, str5, map3, map2);
    }

    public final String component1() {
        return this.host;
    }

    public final String component2() {
        return this.api;
    }

    public final String component3() {
        return this.methods;
    }

    public final Map<String, String> component4() {
        return this.headers;
    }

    public final Map<String, Object> component5() {
        return this.queryParams;
    }

    public final ApiRequestData copy(String str, String str2, String str3, Map<String, String> map, Map<String, Object> map2) {
        return new ApiRequestData(str, str2, str3, map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApiRequestData)) {
            return false;
        }
        ApiRequestData apiRequestData = (ApiRequestData) obj;
        if (Intrinsics.c(this.host, apiRequestData.host) && Intrinsics.c(this.api, apiRequestData.api) && Intrinsics.c(this.methods, apiRequestData.methods) && Intrinsics.c(this.headers, apiRequestData.headers) && Intrinsics.c(this.queryParams, apiRequestData.queryParams)) {
            return true;
        }
        return false;
    }

    public final String getApi() {
        return this.api;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getMethods() {
        return this.methods;
    }

    public final Map<String, Object> getQueryParams() {
        return this.queryParams;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.host;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i16 = i11 * 31;
        String str2 = this.api;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        String str3 = this.methods;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        Map<String, String> map = this.headers;
        if (map == null) {
            i14 = 0;
        } else {
            i14 = map.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        Map<String, Object> map2 = this.queryParams;
        if (map2 != null) {
            i15 = map2.hashCode();
        }
        return i19 + i15;
    }

    public String toString() {
        String str = this.host;
        String str2 = this.api;
        String str3 = this.methods;
        Map<String, String> map = this.headers;
        Map<String, Object> map2 = this.queryParams;
        return "ApiRequestData(host=" + str + ", api=" + str2 + ", methods=" + str3 + ", headers=" + map + ", queryParams=" + map2 + ")";
    }

    public ApiRequestData(String str, String str2, String str3, Map<String, String> map, Map<String, Object> map2) {
        this.host = str;
        this.api = str2;
        this.methods = str3;
        this.headers = map;
        this.queryParams = map2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ApiRequestData(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.util.Map r8, java.util.Map r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.web.bean.ApiRequestData.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
