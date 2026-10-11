/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message.model;

import java.io.Serializable;

public final class PagerEntity
implements Serializable {
    private final boolean hasMore;
    private final String nextPage;
    private final String page;
    private final int perPage;
    private final int totalCount;

    public PagerEntity() {
        String string2;
        this.nextPage = string2 = "";
        this.page = string2;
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

    public final int getPerPage() {
        return this.perPage;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }
}

