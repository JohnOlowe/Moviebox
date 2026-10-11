/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.bean;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ApiRequestData {
    private final String api;
    private final Map headers;
    private final String host;
    private final String methods;
    private final Map queryParams;

    public ApiRequestData() {
        this(null, null, null, null, null, 31, null);
    }

    public ApiRequestData(String string2, String string3, String string4, Map map2, Map map3) {
        this.host = string2;
        this.api = string3;
        this.methods = string4;
        this.headers = map2;
        this.queryParams = map3;
    }

    public /* synthetic */ ApiRequestData(String object, String object2, String string2, Map object3, Map map2, int n8, DefaultConstructorMarker object4) {
        Map map3;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object4 = null;
        } else {
            object4 = object;
        }
        int n10 = n8 & 2;
        Object object5 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string3 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        Object object6 = n10 != 0 ? null : object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            map3 = null;
        } else {
            map3 = map2;
        }
        object = this;
        object2 = object4;
        string2 = object5;
        object3 = string3;
        map2 = object6;
        this((String)object4, (String)object5, string3, (Map)object6, map3);
    }

    public static /* synthetic */ ApiRequestData copy$default(ApiRequestData apiRequestData, String string2, String object, String string3, Map object2, Map object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = apiRequestData.host;
        }
        if ((n9 = n8 & 2) != 0) {
            object = apiRequestData.api;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = apiRequestData.methods;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = apiRequestData.headers;
        }
        Map map2 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = apiRequestData.queryParams;
        }
        Map map3 = object3;
        object = apiRequestData;
        string3 = string2;
        object2 = object4;
        object3 = string4;
        object4 = map3;
        return apiRequestData.copy(string2, (String)object2, string4, map2, map3);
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

    public final Map component4() {
        return this.headers;
    }

    public final Map component5() {
        return this.queryParams;
    }

    public final ApiRequestData copy(String string2, String string3, String string4, Map map2, Map map3) {
        ApiRequestData apiRequestData = new ApiRequestData(string2, string3, string4, map2, map3);
        return apiRequestData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ApiRequestData;
        if (!bl2) {
            return false;
        }
        object = (ApiRequestData)object;
        Object object2 = this.host;
        Object object3 = ((ApiRequestData)object).host;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.api;
        object3 = ((ApiRequestData)object).api;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.methods;
        object3 = ((ApiRequestData)object).methods;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.headers;
        object3 = ((ApiRequestData)object).headers;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.queryParams;
        object = ((ApiRequestData)object).queryParams;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getApi() {
        return this.api;
    }

    public final Map getHeaders() {
        return this.headers;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getMethods() {
        return this.methods;
    }

    public final Map getQueryParams() {
        return this.queryParams;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.host;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.api;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.methods;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.headers;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.queryParams;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.host;
        String string3 = this.api;
        String string4 = this.methods;
        Map map2 = this.headers;
        Map map3 = this.queryParams;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ApiRequestData(host=");
        stringBuilder.append(string2);
        stringBuilder.append(", api=");
        stringBuilder.append(string3);
        stringBuilder.append(", methods=");
        stringBuilder.append(string4);
        stringBuilder.append(", headers=");
        stringBuilder.append(map2);
        stringBuilder.append(", queryParams=");
        stringBuilder.append(map3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

