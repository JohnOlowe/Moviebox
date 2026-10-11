/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import kotlin.jvm.internal.Intrinsics;

public final class BffFavoriteInfo {
    private final Integer favoriteCount;

    public BffFavoriteInfo(Integer n8) {
        this.favoriteCount = n8;
    }

    public static /* synthetic */ BffFavoriteInfo copy$default(BffFavoriteInfo bffFavoriteInfo, Integer n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = bffFavoriteInfo.favoriteCount;
        }
        return bffFavoriteInfo.copy(n8);
    }

    public final Integer component1() {
        return this.favoriteCount;
    }

    public final BffFavoriteInfo copy(Integer n8) {
        BffFavoriteInfo bffFavoriteInfo = new BffFavoriteInfo(n8);
        return bffFavoriteInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffFavoriteInfo;
        if (!bl2) {
            return false;
        }
        object = (BffFavoriteInfo)object;
        Integer n8 = this.favoriteCount;
        object = ((BffFavoriteInfo)object).favoriteCount;
        boolean bl3 = Intrinsics.c(n8, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getFavoriteCount() {
        return this.favoriteCount;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.favoriteCount;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        return n8;
    }

    public String toString() {
        Integer n8 = this.favoriteCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffFavoriteInfo(favoriteCount=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

