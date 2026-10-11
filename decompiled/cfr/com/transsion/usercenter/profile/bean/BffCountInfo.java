/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import kotlin.jvm.internal.Intrinsics;

public final class BffCountInfo {
    private final Integer count;

    public BffCountInfo(Integer n8) {
        this.count = n8;
    }

    public static /* synthetic */ BffCountInfo copy$default(BffCountInfo bffCountInfo, Integer n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = bffCountInfo.count;
        }
        return bffCountInfo.copy(n8);
    }

    public final Integer component1() {
        return this.count;
    }

    public final BffCountInfo copy(Integer n8) {
        BffCountInfo bffCountInfo = new BffCountInfo(n8);
        return bffCountInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffCountInfo;
        if (!bl2) {
            return false;
        }
        object = (BffCountInfo)object;
        Integer n8 = this.count;
        object = ((BffCountInfo)object).count;
        boolean bl3 = Intrinsics.c(n8, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getCount() {
        return this.count;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.count;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        return n8;
    }

    public String toString() {
        Integer n8 = this.count;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffCountInfo(count=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

