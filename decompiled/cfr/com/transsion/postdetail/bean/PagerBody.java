/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PagerBody
implements Serializable {
    private String page;
    private Integer perPage;

    public PagerBody(String string2, Integer n8) {
        this.page = string2;
        this.perPage = n8;
    }

    public static /* synthetic */ PagerBody copy$default(PagerBody pagerBody, String string2, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = pagerBody.page;
        }
        if ((n9 &= 2) != 0) {
            n8 = pagerBody.perPage;
        }
        return pagerBody.copy(string2, n8);
    }

    public final String component1() {
        return this.page;
    }

    public final Integer component2() {
        return this.perPage;
    }

    public final PagerBody copy(String string2, Integer n8) {
        PagerBody pagerBody = new PagerBody(string2, n8);
        return pagerBody;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PagerBody;
        if (!bl2) {
            return false;
        }
        object = (PagerBody)object;
        Object object2 = this.page;
        String string2 = ((PagerBody)object).page;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.perPage;
        object = ((PagerBody)object).perPage;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getPage() {
        return this.page;
    }

    public final Integer getPerPage() {
        return this.perPage;
    }

    public int hashCode() {
        int n8;
        String string2 = this.page;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        Integer n10 = this.perPage;
        if (n10 != null) {
            n9 = ((Object)n10).hashCode();
        }
        return n8 + n9;
    }

    public final void setPage(String string2) {
        this.page = string2;
    }

    public final void setPerPage(Integer n8) {
        this.perPage = n8;
    }

    public String toString() {
        String string2 = this.page;
        Integer n8 = this.perPage;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PagerBody(page=");
        stringBuilder.append(string2);
        stringBuilder.append(", perPage=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

