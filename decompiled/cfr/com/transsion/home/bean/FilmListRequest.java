/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import kotlin.jvm.internal.Intrinsics;

public final class FilmListRequest {
    public static final int $stable;
    private final int page;
    private final int perPage;
    private final String type;

    public FilmListRequest(String string2, int n8, int n9) {
        Intrinsics.h(string2, "type");
        this.type = string2;
        this.page = n8;
        this.perPage = n9;
    }

    public static /* synthetic */ FilmListRequest copy$default(FilmListRequest filmListRequest, String string2, int n8, int n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = filmListRequest.type;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = filmListRequest.page;
        }
        if ((n10 &= 4) != 0) {
            n9 = filmListRequest.perPage;
        }
        return filmListRequest.copy(string2, n8, n9);
    }

    public final String component1() {
        return this.type;
    }

    public final int component2() {
        return this.page;
    }

    public final int component3() {
        return this.perPage;
    }

    public final FilmListRequest copy(String string2, int n8, int n9) {
        Intrinsics.h(string2, "type");
        FilmListRequest filmListRequest = new FilmListRequest(string2, n8, n9);
        return filmListRequest;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof FilmListRequest;
        if (n8 == 0) {
            return false;
        }
        object = (FilmListRequest)object;
        String string2 = this.type;
        String string3 = ((FilmListRequest)object).type;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.page;
        int n9 = ((FilmListRequest)object).page;
        if (n8 != n9) {
            return false;
        }
        n8 = this.perPage;
        int n10 = ((FilmListRequest)object).perPage;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8 = this.type.hashCode() * 31;
        int n9 = this.page;
        n8 = (n8 + n9) * 31;
        n9 = this.perPage;
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.type;
        int n8 = this.page;
        int n9 = this.perPage;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilmListRequest(type=");
        stringBuilder.append(string2);
        stringBuilder.append(", page=");
        stringBuilder.append(n8);
        stringBuilder.append(", perPage=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

