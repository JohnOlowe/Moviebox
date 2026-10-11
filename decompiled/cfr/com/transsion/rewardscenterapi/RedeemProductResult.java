/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class RedeemProductResult
implements Serializable {
    private String orderId;
    private int vipDurationDays;

    public RedeemProductResult(String string2, int n8) {
        Intrinsics.h(string2, "orderId");
        this.orderId = string2;
        this.vipDurationDays = n8;
    }

    public static /* synthetic */ RedeemProductResult copy$default(RedeemProductResult redeemProductResult, String string2, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = redeemProductResult.orderId;
        }
        if ((n9 &= 2) != 0) {
            n8 = redeemProductResult.vipDurationDays;
        }
        return redeemProductResult.copy(string2, n8);
    }

    public final String component1() {
        return this.orderId;
    }

    public final int component2() {
        return this.vipDurationDays;
    }

    public final RedeemProductResult copy(String string2, int n8) {
        Intrinsics.h(string2, "orderId");
        RedeemProductResult redeemProductResult = new RedeemProductResult(string2, n8);
        return redeemProductResult;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof RedeemProductResult;
        if (n8 == 0) {
            return false;
        }
        object = (RedeemProductResult)object;
        String string2 = this.orderId;
        String string3 = ((RedeemProductResult)object).orderId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.vipDurationDays;
        int n9 = ((RedeemProductResult)object).vipDurationDays;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final int getVipDurationDays() {
        return this.vipDurationDays;
    }

    public int hashCode() {
        int n8 = this.orderId.hashCode() * 31;
        int n9 = this.vipDurationDays;
        return n8 + n9;
    }

    public final void setOrderId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.orderId = string2;
    }

    public final void setVipDurationDays(int n8) {
        this.vipDurationDays = n8;
    }

    public String toString() {
        String string2 = this.orderId;
        int n8 = this.vipDurationDays;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RedeemProductResult(orderId=");
        stringBuilder.append(string2);
        stringBuilder.append(", vipDurationDays=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

