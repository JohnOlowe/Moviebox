/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PagerEntity
implements Serializable {
    private int count;
    private boolean hasMore;
    private String nextPage;
    private String page;
    private int totalCount;

    public PagerEntity() {
        String string2;
        this.page = string2 = "";
        this.nextPage = string2;
    }

    public final int getCount() {
        return this.count;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextPage() {
        return this.nextPage;
    }

    public final String getPage() {
        return this.page;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final void setCount(int n8) {
        this.count = n8;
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

    public final void setTotalCount(int n8) {
        this.totalCount = n8;
    }
}

