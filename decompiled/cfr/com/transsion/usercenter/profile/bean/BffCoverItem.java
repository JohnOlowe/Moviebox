/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import kotlin.jvm.internal.Intrinsics;

public final class BffCoverItem {
    private final String coverUrl;
    private final Integer type;

    public BffCoverItem(String string2, Integer n8) {
        this.coverUrl = string2;
        this.type = n8;
    }

    public static /* synthetic */ BffCoverItem copy$default(BffCoverItem bffCoverItem, String string2, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = bffCoverItem.coverUrl;
        }
        if ((n9 &= 2) != 0) {
            n8 = bffCoverItem.type;
        }
        return bffCoverItem.copy(string2, n8);
    }

    public final String component1() {
        return this.coverUrl;
    }

    public final Integer component2() {
        return this.type;
    }

    public final BffCoverItem copy(String string2, Integer n8) {
        BffCoverItem bffCoverItem = new BffCoverItem(string2, n8);
        return bffCoverItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffCoverItem;
        if (!bl2) {
            return false;
        }
        object = (BffCoverItem)object;
        Object object2 = this.coverUrl;
        String string2 = ((BffCoverItem)object).coverUrl;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object = ((BffCoverItem)object).type;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        String string2 = this.coverUrl;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        Integer n10 = this.type;
        if (n10 != null) {
            n9 = ((Object)n10).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.coverUrl;
        Integer n8 = this.type;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffCoverItem(coverUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

