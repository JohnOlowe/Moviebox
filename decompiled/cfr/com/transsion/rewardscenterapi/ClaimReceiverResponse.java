/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import com.transsion.rewardscenterapi.ClaimRedeemInfo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ClaimReceiverResponse
implements Serializable {
    private final ClaimRedeemInfo redeem;

    public ClaimReceiverResponse() {
        this(null, 1, null);
    }

    public ClaimReceiverResponse(ClaimRedeemInfo claimRedeemInfo) {
        this.redeem = claimRedeemInfo;
    }

    public /* synthetic */ ClaimReceiverResponse(ClaimRedeemInfo claimRedeemInfo, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            claimRedeemInfo = null;
        }
        this(claimRedeemInfo);
    }

    public static /* synthetic */ ClaimReceiverResponse copy$default(ClaimReceiverResponse claimReceiverResponse, ClaimRedeemInfo claimRedeemInfo, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            claimRedeemInfo = claimReceiverResponse.redeem;
        }
        return claimReceiverResponse.copy(claimRedeemInfo);
    }

    public final ClaimRedeemInfo component1() {
        return this.redeem;
    }

    public final ClaimReceiverResponse copy(ClaimRedeemInfo claimRedeemInfo) {
        ClaimReceiverResponse claimReceiverResponse = new ClaimReceiverResponse(claimRedeemInfo);
        return claimReceiverResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ClaimReceiverResponse;
        if (!bl2) {
            return false;
        }
        object = (ClaimReceiverResponse)object;
        ClaimRedeemInfo claimRedeemInfo = this.redeem;
        object = ((ClaimReceiverResponse)object).redeem;
        boolean bl3 = Intrinsics.c(claimRedeemInfo, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final ClaimRedeemInfo getRedeem() {
        return this.redeem;
    }

    public int hashCode() {
        int n8;
        ClaimRedeemInfo claimRedeemInfo = this.redeem;
        if (claimRedeemInfo == null) {
            n8 = 0;
            claimRedeemInfo = null;
        } else {
            n8 = claimRedeemInfo.hashCode();
        }
        return n8;
    }

    public String toString() {
        ClaimRedeemInfo claimRedeemInfo = this.redeem;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClaimReceiverResponse(redeem=");
        stringBuilder.append(claimRedeemInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

