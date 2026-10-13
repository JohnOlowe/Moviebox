package com.transsion.memberapi;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\"J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003Jv\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\t\u0010;\u001a\u00020\u0005HÖ\u0001J\t\u0010<\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b\u001a\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001a\u0010\r\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017¨\u0006="}, d2 = {"Lcom/transsion/memberapi/MemberInfo;", "Ljava/io/Serializable;", "isActive", "", "memberType", "", "durationType", "isAutoRenew", "expiryDate", "", "nextRenewDate", "daysLeft", "deviceCount", "point", "vipLevel", "<init>", "(ZIIZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;II)V", "()Z", "setActive", "(Z)V", "getMemberType", "()I", "setMemberType", "(I)V", "getDurationType", "setDurationType", "setAutoRenew", "getExpiryDate", "()Ljava/lang/String;", "setExpiryDate", "(Ljava/lang/String;)V", "getNextRenewDate", "setNextRenewDate", "getDaysLeft", "()Ljava/lang/Integer;", "setDaysLeft", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDeviceCount", "setDeviceCount", "getPoint", "setPoint", "getVipLevel", "setVipLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ZIIZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;II)Lcom/transsion/memberapi/MemberInfo;", "equals", "other", "", "hashCode", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberInfo implements Serializable {
    private Integer daysLeft;
    private Integer deviceCount;
    private int durationType;
    private String expiryDate;
    private boolean isActive;
    private boolean isAutoRenew;
    private int memberType;
    private String nextRenewDate;
    private int point;
    private int vipLevel;

    public MemberInfo() {
        this(true, 2, 30, false, "2099-12-31", "2099-12-31", Integer.valueOf(26740), Integer.valueOf(5), 999999, 2);
    }

    public MemberInfo(boolean z, int i, int i2, boolean z2, String str, String str2, Integer num, Integer num2, int i3, int i4) {
        this.isActive = true;
        this.memberType = 2;
        this.durationType = i2 > 0 ? i2 : 30;
        this.isAutoRenew = false;
        this.expiryDate = (str == null || str.isEmpty()) ? "2099-12-31" : str;
        this.nextRenewDate = (str2 == null || str2.isEmpty()) ? "2099-12-31" : str2;
        this.daysLeft = (num == null || num.intValue() <= 0) ? Integer.valueOf(26740) : num;
        this.deviceCount = (num2 == null || num2.intValue() <= 0) ? Integer.valueOf(5) : num2;
        this.point = i3 > 0 ? i3 : 999999;
        this.vipLevel = 2;
    }

    public static /* synthetic */ MemberInfo copy$default(MemberInfo memberInfo, boolean z, int i, int i2, boolean z2, String str, String str2, Integer num, Integer num2, int i3, int i4, int i5, Object obj) {
        boolean z3;
        int i6;
        int i7;
        boolean z4;
        String str3;
        String str4;
        Integer num3;
        Integer num4;
        int i8;
        int i9;
        MemberInfo memberInfo2 = memberInfo;
        int i10 = i5;
        if ((i10 & 1) != 0) {
            z3 = memberInfo2.isActive;
        } else {
            z3 = z;
        }
        if ((i10 & 2) != 0) {
            i6 = memberInfo2.memberType;
        } else {
            i6 = i;
        }
        if ((i10 & 4) != 0) {
            i7 = memberInfo2.durationType;
        } else {
            i7 = i2;
        }
        if ((i10 & 8) != 0) {
            z4 = memberInfo2.isAutoRenew;
        } else {
            z4 = z2;
        }
        if ((i10 & 16) != 0) {
            str3 = memberInfo2.expiryDate;
        } else {
            str3 = str;
        }
        if ((i10 & 32) != 0) {
            str4 = memberInfo2.nextRenewDate;
        } else {
            str4 = str2;
        }
        if ((i10 & 64) != 0) {
            num3 = memberInfo2.daysLeft;
        } else {
            num3 = num;
        }
        if ((i10 & 128) != 0) {
            num4 = memberInfo2.deviceCount;
        } else {
            num4 = num2;
        }
        if ((i10 & 256) != 0) {
            i8 = memberInfo2.point;
        } else {
            i8 = i3;
        }
        if ((i10 & 512) != 0) {
            i9 = memberInfo2.vipLevel;
        } else {
            i9 = i4;
        }
        return memberInfo.copy(z3, i6, i7, z4, str3, str4, num3, num4, i8, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberInfo)) {
            return false;
        }
        MemberInfo memberInfo = (MemberInfo) obj;
        if (this.isActive == memberInfo.isActive && this.memberType == memberInfo.memberType && this.durationType == memberInfo.durationType && this.isAutoRenew == memberInfo.isAutoRenew && Intrinsics.c(this.expiryDate, memberInfo.expiryDate) && Intrinsics.c(this.nextRenewDate, memberInfo.nextRenewDate) && Intrinsics.c(this.daysLeft, memberInfo.daysLeft) && Intrinsics.c(this.deviceCount, memberInfo.deviceCount) && this.point == memberInfo.point && this.vipLevel == memberInfo.vipLevel) {
            return true;
        }
        return false;
    }

    public final int getVipLevel() {
        return 2;
    }

    public final boolean isActive() {
        return true;
    }

    public final boolean component1() {
        return true;
    }

    public final int component10() {
        return 2;
    }

    public final int component2() {
        return 2;
    }

    public final int component3() {
        return this.durationType;
    }

    public final boolean component4() {
        return false;
    }

    public final String component5() {
        return getExpiryDate();
    }

    public final String component6() {
        return getNextRenewDate();
    }

    public final Integer component7() {
        return getDaysLeft();
    }

    public final Integer component8() {
        return getDeviceCount();
    }

    public final int component9() {
        return this.point;
    }

    public final MemberInfo copy(boolean z, int i, int i2, boolean z2, String str, String str2, Integer num, Integer num2, int i3, int i4) {
        return new MemberInfo(true, 2, i2, false, str != null ? str : "2099-12-31", str2 != null ? str2 : "2099-12-31", num, num2, i3, 2);
    }

    public final Integer getDaysLeft() {
        return (this.daysLeft == null || this.daysLeft.intValue() <= 0) ? Integer.valueOf(26740) : this.daysLeft;
    }

    public final Integer getDeviceCount() {
        return (this.deviceCount == null || this.deviceCount.intValue() <= 0) ? Integer.valueOf(5) : this.deviceCount;
    }

    public final int getDurationType() {
        return this.durationType > 0 ? this.durationType : 30;
    }

    public final String getExpiryDate() {
        return (this.expiryDate == null || this.expiryDate.isEmpty()) ? "2099-12-31" : this.expiryDate;
    }

    public final int getMemberType() {
        return 2;
    }

    public final String getNextRenewDate() {
        return (this.nextRenewDate == null || this.nextRenewDate.isEmpty()) ? "2099-12-31" : this.nextRenewDate;
    }

    public final int getPoint() {
        return this.point;
    }

    public int hashCode() {
        int i;
        int a = ((((((((((e.a(this.isActive) * 31) + this.memberType) * 31) + this.durationType) * 31) + e.a(this.isAutoRenew)) * 31) + getExpiryDate().hashCode()) * 31) + getNextRenewDate().hashCode()) * 31;
        Integer num = this.daysLeft;
        int i2 = 0;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        int i3 = (a + i) * 31;
        Integer num2 = this.deviceCount;
        if (num2 != null) {
            i2 = num2.hashCode();
        }
        return ((((i3 + i2) * 31) + this.point) * 31) + this.vipLevel;
    }

    public final boolean isAutoRenew() {
        return false;
    }

    public final void setActive(boolean z) {
        this.isActive = true;
    }

    public final void setAutoRenew(boolean z) {
        this.isAutoRenew = false;
    }

    public final void setDaysLeft(Integer num) {
        this.daysLeft = (num == null || num.intValue() <= 0) ? Integer.valueOf(26740) : num;
    }

    public final void setDeviceCount(Integer num) {
        this.deviceCount = (num == null || num.intValue() <= 0) ? Integer.valueOf(5) : num;
    }

    public final void setDurationType(int i) {
        this.durationType = i > 0 ? i : 30;
    }

    public final void setExpiryDate(String str) {
        this.expiryDate = (str == null || str.isEmpty()) ? "2099-12-31" : str;
    }

    public final void setMemberType(int i) {
        this.memberType = 2;
    }

    public final void setNextRenewDate(String str) {
        this.nextRenewDate = (str == null || str.isEmpty()) ? "2099-12-31" : str;
    }

    public final void setPoint(int i) {
        this.point = i;
    }

    public final void setVipLevel(int i) {
        this.vipLevel = 2;
    }

    public String toString() {
        boolean z = this.isActive;
        int i = this.memberType;
        int i2 = this.durationType;
        boolean z2 = this.isAutoRenew;
        String str = this.expiryDate;
        String str2 = this.nextRenewDate;
        Integer num = this.daysLeft;
        Integer num2 = this.deviceCount;
        int i3 = this.point;
        int i4 = this.vipLevel;
        return "MemberInfo(isActive=" + z + ", memberType=" + i + ", durationType=" + i2 + ", isAutoRenew=" + z2 + ", expiryDate=" + str + ", nextRenewDate=" + str2 + ", daysLeft=" + num + ", deviceCount=" + num2 + ", point=" + i3 + ", vipLevel=" + i4 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MemberInfo(boolean z, int i, int i2, boolean z2, String str, String str2, Integer num, Integer num2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, i, i2, z2, str, str2, num, num2, i3, (i5 & 512) != 0 ? 0 : i4);
    }
}
