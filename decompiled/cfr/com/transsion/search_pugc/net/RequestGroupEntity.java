/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.net;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class RequestGroupEntity
implements Serializable {
    private String page;

    public RequestGroupEntity(String string2) {
        Intrinsics.h(string2, "page");
        this.page = string2;
    }

    public final String getPage() {
        return this.page;
    }

    public final void setPage(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.page = string2;
    }
}

