/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class BlockInfo
implements Serializable {
    private boolean block;
    private boolean blocked;

    public BlockInfo(boolean bl, boolean bl2) {
        this.block = bl;
        this.blocked = bl2;
    }

    public static /* synthetic */ BlockInfo copy$default(BlockInfo blockInfo, boolean bl, boolean bl2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = blockInfo.block;
        }
        if ((n8 &= 2) != 0) {
            bl2 = blockInfo.blocked;
        }
        return blockInfo.copy(bl, bl2);
    }

    public final boolean component1() {
        return this.block;
    }

    public final boolean component2() {
        return this.blocked;
    }

    public final BlockInfo copy(boolean bl, boolean bl2) {
        BlockInfo blockInfo = new BlockInfo(bl, bl2);
        return blockInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BlockInfo;
        if (!bl2) {
            return false;
        }
        object = (BlockInfo)object;
        bl2 = this.block;
        boolean bl3 = ((BlockInfo)object).block;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.blocked;
        boolean bl4 = ((BlockInfo)object).blocked;
        if (bl2 != bl4) {
            return false;
        }
        return bl;
    }

    public final boolean getBlock() {
        return this.block;
    }

    public final boolean getBlocked() {
        return this.blocked;
    }

    public int hashCode() {
        int n8 = e.a(this.block) * 31;
        int n9 = e.a(this.blocked);
        return n8 + n9;
    }

    public final void setBlock(boolean bl) {
        this.block = bl;
    }

    public final void setBlocked(boolean bl) {
        this.blocked = bl;
    }

    public String toString() {
        boolean bl = this.block;
        boolean bl2 = this.blocked;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BlockInfo(block=");
        stringBuilder.append(bl);
        stringBuilder.append(", blocked=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

