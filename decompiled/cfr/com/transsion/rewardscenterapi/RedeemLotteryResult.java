/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import com.transsion.rewardscenterapi.UserLotteryInfo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RedeemLotteryResult
implements Serializable {
    private final String activityId;
    private final UserLotteryInfo userLottery;

    public RedeemLotteryResult() {
        this(null, null, 3, null);
    }

    public RedeemLotteryResult(String string2, UserLotteryInfo userLotteryInfo) {
        this.activityId = string2;
        this.userLottery = userLotteryInfo;
    }

    public /* synthetic */ RedeemLotteryResult(String string2, UserLotteryInfo userLotteryInfo, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            userLotteryInfo = null;
        }
        this(string2, userLotteryInfo);
    }

    public static /* synthetic */ RedeemLotteryResult copy$default(RedeemLotteryResult redeemLotteryResult, String string2, UserLotteryInfo userLotteryInfo, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = redeemLotteryResult.activityId;
        }
        if ((n8 &= 2) != 0) {
            userLotteryInfo = redeemLotteryResult.userLottery;
        }
        return redeemLotteryResult.copy(string2, userLotteryInfo);
    }

    public final String component1() {
        return this.activityId;
    }

    public final UserLotteryInfo component2() {
        return this.userLottery;
    }

    public final RedeemLotteryResult copy(String string2, UserLotteryInfo userLotteryInfo) {
        RedeemLotteryResult redeemLotteryResult = new RedeemLotteryResult(string2, userLotteryInfo);
        return redeemLotteryResult;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RedeemLotteryResult;
        if (!bl2) {
            return false;
        }
        object = (RedeemLotteryResult)object;
        Object object2 = this.activityId;
        String string2 = ((RedeemLotteryResult)object).activityId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.userLottery;
        object = ((RedeemLotteryResult)object).userLottery;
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
        stringBuilder.append("RedeemLotteryResult(activityId=");
        stringBuilder.append(string2);
        stringBuilder.append(", userLottery=");
        stringBuilder.append(userLotteryInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

