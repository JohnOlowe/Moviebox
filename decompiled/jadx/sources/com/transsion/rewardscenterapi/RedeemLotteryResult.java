package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/transsion/rewardscenterapi/RedeemLotteryResult;", "Ljava/io/Serializable;", "activityId", "", "userLottery", "Lcom/transsion/rewardscenterapi/UserLotteryInfo;", "<init>", "(Ljava/lang/String;Lcom/transsion/rewardscenterapi/UserLotteryInfo;)V", "getActivityId", "()Ljava/lang/String;", "getUserLottery", "()Lcom/transsion/rewardscenterapi/UserLotteryInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RedeemLotteryResult implements Serializable {
    private final String activityId;
    private final UserLotteryInfo userLottery;

    public RedeemLotteryResult() {
        this((String) null, (UserLotteryInfo) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ RedeemLotteryResult copy$default(RedeemLotteryResult redeemLotteryResult, String str, UserLotteryInfo userLotteryInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = redeemLotteryResult.activityId;
        }
        if ((i11 & 2) != 0) {
            userLotteryInfo = redeemLotteryResult.userLottery;
        }
        return redeemLotteryResult.copy(str, userLotteryInfo);
    }

    public final String component1() {
        return this.activityId;
    }

    public final UserLotteryInfo component2() {
        return this.userLottery;
    }

    public final RedeemLotteryResult copy(String str, UserLotteryInfo userLotteryInfo) {
        return new RedeemLotteryResult(str, userLotteryInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedeemLotteryResult)) {
            return false;
        }
        RedeemLotteryResult redeemLotteryResult = (RedeemLotteryResult) obj;
        if (Intrinsics.c(this.activityId, redeemLotteryResult.activityId) && Intrinsics.c(this.userLottery, redeemLotteryResult.userLottery)) {
            return true;
        }
        return false;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final UserLotteryInfo getUserLottery() {
        return this.userLottery;
    }

    public int hashCode() {
        int i11;
        String str = this.activityId;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        UserLotteryInfo userLotteryInfo = this.userLottery;
        if (userLotteryInfo != null) {
            i12 = userLotteryInfo.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        String str = this.activityId;
        UserLotteryInfo userLotteryInfo = this.userLottery;
        return "RedeemLotteryResult(activityId=" + str + ", userLottery=" + userLotteryInfo + ")";
    }

    public RedeemLotteryResult(String str, UserLotteryInfo userLotteryInfo) {
        this.activityId = str;
        this.userLottery = userLotteryInfo;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RedeemLotteryResult(String str, UserLotteryInfo userLotteryInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : userLotteryInfo);
    }
}
