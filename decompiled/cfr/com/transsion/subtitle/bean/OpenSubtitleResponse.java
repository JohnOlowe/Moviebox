/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class OpenSubtitleResponse {
    private final List data;
    private final int page;
    private final int perPage;
    private final int totalCount;
    private final int totalPages;

    public OpenSubtitleResponse(int n8, int n9, int n10, int n11, List list2) {
        this.totalPages = n8;
        this.totalCount = n9;
        this.perPage = n10;
        this.page = n11;
        this.data = list2;
    }

    public static /* synthetic */ OpenSubtitleResponse copy$default(OpenSubtitleResponse openSubtitleResponse, int n8, int n9, int n10, int n11, List list2, int n12, Object object) {
        int n13 = n12 & 1;
        if (n13 != 0) {
            n8 = openSubtitleResponse.totalPages;
        }
        if ((n13 = n12 & 2) != 0) {
            n9 = openSubtitleResponse.totalCount;
        }
        n13 = n9;
        n9 = n12 & 4;
        if (n9 != 0) {
            n10 = openSubtitleResponse.perPage;
        }
        int n14 = n10;
        n9 = n12 & 8;
        if (n9 != 0) {
            n11 = openSubtitleResponse.page;
        }
        int n15 = n11;
        n9 = n12 & 0x10;
        if (n9 != 0) {
            list2 = openSubtitleResponse.data;
        }
        n10 = n8;
        n11 = n13;
        n12 = n15;
        return openSubtitleResponse.copy(n8, n13, n14, n15, list2);
    }

    public final int component1() {
        return this.totalPages;
    }

    public final int component2() {
        return this.totalCount;
    }

    public final int component3() {
        return this.perPage;
    }

    public final int component4() {
        return this.page;
    }

    public final List component5() {
        return this.data;
    }

    public final OpenSubtitleResponse copy(int n8, int n9, int n10, int n11, List list2) {
        OpenSubtitleResponse openSubtitleResponse = new OpenSubtitleResponse(n8, n9, n10, n11, list2);
        return openSubtitleResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof OpenSubtitleResponse;
        if (n8 == 0) {
            return false;
        }
        object = (OpenSubtitleResponse)object;
        n8 = this.totalPages;
        int n9 = ((OpenSubtitleResponse)object).totalPages;
        if (n8 != n9) {
            return false;
        }
        n8 = this.totalCount;
        n9 = ((OpenSubtitleResponse)object).totalCount;
        if (n8 != n9) {
            return false;
        }
        n8 = this.perPage;
        n9 = ((OpenSubtitleResponse)object).perPage;
        if (n8 != n9) {
            return false;
        }
        n8 = this.page;
        n9 = ((OpenSubtitleResponse)object).page;
        if (n8 != n9) {
            return false;
        }
        List list2 = this.data;
        object = ((OpenSubtitleResponse)object).data;
        boolean bl2 = Intrinsics.c(list2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final List getData() {
        return this.data;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final int getTotalPages() {
        return this.totalPages;
    }

    public int hashCode() {
        int n8 = this.totalPages * 31;
        int n9 = this.totalCount;
        n8 = (n8 + n9) * 31;
        n9 = this.perPage;
        n8 = (n8 + n9) * 31;
        n9 = this.page;
        n8 = (n8 + n9) * 31;
        List list2 = this.data;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.totalPages;
        int n9 = this.totalCount;
        int n10 = this.perPage;
        int n11 = this.page;
        List list2 = this.data;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OpenSubtitleResponse(totalPages=");
        stringBuilder.append(n8);
        stringBuilder.append(", totalCount=");
        stringBuilder.append(n9);
        stringBuilder.append(", perPage=");
        stringBuilder.append(n10);
        stringBuilder.append(", page=");
        stringBuilder.append(n11);
        stringBuilder.append(", data=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

