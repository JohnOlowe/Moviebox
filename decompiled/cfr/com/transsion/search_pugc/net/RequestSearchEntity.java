/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.net;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class RequestSearchEntity
implements Serializable {
    private String keyword;
    private int page;
    private int perPage;
    private int subjectType;

    public RequestSearchEntity(int n8, int n9, String string2) {
        Intrinsics.h(string2, "keyword");
        this.page = n8;
        this.perPage = n9;
        this.keyword = string2;
    }

    public RequestSearchEntity(int n8, int n9, String string2, int n10) {
        Intrinsics.h(string2, "keyword");
        this.page = n8;
        this.perPage = n9;
        this.keyword = string2;
        this.subjectType = n10;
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

    public final int getSubjectType() {
        return this.subjectType;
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

    public final void setSubjectType(int n8) {
        this.subjectType = n8;
    }
}

