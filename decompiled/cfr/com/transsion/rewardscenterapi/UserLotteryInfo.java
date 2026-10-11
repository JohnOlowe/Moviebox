/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UserLotteryInfo
implements Serializable {
    private final boolean existClaimPrice;
    private final int remain;
    private final int todayRemain;
    private final int totalAcquire;
    private final int totalConsume;

    public UserLotteryInfo() {
        this(0, 0, 0, 0, false, 31, null);
    }

    public UserLotteryInfo(int n8, int n9, int n10, int n11, boolean bl) {
        this.remain = n8;
        this.todayRemain = n9;
        this.totalAcquire = n10;
        this.totalConsume = n11;
        this.existClaimPrice = bl;
    }

    public /* synthetic */ UserLotteryInfo(int n8, int n9, int n10, int n11, boolean bl, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        int bl2;
        int n13 = bl2 & 1;
        n13 = n13 != 0 ? 0 : n8;
        n8 = bl2 & 2;
        int n14 = n8 != 0 ? 0 : n9;
        n8 = bl2 & 4;
        int n15 = n8 != 0 ? 0 : n10;
        n8 = bl2 & 8;
        int n16 = n8 != 0 ? 0 : n11;
        n8 = bl2 & 0x10;
        bl2 = n8 != 0 ? 0 : bl;
        n9 = n13;
        n10 = n14;
        n11 = n15;
        int n17 = n16;
        this(n13, n14, n15, n16, (boolean)bl2);
    }

    public static /* synthetic */ UserLotteryInfo copy$default(UserLotteryInfo userLotteryInfo, int n8, int n9, int n10, int n11, boolean bl, int n12, Object object) {
        boolean bl2;
        int n13;
        int n14 = n13 & 1;
        if (n14 != 0) {
            n8 = userLotteryInfo.remain;
        }
        if ((n14 = n13 & 2) != 0) {
            n9 = userLotteryInfo.todayRemain;
        }
        n14 = n9;
        n9 = n13 & 4;
        if (n9 != 0) {
            n10 = userLotteryInfo.totalAcquire;
        }
        int n15 = n10;
        n9 = n13 & 8;
        if (n9 != 0) {
            n11 = userLotteryInfo.totalConsume;
        }
        int n16 = n11;
        n9 = n13 & 0x10;
        if (n9 != 0) {
            bl2 = userLotteryInfo.existClaimPrice;
        }
        void var11_13 = bl2;
        n10 = n8;
        n11 = n14;
        int n17 = n15;
        n13 = n16;
        n14 = var11_13;
        return userLotteryInfo.copy(n8, n11, n15, n16, (boolean)var11_13);
    }

    public final int component1() {
        return this.remain;
    }

    public final int component2() {
        return this.todayRemain;
    }

    public final int component3() {
        return this.totalAcquire;
    }

    public final int component4() {
        return this.totalConsume;
    }

    public final boolean component5() {
        return this.existClaimPrice;
    }

    public final UserLotteryInfo copy(int n8, int n9, int n10, int n11, boolean bl) {
        UserLotteryInfo userLotteryInfo = new UserLotteryInfo(n8, n9, n10, n11, bl);
        return userLotteryInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UserLotteryInfo;
        if (n8 == 0) {
            return false;
        }
        object = (UserLotteryInfo)object;
        n8 = this.remain;
        int n9 = ((UserLotteryInfo)object).remain;
        if (n8 != n9) {
            return false;
        }
        n8 = this.todayRemain;
        n9 = ((UserLotteryInfo)object).todayRemain;
        if (n8 != n9) {
            return false;
        }
        n8 = this.totalAcquire;
        n9 = ((UserLotteryInfo)object).totalAcquire;
        if (n8 != n9) {
            return false;
        }
        n8 = this.totalConsume;
        n9 = ((UserLotteryInfo)object).totalConsume;
        if (n8 != n9) {
            return false;
        }
        n8 = this.existClaimPrice ? 1 : 0;
        int n10 = ((UserLotteryInfo)object).existClaimPrice;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final boolean getExistClaimPrice() {
        return this.existClaimPrice;
    }

    public final int getRemain() {
        return this.remain;
    }

    public final int getTodayRemain() {
        return this.todayRemain;
    }

    public final int getTotalAcquire() {
        return this.totalAcquire;
    }

    public final int getTotalConsume() {
        return this.totalConsume;
    }

    public int hashCode() {
        int n8 = this.remain * 31;
        int n9 = this.todayRemain;
        n8 = (n8 + n9) * 31;
        n9 = this.totalAcquire;
        n8 = (n8 + n9) * 31;
        n9 = this.totalConsume;
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.existClaimPrice);
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.remain;
        int n9 = this.todayRemain;
        int n10 = this.totalAcquire;
        int n11 = this.totalConsume;
        boolean bl = this.existClaimPrice;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserLotteryInfo(remain=");
        stringBuilder.append(n8);
        stringBuilder.append(", todayRemain=");
        stringBuilder.append(n9);
        stringBuilder.append(", totalAcquire=");
        stringBuilder.append(n10);
        stringBuilder.append(", totalConsume=");
        stringBuilder.append(n11);
        stringBuilder.append(", existClaimPrice=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

