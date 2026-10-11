/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PagerEntity
implements Serializable {
    private boolean hasMore;
    private String nextPage = "0";
    private String page = "1";
    private int perPage = 10;
    private int totalCount;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextPage() {
        return this.nextPage;
    }

    public final String getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final void setHasMore(boolean bl) {
        this.hasMore = bl;
    }

    public final void setNextPage(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.nextPage = string2;
    }

    public final void setPage(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.page = string2;
    }

    public final void setPerPage(int n8) {
        this.perPage = n8;
    }

    public final void setTotalCount(int n8) {
        this.totalCount = n8;
    }
}

