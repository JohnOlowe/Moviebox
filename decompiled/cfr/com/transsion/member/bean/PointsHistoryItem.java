/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.member.bean.PointsHistoryItem$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PointsHistoryItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final String coin;
    private final String createTime;
    private final String moneyAccountId;
    private final String moneyFlowId;
    private final String operation;
    private final String operationId;
    private final String orderId;
    private final String remarks;

    static {
        PointsHistoryItem$a pointsHistoryItem$a = new PointsHistoryItem$a();
        CREATOR = pointsHistoryItem$a;
        $stable = 8;
    }

    public PointsHistoryItem(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9) {
        this.moneyFlowId = string2;
        this.moneyAccountId = string3;
        this.coin = string4;
        this.orderId = string5;
        this.operation = string6;
        this.operationId = string7;
        this.remarks = string8;
        this.createTime = string9;
    }

    public /* synthetic */ PointsHistoryItem(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        String string10 = n9 != 0 ? null : string2;
        n9 = n8 & 2;
        String string11 = n9 != 0 ? null : string3;
        n9 = n8 & 8;
        String string12 = n9 != 0 ? null : string5;
        n9 = n8 & 0x10;
        String string13 = n9 != 0 ? null : string6;
        n9 = n8 & 0x20;
        String string14 = n9 != 0 ? null : string7;
        this(string10, string11, string4, string12, string13, string14, string8, string9);
    }

    public static /* synthetic */ PointsHistoryItem copy$default(PointsHistoryItem pointsHistoryItem, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n8, Object object) {
        PointsHistoryItem pointsHistoryItem2 = pointsHistoryItem;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = n10 != 0 ? pointsHistoryItem.moneyFlowId : string2;
        int n11 = n9 & 2;
        String string11 = n11 != 0 ? pointsHistoryItem2.moneyAccountId : string3;
        int n12 = n9 & 4;
        String string12 = n12 != 0 ? pointsHistoryItem2.coin : string4;
        int n13 = n9 & 8;
        String string13 = n13 != 0 ? pointsHistoryItem2.orderId : string5;
        int n14 = n9 & 0x10;
        String string14 = n14 != 0 ? pointsHistoryItem2.operation : string6;
        int n15 = n9 & 0x20;
        String string15 = n15 != 0 ? pointsHistoryItem2.operationId : string7;
        int n16 = n9 & 0x40;
        String string16 = n16 != 0 ? pointsHistoryItem2.remarks : string8;
        String string17 = (n9 &= 0x80) != 0 ? pointsHistoryItem2.createTime : string9;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        string6 = string14;
        string7 = string15;
        string8 = string16;
        string9 = string17;
        return pointsHistoryItem.copy(string10, string11, string12, string13, string14, string15, string16, string17);
    }

    public final String component1() {
        return this.moneyFlowId;
    }

    public final String component2() {
        return this.moneyAccountId;
    }

    public final String component3() {
        return this.coin;
    }

    public final String component4() {
        return this.orderId;
    }

    public final String component5() {
        return this.operation;
    }

    public final String component6() {
        return this.operationId;
    }

    public final String component7() {
        return this.remarks;
    }

    public final String component8() {
        return this.createTime;
    }

    public final PointsHistoryItem copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9) {
        PointsHistoryItem pointsHistoryItem = new PointsHistoryItem(string2, string3, string4, string5, string6, string7, string8, string9);
        return pointsHistoryItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PointsHistoryItem;
        if (!bl2) {
            return false;
        }
        object = (PointsHistoryItem)object;
        String string2 = this.moneyFlowId;
        String string3 = ((PointsHistoryItem)object).moneyFlowId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.moneyAccountId;
        string3 = ((PointsHistoryItem)object).moneyAccountId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.coin;
        string3 = ((PointsHistoryItem)object).coin;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.orderId;
        string3 = ((PointsHistoryItem)object).orderId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.operation;
        string3 = ((PointsHistoryItem)object).operation;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.operationId;
        string3 = ((PointsHistoryItem)object).operationId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.remarks;
        string3 = ((PointsHistoryItem)object).remarks;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.createTime;
        object = ((PointsHistoryItem)object).createTime;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCoin() {
        return this.coin;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getMoneyAccountId() {
        return this.moneyAccountId;
    }

    public final String getMoneyFlowId() {
        return this.moneyFlowId;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final String getOperationId() {
        return this.operationId;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getRemarks() {
        return this.remarks;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.moneyFlowId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.moneyAccountId;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.coin;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.orderId;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.operation;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.operationId;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.remarks;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.createTime;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.moneyFlowId;
        String string3 = this.moneyAccountId;
        String string4 = this.coin;
        String string5 = this.orderId;
        String string6 = this.operation;
        String string7 = this.operationId;
        String string8 = this.remarks;
        String string9 = this.createTime;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PointsHistoryItem(moneyFlowId=");
        stringBuilder.append(string2);
        stringBuilder.append(", moneyAccountId=");
        stringBuilder.append(string3);
        stringBuilder.append(", coin=");
        stringBuilder.append(string4);
        stringBuilder.append(", orderId=");
        stringBuilder.append(string5);
        stringBuilder.append(", operation=");
        stringBuilder.append(string6);
        stringBuilder.append(", operationId=");
        stringBuilder.append(string7);
        stringBuilder.append(", remarks=");
        stringBuilder.append(string8);
        stringBuilder.append(", createTime=");
        stringBuilder.append(string9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.moneyFlowId;
        parcel.writeString(string2);
        string2 = this.moneyAccountId;
        parcel.writeString(string2);
        string2 = this.coin;
        parcel.writeString(string2);
        string2 = this.orderId;
        parcel.writeString(string2);
        string2 = this.operation;
        parcel.writeString(string2);
        string2 = this.operationId;
        parcel.writeString(string2);
        string2 = this.remarks;
        parcel.writeString(string2);
        string2 = this.createTime;
        parcel.writeString(string2);
    }
}

