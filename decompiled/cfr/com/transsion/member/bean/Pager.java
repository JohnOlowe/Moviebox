/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Pager
implements Serializable {
    public static final int $stable = 8;
    private boolean hasMore;
    private String nextPage;
    private String page;
    private int perPage;

    public Pager(boolean bl, String string2, String string3, int n8) {
        this.hasMore = bl;
        this.nextPage = string2;
        this.page = string3;
        this.perPage = n8;
    }

    public /* synthetic */ Pager(boolean bl, String string2, String string3, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 4) != 0) {
            string3 = null;
        }
        this(bl, string2, string3, n8);
    }

    public static /* synthetic */ Pager copy$default(Pager pager, boolean bl, String string2, String string3, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = pager.hasMore;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = pager.nextPage;
        }
        if ((n10 = n9 & 4) != 0) {
            string3 = pager.page;
        }
        if ((n9 &= 8) != 0) {
            n8 = pager.perPage;
        }
        return pager.copy(bl, string2, string3, n8);
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final String component2() {
        return this.nextPage;
    }

    public final String component3() {
        return this.page;
    }

    public final int component4() {
        return this.perPage;
    }

    public final Pager copy(boolean bl, String string2, String string3, int n8) {
        Pager pager = new Pager(bl, string2, string3, n8);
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
        String string2 = this.nextPage;
        String string3 = ((Pager)object).nextPage;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.page;
        string3 = ((Pager)object).page;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.perPage;
        int n10 = ((Pager)object).perPage;
        if (n8 != n10) {
            return false;
        }
        return bl;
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

    public int hashCode() {
        int n8;
        int n9 = e.a(this.hasMore) * 31;
        String string2 = this.nextPage;
        int n10 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.page;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = this.perPage;
        return n9 + n8;
    }

    public final void setHasMore(boolean bl) {
        this.hasMore = bl;
    }

    public final void setNextPage(String string2) {
        this.nextPage = string2;
    }

    public final void setPage(String string2) {
        this.page = string2;
    }

    public final void setPerPage(int n8) {
        this.perPage = n8;
    }

    public String toString() {
        boolean bl = this.hasMore;
        String string2 = this.nextPage;
        String string3 = this.page;
        int n8 = this.perPage;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pager(hasMore=");
        stringBuilder.append(bl);
        stringBuilder.append(", nextPage=");
        stringBuilder.append(string2);
        stringBuilder.append(", page=");
        stringBuilder.append(string3);
        stringBuilder.append(", perPage=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

