/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import com.transsion.rewardscenterapi.ClaimResultDetail;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ClaimResultData
implements Serializable {
    private final ClaimResultDetail result;

    public ClaimResultData() {
        this(null, 1, null);
    }

    public ClaimResultData(ClaimResultDetail claimResultDetail) {
        this.result = claimResultDetail;
    }

    public /* synthetic */ ClaimResultData(ClaimResultDetail claimResultDetail, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            claimResultDetail = null;
        }
        this(claimResultDetail);
    }

    public static /* synthetic */ ClaimResultData copy$default(ClaimResultData claimResultData, ClaimResultDetail claimResultDetail, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            claimResultDetail = claimResultData.result;
        }
        return claimResultData.copy(claimResultDetail);
    }

    public final ClaimResultDetail component1() {
        return this.result;
    }

    public final ClaimResultData copy(ClaimResultDetail claimResultDetail) {
        ClaimResultData claimResultData = new ClaimResultData(claimResultDetail);
        return claimResultData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ClaimResultData;
        if (!bl2) {
            return false;
        }
        object = (ClaimResultData)object;
        ClaimResultDetail claimResultDetail = this.result;
        object = ((ClaimResultData)object).result;
        boolean bl3 = Intrinsics.c(claimResultDetail, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final ClaimResultDetail getResult() {
        return this.result;
    }

    public int hashCode() {
        int n8;
        ClaimResultDetail claimResultDetail = this.result;
        if (claimResultDetail == null) {
            n8 = 0;
            claimResultDetail = null;
        } else {
            n8 = claimResultDetail.hashCode();
        }
        return n8;
    }

    public String toString() {
        ClaimResultDetail claimResultDetail = this.result;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClaimResultData(result=");
        stringBuilder.append(claimResultDetail);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

