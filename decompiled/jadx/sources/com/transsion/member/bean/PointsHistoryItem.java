package com.transsion.member.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020 HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020 R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006,"}, d2 = {"Lcom/transsion/member/bean/PointsHistoryItem;", "Landroid/os/Parcelable;", "moneyFlowId", "", "moneyAccountId", "coin", "orderId", "operation", "operationId", "remarks", "createTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMoneyFlowId", "()Ljava/lang/String;", "getMoneyAccountId", "getCoin", "getOrderId", "getOperation", "getOperationId", "getRemarks", "getCreateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PointsHistoryItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<PointsHistoryItem> CREATOR = new a();
    private final String coin;
    private final String createTime;
    private final String moneyAccountId;
    private final String moneyFlowId;
    private final String operation;
    private final String operationId;
    private final String orderId;
    private final String remarks;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PointsHistoryItem createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new PointsHistoryItem(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final PointsHistoryItem[] newArray(int i11) {
            return new PointsHistoryItem[i11];
        }
    }

    public PointsHistoryItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.moneyFlowId = str;
        this.moneyAccountId = str2;
        this.coin = str3;
        this.orderId = str4;
        this.operation = str5;
        this.operationId = str6;
        this.remarks = str7;
        this.createTime = str8;
    }

    public static /* synthetic */ PointsHistoryItem copy$default(PointsHistoryItem pointsHistoryItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i11, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        PointsHistoryItem pointsHistoryItem2 = pointsHistoryItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str9 = pointsHistoryItem2.moneyFlowId;
        } else {
            str9 = str;
        }
        if ((i12 & 2) != 0) {
            str10 = pointsHistoryItem2.moneyAccountId;
        } else {
            str10 = str2;
        }
        if ((i12 & 4) != 0) {
            str11 = pointsHistoryItem2.coin;
        } else {
            str11 = str3;
        }
        if ((i12 & 8) != 0) {
            str12 = pointsHistoryItem2.orderId;
        } else {
            str12 = str4;
        }
        if ((i12 & 16) != 0) {
            str13 = pointsHistoryItem2.operation;
        } else {
            str13 = str5;
        }
        if ((i12 & 32) != 0) {
            str14 = pointsHistoryItem2.operationId;
        } else {
            str14 = str6;
        }
        if ((i12 & 64) != 0) {
            str15 = pointsHistoryItem2.remarks;
        } else {
            str15 = str7;
        }
        if ((i12 & 128) != 0) {
            str16 = pointsHistoryItem2.createTime;
        } else {
            str16 = str8;
        }
        return pointsHistoryItem.copy(str9, str10, str11, str12, str13, str14, str15, str16);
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

    public final PointsHistoryItem copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new PointsHistoryItem(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointsHistoryItem)) {
            return false;
        }
        PointsHistoryItem pointsHistoryItem = (PointsHistoryItem) obj;
        if (Intrinsics.c(this.moneyFlowId, pointsHistoryItem.moneyFlowId) && Intrinsics.c(this.moneyAccountId, pointsHistoryItem.moneyAccountId) && Intrinsics.c(this.coin, pointsHistoryItem.coin) && Intrinsics.c(this.orderId, pointsHistoryItem.orderId) && Intrinsics.c(this.operation, pointsHistoryItem.operation) && Intrinsics.c(this.operationId, pointsHistoryItem.operationId) && Intrinsics.c(this.remarks, pointsHistoryItem.remarks) && Intrinsics.c(this.createTime, pointsHistoryItem.createTime)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.moneyFlowId;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.moneyAccountId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.coin;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str4 = this.orderId;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str5 = this.operation;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        String str6 = this.operationId;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str7 = this.remarks;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        String str8 = this.createTime;
        if (str8 != null) {
            i18 = str8.hashCode();
        }
        return i25 + i18;
    }

    public String toString() {
        String str = this.moneyFlowId;
        String str2 = this.moneyAccountId;
        String str3 = this.coin;
        String str4 = this.orderId;
        String str5 = this.operation;
        String str6 = this.operationId;
        String str7 = this.remarks;
        String str8 = this.createTime;
        return "PointsHistoryItem(moneyFlowId=" + str + ", moneyAccountId=" + str2 + ", coin=" + str3 + ", orderId=" + str4 + ", operation=" + str5 + ", operationId=" + str6 + ", remarks=" + str7 + ", createTime=" + str8 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.moneyFlowId);
        parcel.writeString(this.moneyAccountId);
        parcel.writeString(this.coin);
        parcel.writeString(this.orderId);
        parcel.writeString(this.operation);
        parcel.writeString(this.operationId);
        parcel.writeString(this.remarks);
        parcel.writeString(this.createTime);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PointsHistoryItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, str7, str8);
    }
}
