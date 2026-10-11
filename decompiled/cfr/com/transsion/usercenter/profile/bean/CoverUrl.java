/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import kotlin.jvm.internal.Intrinsics;

public final class CoverUrl {
    private String coverUrl;
    private final int type;

    public CoverUrl(String string2, int n8) {
        this.coverUrl = string2;
        this.type = n8;
    }

    public static /* synthetic */ CoverUrl copy$default(CoverUrl coverUrl, String string2, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = coverUrl.coverUrl;
        }
        if ((n9 &= 2) != 0) {
            n8 = coverUrl.type;
        }
        return coverUrl.copy(string2, n8);
    }

    public final String component1() {
        return this.coverUrl;
    }

    public final int component2() {
        return this.type;
    }

    public final CoverUrl copy(String string2, int n8) {
        CoverUrl coverUrl = new CoverUrl(string2, n8);
        return coverUrl;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof CoverUrl;
        if (n8 == 0) {
            return false;
        }
        object = (CoverUrl)object;
        String string2 = this.coverUrl;
        String string3 = ((CoverUrl)object).coverUrl;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.type;
        int n9 = ((CoverUrl)object).type;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        String string2 = this.coverUrl;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        int n9 = this.type;
        return (n8 *= 31) + n9;
    }

    public final void setCoverUrl(String string2) {
        this.coverUrl = string2;
    }

    public String toString() {
        String string2 = this.coverUrl;
        int n8 = this.type;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CoverUrl(coverUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

