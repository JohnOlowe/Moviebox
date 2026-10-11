/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class Pager
implements Serializable {
    private final boolean hasMore;
    private final int nextPage;
    private final int page;
    private final int perPage;
    private final int totalCount;

    public Pager(boolean bl, int n8, int n9, int n10, int n11) {
        this.hasMore = bl;
        this.nextPage = n8;
        this.page = n9;
        this.perPage = n10;
        this.totalCount = n11;
    }

    public static /* synthetic */ Pager copy$default(Pager pager, boolean bl, int n8, int n9, int n10, int n11, int n12, Object object) {
        int n13 = n12 & 1;
        if (n13 != 0) {
            bl = pager.hasMore;
        }
        if ((n13 = n12 & 2) != 0) {
            n8 = pager.nextPage;
        }
        n13 = n8;
        n8 = n12 & 4;
        if (n8 != 0) {
            n9 = pager.page;
        }
        int n14 = n9;
        n8 = n12 & 8;
        if (n8 != 0) {
            n10 = pager.perPage;
        }
        int n15 = n10;
        n8 = n12 & 0x10;
        if (n8 != 0) {
            n11 = pager.totalCount;
        }
        int n16 = n11;
        n9 = bl ? 1 : 0;
        n10 = n13;
        n11 = n14;
        n12 = n15;
        n13 = n16;
        return pager.copy(bl, n10, n14, n15, n16);
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final int component2() {
        return this.nextPage;
    }

    public final int component3() {
        return this.page;
    }

    public final int component4() {
        return this.perPage;
    }

    public final int component5() {
        return this.totalCount;
    }

    public final Pager copy(boolean bl, int n8, int n9, int n10, int n11) {
        Pager pager = new Pager(bl, n8, n9, n10, n11);
        return pager;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof Pager;
        if (n8 == 0) {
            return false;
        }
        object = (Pager)object;
        n8 = this.hasMore;
        int n9 = ((Pager)object).hasMore;
        if (n8 != n9) {
            return false;
        }
        n8 = this.nextPage;
        n9 = ((Pager)object).nextPage;
        if (n8 != n9) {
            return false;
        }
        n8 = this.page;
        n9 = ((Pager)object).page;
        if (n8 != n9) {
            return false;
        }
        n8 = this.perPage;
        n9 = ((Pager)object).perPage;
        if (n8 != n9) {
            return false;
        }
        n8 = this.totalCount;
        int n10 = ((Pager)object).totalCount;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getNextPage() {
        return this.nextPage;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        int n8 = e.a(this.hasMore) * 31;
        int n9 = this.nextPage;
        n8 = (n8 + n9) * 31;
        n9 = this.page;
        n8 = (n8 + n9) * 31;
        n9 = this.perPage;
        n8 = (n8 + n9) * 31;
        n9 = this.totalCount;
        return n8 + n9;
    }

    public String toString() {
        boolean bl = this.hasMore;
        int n8 = this.nextPage;
        int n9 = this.page;
        int n10 = this.perPage;
        int n11 = this.totalCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pager(hasMore=");
        stringBuilder.append(bl);
        stringBuilder.append(", nextPage=");
        stringBuilder.append(n8);
        stringBuilder.append(", page=");
        stringBuilder.append(n9);
        stringBuilder.append(", perPage=");
        stringBuilder.append(n10);
        stringBuilder.append(", totalCount=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

