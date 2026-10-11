/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class GoogleSuggestResponse {
    private final String keyword;
    private final List suggestions;

    public GoogleSuggestResponse(String string2, List list2) {
        Intrinsics.h(string2, "keyword");
        Intrinsics.h(list2, "suggestions");
        this.keyword = string2;
        this.suggestions = list2;
    }

    public static /* synthetic */ GoogleSuggestResponse copy$default(GoogleSuggestResponse googleSuggestResponse, String string2, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = googleSuggestResponse.keyword;
        }
        if ((n8 &= 2) != 0) {
            list2 = googleSuggestResponse.suggestions;
        }
        return googleSuggestResponse.copy(string2, list2);
    }

    public final String component1() {
        return this.keyword;
    }

    public final List component2() {
        return this.suggestions;
    }

    public final GoogleSuggestResponse copy(String string2, List list2) {
        Intrinsics.h(string2, "keyword");
        Intrinsics.h(list2, "suggestions");
        GoogleSuggestResponse googleSuggestResponse = new GoogleSuggestResponse(string2, list2);
        return googleSuggestResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GoogleSuggestResponse;
        if (!bl2) {
            return false;
        }
        object = (GoogleSuggestResponse)object;
        Object object2 = this.keyword;
        String string2 = ((GoogleSuggestResponse)object).keyword;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.suggestions;
        object = ((GoogleSuggestResponse)object).suggestions;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final List getSuggestions() {
        return this.suggestions;
    }

    public int hashCode() {
        int n8 = this.keyword.hashCode() * 31;
        int n9 = ((Object)this.suggestions).hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.keyword;
        List list2 = this.suggestions;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GoogleSuggestResponse(keyword=");
        stringBuilder.append(string2);
        stringBuilder.append(", suggestions=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

