/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.net;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HashTagListRequest {
    public static final int $stable = 8;
    private final int page;
    private final int perPage;
    private final String sort;
    private final int tabId;
    private final List ugcVideoHasTags;
    private final String ugcVideoId;

    public HashTagListRequest(int n8, int n9, List list2, String string2, int n10, String string3) {
        Intrinsics.h(string3, "sort");
        this.page = n8;
        this.perPage = n9;
        this.ugcVideoHasTags = list2;
        this.ugcVideoId = string2;
        this.tabId = n10;
        this.sort = string3;
    }

    public /* synthetic */ HashTagListRequest(int n8, int n9, List list2, String string2, int n10, String string3, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        int n12;
        int n13 = n11 & 4;
        List list3 = n13 != 0 ? null : list2;
        n13 = n11 & 8;
        String string4 = n13 != 0 ? null : string2;
        n13 = n11 & 0x10;
        if (n13 != 0) {
            n13 = 0;
            n12 = 0;
        } else {
            n12 = n10;
        }
        this(n8, n9, list3, string4, n12, string3);
    }

    public static /* synthetic */ HashTagListRequest copy$default(HashTagListRequest hashTagListRequest, int n8, int n9, List list2, String string2, int n10, String string3, int n11, Object object) {
        int n12 = n11 & 1;
        if (n12 != 0) {
            n8 = hashTagListRequest.page;
        }
        if ((n12 = n11 & 2) != 0) {
            n9 = hashTagListRequest.perPage;
        }
        n12 = n9;
        n9 = n11 & 4;
        if (n9 != 0) {
            list2 = hashTagListRequest.ugcVideoHasTags;
        }
        List list3 = list2;
        n9 = n11 & 8;
        if (n9 != 0) {
            string2 = hashTagListRequest.ugcVideoId;
        }
        String string4 = string2;
        n9 = n11 & 0x10;
        if (n9 != 0) {
            n10 = hashTagListRequest.tabId;
        }
        int n13 = n10;
        n9 = n11 & 0x20;
        if (n9 != 0) {
            string3 = hashTagListRequest.sort;
        }
        String string5 = string3;
        string3 = string4;
        n11 = n13;
        return hashTagListRequest.copy(n8, n12, list3, string4, n13, string5);
    }

    public final int component1() {
        return this.page;
    }

    public final int component2() {
        return this.perPage;
    }

    public final List component3() {
        return this.ugcVideoHasTags;
    }

    public final String component4() {
        return this.ugcVideoId;
    }

    public final int component5() {
        return this.tabId;
    }

    public final String component6() {
        return this.sort;
    }

    public final HashTagListRequest copy(int n8, int n9, List list2, String string2, int n10, String string3) {
        Intrinsics.h(string3, "sort");
        HashTagListRequest hashTagListRequest = new HashTagListRequest(n8, n9, list2, string2, n10, string3);
        return hashTagListRequest;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HashTagListRequest;
        if (n8 == 0) {
            return false;
        }
        object = (HashTagListRequest)object;
        n8 = this.page;
        int n9 = ((HashTagListRequest)object).page;
        if (n8 != n9) {
            return false;
        }
        n8 = this.perPage;
        n9 = ((HashTagListRequest)object).perPage;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.ugcVideoHasTags;
        Object object3 = ((HashTagListRequest)object).ugcVideoHasTags;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.ugcVideoId;
        object3 = ((HashTagListRequest)object).ugcVideoId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.tabId;
        n9 = ((HashTagListRequest)object).tabId;
        if (n8 != n9) {
            return false;
        }
        object2 = this.sort;
        object = ((HashTagListRequest)object).sort;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final String getSort() {
        return this.sort;
    }

    public final int getTabId() {
        return this.tabId;
    }

    public final List getUgcVideoHasTags() {
        return this.ugcVideoHasTags;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public int hashCode() {
        int n8 = this.page * 31;
        int n9 = this.perPage;
        n8 = (n8 + n9) * 31;
        Object object = this.ugcVideoHasTags;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.ugcVideoId;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        n8 = (n8 + n10) * 31;
        n9 = this.tabId;
        n8 = (n8 + n9) * 31;
        n9 = this.sort.hashCode();
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.page;
        int n9 = this.perPage;
        List list2 = this.ugcVideoHasTags;
        String string2 = this.ugcVideoId;
        int n10 = this.tabId;
        String string3 = this.sort;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HashTagListRequest(page=");
        stringBuilder.append(n8);
        stringBuilder.append(", perPage=");
        stringBuilder.append(n9);
        stringBuilder.append(", ugcVideoHasTags=");
        stringBuilder.append(list2);
        stringBuilder.append(", ugcVideoId=");
        stringBuilder.append(string2);
        stringBuilder.append(", tabId=");
        stringBuilder.append(n10);
        stringBuilder.append(", sort=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

