/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.net;

import kotlin.jvm.internal.Intrinsics;

public final class RequestSearchResultEntity {
    private String keyword;
    private int page;
    private int perPage;
    private String tabId;

    public RequestSearchResultEntity(int n8, int n9, String string2) {
        Intrinsics.h(string2, "keyword");
        this.tabId = "";
        this.page = n8;
        this.perPage = n9;
        this.keyword = string2;
    }

    public RequestSearchResultEntity(int n8, int n9, String string2, String string3) {
        Intrinsics.h(string2, "tabId");
        Intrinsics.h(string3, "keyword");
        this.tabId = "";
        this.page = n8;
        this.perPage = n9;
        this.keyword = string3;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final void setKeyword(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.keyword = string2;
    }

    public final void setPage(int n8) {
        this.page = n8;
    }

    public final void setPerPage(int n8) {
        this.perPage = n8;
    }

    public final void setTabId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.tabId = string2;
    }
}

