/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.net;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public final class GoogleSuggestConfig {
    private final Map headers;
    private final Map queryParams;

    public GoogleSuggestConfig(Map map2, Map map3) {
        this.headers = map2;
        this.queryParams = map3;
    }

    public static /* synthetic */ GoogleSuggestConfig copy$default(GoogleSuggestConfig googleSuggestConfig, Map map2, Map map3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            map2 = googleSuggestConfig.headers;
        }
        if ((n8 &= 2) != 0) {
            map3 = googleSuggestConfig.queryParams;
        }
        return googleSuggestConfig.copy(map2, map3);
    }

    public final Map component1() {
        return this.headers;
    }

    public final Map component2() {
        return this.queryParams;
    }

    public final GoogleSuggestConfig copy(Map map2, Map map3) {
        GoogleSuggestConfig googleSuggestConfig = new GoogleSuggestConfig(map2, map3);
        return googleSuggestConfig;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GoogleSuggestConfig;
        if (!bl2) {
            return false;
        }
        object = (GoogleSuggestConfig)object;
        Map map2 = this.headers;
        Map map3 = ((GoogleSuggestConfig)object).headers;
        bl2 = Intrinsics.c(map2, map3);
        if (!bl2) {
            return false;
        }
        map2 = this.queryParams;
        object = ((GoogleSuggestConfig)object).queryParams;
        boolean bl3 = Intrinsics.c(map2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Map getHeaders() {
        return this.headers;
    }

    public final Map getQueryParams() {
        return this.queryParams;
    }

    public int hashCode() {
        int n8;
        Map map2 = this.headers;
        int n9 = 0;
        if (map2 == null) {
            n8 = 0;
            map2 = null;
        } else {
            n8 = ((Object)map2).hashCode();
        }
        n8 *= 31;
        Map map3 = this.queryParams;
        if (map3 != null) {
            n9 = ((Object)map3).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        Map map2 = this.headers;
        Map map3 = this.queryParams;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GoogleSuggestConfig(headers=");
        stringBuilder.append(map2);
        stringBuilder.append(", queryParams=");
        stringBuilder.append(map3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

