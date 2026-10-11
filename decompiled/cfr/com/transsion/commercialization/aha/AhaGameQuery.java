/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class AhaGameQuery
implements Serializable {
    private int pageNum;
    private int pageSize;

    public AhaGameQuery() {
        this(0, 0, 3, null);
    }

    public AhaGameQuery(int n8, int n9) {
        this.pageNum = n8;
        this.pageSize = n9;
    }

    public /* synthetic */ AhaGameQuery(int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = 0;
        }
        if ((n10 &= 2) != 0) {
            n9 = 10;
        }
        this(n8, n9);
    }

    public static /* synthetic */ AhaGameQuery copy$default(AhaGameQuery ahaGameQuery, int n8, int n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = ahaGameQuery.pageNum;
        }
        if ((n10 &= 2) != 0) {
            n9 = ahaGameQuery.pageSize;
        }
        return ahaGameQuery.copy(n8, n9);
    }

    public final int component1() {
        return this.pageNum;
    }

    public final int component2() {
        return this.pageSize;
    }

    public final AhaGameQuery copy(int n8, int n9) {
        AhaGameQuery ahaGameQuery = new AhaGameQuery(n8, n9);
        return ahaGameQuery;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof AhaGameQuery;
        if (n8 == 0) {
            return false;
        }
        object = (AhaGameQuery)object;
        n8 = this.pageNum;
        int n9 = ((AhaGameQuery)object).pageNum;
        if (n8 != n9) {
            return false;
        }
        n8 = this.pageSize;
        int n10 = ((AhaGameQuery)object).pageSize;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        int n8 = this.pageNum * 31;
        int n9 = this.pageSize;
        return n8 + n9;
    }

    public final void setPageNum(int n8) {
        this.pageNum = n8;
    }

    public final void setPageSize(int n8) {
        this.pageSize = n8;
    }

    public String toString() {
        int n8 = this.pageNum;
        int n9 = this.pageSize;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AhaGameQuery(pageNum=");
        stringBuilder.append(n8);
        stringBuilder.append(", pageSize=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

