/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import kotlin.jvm.internal.Intrinsics;

public final class BffBlockInfo {
    private final Boolean block;
    private final Boolean blocked;

    public BffBlockInfo(Boolean bl, Boolean bl2) {
        this.block = bl;
        this.blocked = bl2;
    }

    public static /* synthetic */ BffBlockInfo copy$default(BffBlockInfo bffBlockInfo, Boolean bl, Boolean bl2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = bffBlockInfo.block;
        }
        if ((n8 &= 2) != 0) {
            bl2 = bffBlockInfo.blocked;
        }
        return bffBlockInfo.copy(bl, bl2);
    }

    public final Boolean component1() {
        return this.block;
    }

    public final Boolean component2() {
        return this.blocked;
    }

    public final BffBlockInfo copy(Boolean bl, Boolean bl2) {
        BffBlockInfo bffBlockInfo = new BffBlockInfo(bl, bl2);
        return bffBlockInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffBlockInfo;
        if (!bl2) {
            return false;
        }
        object = (BffBlockInfo)object;
        Boolean bl3 = this.block;
        Boolean bl4 = ((BffBlockInfo)object).block;
        bl2 = Intrinsics.c(bl3, bl4);
        if (!bl2) {
            return false;
        }
        bl3 = this.blocked;
        object = ((BffBlockInfo)object).blocked;
        boolean bl5 = Intrinsics.c(bl3, object);
        if (!bl5) {
            return false;
        }
        return bl;
    }

    public final Boolean getBlock() {
        return this.block;
    }

    public final Boolean getBlocked() {
        return this.blocked;
    }

    public int hashCode() {
        int n8;
        Boolean bl = this.block;
        int n9 = 0;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            n8 = ((Object)bl).hashCode();
        }
        n8 *= 31;
        Boolean bl2 = this.blocked;
        if (bl2 != null) {
            n9 = ((Object)bl2).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        Boolean bl = this.block;
        Boolean bl2 = this.blocked;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffBlockInfo(block=");
        stringBuilder.append(bl);
        stringBuilder.append(", blocked=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

