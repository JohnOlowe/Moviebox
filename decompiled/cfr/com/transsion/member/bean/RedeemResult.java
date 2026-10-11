/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.member.bean.RedeemResult$a;
import kotlin.jvm.internal.Intrinsics;

public final class RedeemResult
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String orderId;
    private int vipDurationDays;

    static {
        RedeemResult$a redeemResult$a = new RedeemResult$a();
        CREATOR = redeemResult$a;
        $stable = 8;
    }

    public RedeemResult(int n8, String string2) {
        Intrinsics.h(string2, "orderId");
        this.vipDurationDays = n8;
        this.orderId = string2;
    }

    public static /* synthetic */ RedeemResult copy$default(RedeemResult redeemResult, int n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = redeemResult.vipDurationDays;
        }
        if ((n9 &= 2) != 0) {
            string2 = redeemResult.orderId;
        }
        return redeemResult.copy(n8, string2);
    }

    public final int component1() {
        return this.vipDurationDays;
    }

    public final String component2() {
        return this.orderId;
    }

    public final RedeemResult copy(int n8, String string2) {
        Intrinsics.h(string2, "orderId");
        RedeemResult redeemResult = new RedeemResult(n8, string2);
        return redeemResult;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof RedeemResult;
        if (n8 == 0) {
            return false;
        }
        object = (RedeemResult)object;
        n8 = this.vipDurationDays;
        int n9 = ((RedeemResult)object).vipDurationDays;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.orderId;
        object = ((RedeemResult)object).orderId;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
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
        int n8 = this.vipDurationDays * 31;
        int n9 = this.orderId.hashCode();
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
        int n8 = this.vipDurationDays;
        String string2 = this.orderId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RedeemResult(vipDurationDays=");
        stringBuilder.append(n8);
        stringBuilder.append(", orderId=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.vipDurationDays;
        parcel.writeInt(n8);
        String string2 = this.orderId;
        parcel.writeString(string2);
    }
}

