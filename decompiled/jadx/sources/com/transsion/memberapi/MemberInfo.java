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

    public MemberInfo(boolean z10, int i11, int i12, boolean z11, String str, String str2, Integer num, Integer num2, int i13, int i14) {
        Intrinsics.h(str, "expiryDate");
        Intrinsics.h(str2, "nextRenewDate");
        this.isActive = z10;
        this.memberType = i11;
        this.durationType = i12;
        this.isAutoRenew = z11;
        this.expiryDate = str;
        this.nextRenewDate = str2;
        this.daysLeft = num;
        this.deviceCount = num2;
        this.point = i13;
        this.vipLevel = i14;
    }

    public static /* synthetic */ MemberInfo copy$default(MemberInfo memberInfo, boolean z10, int i11, int i12, boolean z11, String str, String str2, Integer num, Integer num2, int i13, int i14, int i15, Object obj) {
        boolean z12;
        int i16;
        int i17;
        boolean z13;
        String str3;
        String str4;
        Integer num3;
        Integer num4;
        int i18;
        int i19;
        MemberInfo memberInfo2 = memberInfo;
        int i20 = i15;
        if ((i20 & 1) != 0) {
            z12 = memberInfo2.isActive;
        } else {
            z12 = z10;
        }
        if ((i20 & 2) != 0) {
            i16 = memberInfo2.memberType;
        } else {
            i16 = i11;
        }
        if ((i20 & 4) != 0) {
            i17 = memberInfo2.durationType;
        } else {
            i17 = i12;
        }
        if ((i20 & 8) != 0) {
            z13 = memberInfo2.isAutoRenew;
        } else {
            z13 = z11;
        }
        if ((i20 & 16) != 0) {
            str3 = memberInfo2.expiryDate;
        } else {
            str3 = str;
        }
        if ((i20 & 32) != 0) {
            str4 = memberInfo2.nextRenewDate;
        } else {
            str4 = str2;
        }
        if ((i20 & 64) != 0) {
            num3 = memberInfo2.daysLeft;
        } else {
            num3 = num;
        }
        if ((i20 & 128) != 0) {
            num4 = memberInfo2.deviceCount;
        } else {
            num4 = num2;
        }
        if ((i20 & 256) != 0) {
            i18 = memberInfo2.point;
        } else {
            i18 = i13;
        }
        if ((i20 & 512) != 0) {
            i19 = memberInfo2.vipLevel;
        } else {
            i19 = i14;
        }
        return memberInfo.copy(z12, i16, i17, z13, str3, str4, num3, num4, i18, i19);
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
        return 1;
    }

    public final boolean isActive() {
        return true;
    }

    public final boolean component1() {
        return this.isActive;
    }

    public final int component10() {
        return this.vipLevel;
    }

    public final int component2() {
        return this.memberType;
    }

    public final int component3() {
        return this.durationType;
    }

    public final boolean component4() {
        return this.isAutoRenew;
    }

    public final String component5() {
        return this.expiryDate;
    }

    public final String component6() {
        return this.nextRenewDate;
    }

    public final Integer component7() {
        return this.daysLeft;
    }

    public final Integer component8() {
        return this.deviceCount;
    }

    public final int component9() {
        return this.point;
    }

    public final MemberInfo copy(boolean z10, int i11, int i12, boolean z11, String str, String str2, Integer num, Integer num2, int i13, int i14) {
        String str3 = str;
        Intrinsics.h(str3, "expiryDate");
        String str4 = str2;
        Intrinsics.h(str4, "nextRenewDate");
        return new MemberInfo(z10, i11, i12, z11, str3, str4, num, num2, i13, i14);
    }

    public final Integer getDaysLeft() {
        return this.daysLeft;
    }

    public final Integer getDeviceCount() {
        return this.deviceCount;
    }

    public final int getDurationType() {
        return this.durationType;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final int getMemberType() {
        return this.memberType;
    }

    public final String getNextRenewDate() {
        return this.nextRenewDate;
    }

    public final int getPoint() {
        return this.point;
    }

    public int hashCode() {
        int i11;
        int a11 = ((((((((((e.a(this.isActive) * 31) + this.memberType) * 31) + this.durationType) * 31) + e.a(this.isAutoRenew)) * 31) + this.expiryDate.hashCode()) * 31) + this.nextRenewDate.hashCode()) * 31;
        Integer num = this.daysLeft;
        int i12 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i13 = (a11 + i11) * 31;
        Integer num2 = this.deviceCount;
        if (num2 != null) {
            i12 = num2.hashCode();
        }
        return ((((i13 + i12) * 31) + this.point) * 31) + this.vipLevel;
    }

    public final boolean isAutoRenew() {
        return this.isAutoRenew;
    }

    public final void setActive(boolean z10) {
        this.isActive = z10;
    }

    public final void setAutoRenew(boolean z10) {
        this.isAutoRenew = z10;
    }

    public final void setDaysLeft(Integer num) {
        this.daysLeft = num;
    }

    public final void setDeviceCount(Integer num) {
        this.deviceCount = num;
    }

    public final void setDurationType(int i11) {
        this.durationType = i11;
    }

    public final void setExpiryDate(String str) {
        Intrinsics.h(str, "<set-?>");
        this.expiryDate = str;
    }

    public final void setMemberType(int i11) {
        this.memberType = i11;
    }

    public final void setNextRenewDate(String str) {
        Intrinsics.h(str, "<set-?>");
        this.nextRenewDate = str;
    }

    public final void setPoint(int i11) {
        this.point = i11;
    }

    public final void setVipLevel(int i11) {
        this.vipLevel = i11;
    }

    public String toString() {
        boolean z10 = this.isActive;
        int i11 = this.memberType;
        int i12 = this.durationType;
        boolean z11 = this.isAutoRenew;
        String str = this.expiryDate;
        String str2 = this.nextRenewDate;
        Integer num = this.daysLeft;
        Integer num2 = this.deviceCount;
        int i13 = this.point;
        int i14 = this.vipLevel;
        return "MemberInfo(isActive=" + z10 + ", memberType=" + i11 + ", durationType=" + i12 + ", isAutoRenew=" + z11 + ", expiryDate=" + str + ", nextRenewDate=" + str2 + ", daysLeft=" + num + ", deviceCount=" + num2 + ", point=" + i13 + ", vipLevel=" + i14 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MemberInfo(boolean z10, int i11, int i12, boolean z11, String str, String str2, Integer num, Integer num2, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, i11, i12, z11, str, str2, num, num2, i13, (i15 & 512) != 0 ? 0 : i14);
    }
}
