/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.task.compare;

import com.transsion.lib_web.download_render.data.PageData;
import kotlin.jvm.internal.Intrinsics;

public final class CompareRequest {
    private final PageData localPageData;
    private final PageData remotePageData;

    public CompareRequest(PageData pageData, PageData pageData2) {
        Intrinsics.h(pageData, "localPageData");
        Intrinsics.h(pageData2, "remotePageData");
        this.localPageData = pageData;
        this.remotePageData = pageData2;
    }

    public static /* synthetic */ CompareRequest copy$default(CompareRequest compareRequest, PageData pageData, PageData pageData2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pageData = compareRequest.localPageData;
        }
        if ((n8 &= 2) != 0) {
            pageData2 = compareRequest.remotePageData;
        }
        return compareRequest.copy(pageData, pageData2);
    }

    public final PageData component1() {
        return this.localPageData;
    }

    public final PageData component2() {
        return this.remotePageData;
    }

    public final CompareRequest copy(PageData pageData, PageData pageData2) {
        Intrinsics.h(pageData, "localPageData");
        Intrinsics.h(pageData2, "remotePageData");
        CompareRequest compareRequest = new CompareRequest(pageData, pageData2);
        return compareRequest;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CompareRequest;
        if (!bl2) {
            return false;
        }
        object = (CompareRequest)object;
        PageData pageData = this.localPageData;
        PageData pageData2 = ((CompareRequest)object).localPageData;
        bl2 = Intrinsics.c(pageData, pageData2);
        if (!bl2) {
            return false;
        }
        pageData = this.remotePageData;
        object = ((CompareRequest)object).remotePageData;
        boolean bl3 = Intrinsics.c(pageData, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final PageData getLocalPageData() {
        return this.localPageData;
    }

    public final PageData getRemotePageData() {
        return this.remotePageData;
    }

    public int hashCode() {
        int n8 = this.localPageData.hashCode() * 31;
        int n9 = this.remotePageData.hashCode();
        return n8 + n9;
    }

    public String toString() {
        PageData pageData = this.localPageData;
        PageData pageData2 = this.remotePageData;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CompareRequest(localPageData=");
        stringBuilder.append(pageData);
        stringBuilder.append(", remotePageData=");
        stringBuilder.append(pageData2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

