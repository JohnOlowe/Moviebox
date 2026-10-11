/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import com.transsion.rewardscenterapi.LotteryInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MineLotteryInfo
implements Serializable {
    private final LotteryInfo info;
    private final List priceItems;

    public MineLotteryInfo() {
        this(null, null, 3, null);
    }

    public MineLotteryInfo(LotteryInfo lotteryInfo, List list2) {
        this.info = lotteryInfo;
        this.priceItems = list2;
    }

    public /* synthetic */ MineLotteryInfo(LotteryInfo lotteryInfo, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            lotteryInfo = null;
        }
        if ((n8 &= 2) != 0) {
            list2 = null;
        }
        this(lotteryInfo, list2);
    }

    public static /* synthetic */ MineLotteryInfo copy$default(MineLotteryInfo mineLotteryInfo, LotteryInfo lotteryInfo, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            lotteryInfo = mineLotteryInfo.info;
        }
        if ((n8 &= 2) != 0) {
            list2 = mineLotteryInfo.priceItems;
        }
        return mineLotteryInfo.copy(lotteryInfo, list2);
    }

    public final LotteryInfo component1() {
        return this.info;
    }

    public final List component2() {
        return this.priceItems;
    }

    public final MineLotteryInfo copy(LotteryInfo lotteryInfo, List list2) {
        MineLotteryInfo mineLotteryInfo = new MineLotteryInfo(lotteryInfo, list2);
        return mineLotteryInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MineLotteryInfo;
        if (!bl2) {
            return false;
        }
        object = (MineLotteryInfo)object;
        Object object2 = this.info;
        LotteryInfo lotteryInfo = ((MineLotteryInfo)object).info;
        bl2 = Intrinsics.c(object2, lotteryInfo);
        if (!bl2) {
            return false;
        }
        object2 = this.priceItems;
        object = ((MineLotteryInfo)object).priceItems;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final LotteryInfo getInfo() {
        return this.info;
    }

    public final List getPriceItems() {
        return this.priceItems;
    }

    public int hashCode() {
        int n8;
        LotteryInfo lotteryInfo = this.info;
        int n9 = 0;
        if (lotteryInfo == null) {
            n8 = 0;
            lotteryInfo = null;
        } else {
            n8 = lotteryInfo.hashCode();
        }
        n8 *= 31;
        List list2 = this.priceItems;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        LotteryInfo lotteryInfo = this.info;
        List list2 = this.priceItems;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MineLotteryInfo(info=");
        stringBuilder.append(lotteryInfo);
        stringBuilder.append(", priceItems=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

