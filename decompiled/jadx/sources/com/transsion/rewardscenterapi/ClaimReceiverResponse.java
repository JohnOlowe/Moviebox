package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/transsion/rewardscenterapi/ClaimReceiverResponse;", "Ljava/io/Serializable;", "redeem", "Lcom/transsion/rewardscenterapi/ClaimRedeemInfo;", "<init>", "(Lcom/transsion/rewardscenterapi/ClaimRedeemInfo;)V", "getRedeem", "()Lcom/transsion/rewardscenterapi/ClaimRedeemInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ClaimReceiverResponse implements Serializable {
    private final ClaimRedeemInfo redeem;

    public ClaimReceiverResponse() {
        this((ClaimRedeemInfo) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ClaimReceiverResponse copy$default(ClaimReceiverResponse claimReceiverResponse, ClaimRedeemInfo claimRedeemInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            claimRedeemInfo = claimReceiverResponse.redeem;
        }
        return claimReceiverResponse.copy(claimRedeemInfo);
    }

    public final ClaimRedeemInfo component1() {
        return this.redeem;
    }

    public final ClaimReceiverResponse copy(ClaimRedeemInfo claimRedeemInfo) {
        return new ClaimReceiverResponse(claimRedeemInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ClaimReceiverResponse) && Intrinsics.c(this.redeem, ((ClaimReceiverResponse) obj).redeem)) {
            return true;
        }
        return false;
    }

    public final ClaimRedeemInfo getRedeem() {
        return this.redeem;
    }

    public int hashCode() {
        ClaimRedeemInfo claimRedeemInfo = this.redeem;
        if (claimRedeemInfo == null) {
            return 0;
        }
        return claimRedeemInfo.hashCode();
    }

    public String toString() {
        ClaimRedeemInfo claimRedeemInfo = this.redeem;
        return "ClaimReceiverResponse(redeem=" + claimRedeemInfo + ")";
    }

    public ClaimReceiverResponse(ClaimRedeemInfo claimRedeemInfo) {
        this.redeem = claimRedeemInfo;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ClaimReceiverResponse(ClaimRedeemInfo claimRedeemInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : claimRedeemInfo);
    }
}
