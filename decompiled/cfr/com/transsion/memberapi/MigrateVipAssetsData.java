/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MigrateVipAssetsData
implements Serializable {
    private final Integer autoReceivedRewardCount;
    private final Boolean executed;
    private final Long newExpiryAfter;
    private final Long transferSeconds;

    public MigrateVipAssetsData() {
        this(null, null, null, null, 15, null);
    }

    public MigrateVipAssetsData(Long l8, Long l9, Integer n8, Boolean bl) {
        this.transferSeconds = l8;
        this.newExpiryAfter = l9;
        this.autoReceivedRewardCount = n8;
        this.executed = bl;
    }

    public /* synthetic */ MigrateVipAssetsData(Long l8, Long l9, Integer n8, Boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            l8 = null;
        }
        if ((n10 = n9 & 2) != 0) {
            l9 = null;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = null;
        }
        if ((n9 &= 8) != 0) {
            bl = null;
        }
        this(l8, l9, n8, bl);
    }

    public static /* synthetic */ MigrateVipAssetsData copy$default(MigrateVipAssetsData migrateVipAssetsData, Long l8, Long l9, Integer n8, Boolean bl, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            l8 = migrateVipAssetsData.transferSeconds;
        }
        if ((n10 = n9 & 2) != 0) {
            l9 = migrateVipAssetsData.newExpiryAfter;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = migrateVipAssetsData.autoReceivedRewardCount;
        }
        if ((n9 &= 8) != 0) {
            bl = migrateVipAssetsData.executed;
        }
        return migrateVipAssetsData.copy(l8, l9, n8, bl);
    }

    public final Long component1() {
        return this.transferSeconds;
    }

    public final Long component2() {
        return this.newExpiryAfter;
    }

    public final Integer component3() {
        return this.autoReceivedRewardCount;
    }

    public final Boolean component4() {
        return this.executed;
    }

    public final MigrateVipAssetsData copy(Long l8, Long l9, Integer n8, Boolean bl) {
        MigrateVipAssetsData migrateVipAssetsData = new MigrateVipAssetsData(l8, l9, n8, bl);
        return migrateVipAssetsData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MigrateVipAssetsData;
        if (!bl2) {
            return false;
        }
        object = (MigrateVipAssetsData)object;
        Comparable<Long> comparable = this.transferSeconds;
        Number number = ((MigrateVipAssetsData)object).transferSeconds;
        bl2 = Intrinsics.c(comparable, number);
        if (!bl2) {
            return false;
        }
        comparable = this.newExpiryAfter;
        number = ((MigrateVipAssetsData)object).newExpiryAfter;
        bl2 = Intrinsics.c(comparable, number);
        if (!bl2) {
            return false;
        }
        comparable = this.autoReceivedRewardCount;
        number = ((MigrateVipAssetsData)object).autoReceivedRewardCount;
        bl2 = Intrinsics.c(comparable, number);
        if (!bl2) {
            return false;
        }
        comparable = this.executed;
        object = ((MigrateVipAssetsData)object).executed;
        boolean bl3 = Intrinsics.c(comparable, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getAutoReceivedRewardCount() {
        return this.autoReceivedRewardCount;
    }

    public final Boolean getExecuted() {
        return this.executed;
    }

    public final Long getNewExpiryAfter() {
        return this.newExpiryAfter;
    }

    public final Long getTransferSeconds() {
        return this.transferSeconds;
    }

    public int hashCode() {
        int n8;
        int n9;
        Long l8 = this.transferSeconds;
        int n10 = 0;
        if (l8 == null) {
            n9 = 0;
            l8 = null;
        } else {
            n9 = ((Object)l8).hashCode();
        }
        n9 *= 31;
        Comparable<Long> comparable = this.newExpiryAfter;
        if (comparable == null) {
            n8 = 0;
            comparable = null;
        } else {
            n8 = comparable.hashCode();
        }
        n9 = (n9 + n8) * 31;
        comparable = this.autoReceivedRewardCount;
        if (comparable == null) {
            n8 = 0;
            comparable = null;
        } else {
            n8 = comparable.hashCode();
        }
        n9 = (n9 + n8) * 31;
        comparable = this.executed;
        if (comparable != null) {
            n10 = comparable.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        Long l8 = this.transferSeconds;
        Long l9 = this.newExpiryAfter;
        Integer n8 = this.autoReceivedRewardCount;
        Boolean bl = this.executed;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MigrateVipAssetsData(transferSeconds=");
        stringBuilder.append(l8);
        stringBuilder.append(", newExpiryAfter=");
        stringBuilder.append(l9);
        stringBuilder.append(", autoReceivedRewardCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", executed=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

