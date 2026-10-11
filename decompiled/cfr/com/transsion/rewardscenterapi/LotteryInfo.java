/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import com.transsion.rewardscenterapi.UserLotteryInfo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryInfo
implements Serializable {
    private final String activityId;
    private final UserLotteryInfo userLottery;

    public LotteryInfo() {
        this(null, null, 3, null);
    }

    public LotteryInfo(String string2, UserLotteryInfo userLotteryInfo) {
        this.activityId = string2;
        this.userLottery = userLotteryInfo;
    }

    public /* synthetic */ LotteryInfo(String string2, UserLotteryInfo userLotteryInfo, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            userLotteryInfo = null;
        }
        this(string2, userLotteryInfo);
    }

    public static /* synthetic */ LotteryInfo copy$default(LotteryInfo lotteryInfo, String string2, UserLotteryInfo userLotteryInfo, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = lotteryInfo.activityId;
        }
        if ((n8 &= 2) != 0) {
            userLotteryInfo = lotteryInfo.userLottery;
        }
        return lotteryInfo.copy(string2, userLotteryInfo);
    }

    public final String component1() {
        return this.activityId;
    }

    public final UserLotteryInfo component2() {
        return this.userLottery;
    }

    public final LotteryInfo copy(String string2, UserLotteryInfo userLotteryInfo) {
        LotteryInfo lotteryInfo = new LotteryInfo(string2, userLotteryInfo);
        return lotteryInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryInfo;
        if (!bl2) {
            return false;
        }
        object = (LotteryInfo)object;
        Object object2 = this.activityId;
        String string2 = ((LotteryInfo)object).activityId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.userLottery;
        object = ((LotteryInfo)object).userLottery;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final UserLotteryInfo getUserLottery() {
        return this.userLottery;
    }

    public int hashCode() {
        int n8;
        String string2 = this.activityId;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        UserLotteryInfo userLotteryInfo = this.userLottery;
        if (userLotteryInfo != null) {
            n9 = userLotteryInfo.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.activityId;
        UserLotteryInfo userLotteryInfo = this.userLottery;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryInfo(activityId=");
        stringBuilder.append(string2);
        stringBuilder.append(", userLottery=");
        stringBuilder.append(userLotteryInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

