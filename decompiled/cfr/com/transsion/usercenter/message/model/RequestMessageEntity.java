/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class RequestMessageEntity
implements Serializable {
    private String page;
    private int perPage;
    private String type;

    public RequestMessageEntity(String string2, int n8, String string3) {
        String string4;
        Intrinsics.h(string2, "page");
        Intrinsics.h(string3, "type");
        this.page = string4 = "";
        this.type = string4;
        this.page = string2 = string2.toString();
        this.perPage = n8;
        this.type = string3;
    }

    public final String getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final String getType() {
        return this.type;
    }

    public final void setPage(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.page = string2;
    }

    public final void setPerPage(int n8) {
        this.perPage = n8;
    }

    public final void setType(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.type = string2;
    }
}

