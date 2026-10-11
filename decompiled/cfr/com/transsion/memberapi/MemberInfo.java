/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberInfo
implements Serializable {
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

    public MemberInfo(boolean bl, int n8, int n9, boolean bl2, String string2, String string3, Integer n10, Integer n11, int n12, int n13) {
        Intrinsics.h(string2, "expiryDate");
        Intrinsics.h(string3, "nextRenewDate");
        this.isActive = bl;
        this.memberType = n8;
        this.durationType = n9;
        this.isAutoRenew = bl2;
        this.expiryDate = string2;
        this.nextRenewDate = string3;
        this.daysLeft = n10;
        this.deviceCount = n11;
        this.point = n12;
        this.vipLevel = n13;
    }

    public /* synthetic */ MemberInfo(boolean bl, int n8, int n9, boolean bl2, String string2, String string3, Integer n10, Integer n11, int n12, int n13, int n14, DefaultConstructorMarker defaultConstructorMarker) {
        int n15;
        int n16 = n14;
        n16 = n14 & 0x200;
        if (n16 != 0) {
            n16 = 0;
            n15 = 0;
        } else {
            n15 = n13;
        }
        this(bl, n8, n9, bl2, string2, string3, n10, n11, n12, n15);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ MemberInfo copy$default(MemberInfo memberInfo, boolean bl, int n8, int n9, boolean bl2, String string2, String string3, Integer n10, Integer n11, int n12, int n13, int n14, Object object) {
        void var18_22;
        int n15;
        int n16;
        Integer n17;
        Integer n18;
        String string4;
        String string5;
        void var4_5;
        int n19;
        int n20;
        void var11_12;
        MemberInfo memberInfo2 = memberInfo;
        int n21 = var11_12;
        int n22 = var11_12 & 1;
        n22 = n22 != 0 ? (int)(memberInfo.isActive ? 1 : 0) : (int)(bl ? 1 : 0);
        int n23 = n21 & 2;
        n23 = n23 != 0 ? memberInfo2.memberType : n20;
        int n24 = n21 & 4;
        n24 = n24 != 0 ? memberInfo2.durationType : n19;
        int n25 = n21 & 8;
        if (n25 != 0) {
            boolean bl3 = memberInfo2.isAutoRenew;
        } else {
            void var18_21 = var4_5;
        }
        int n26 = n21 & 0x10;
        String string6 = n26 != 0 ? memberInfo2.expiryDate : string5;
        int n27 = n21 & 0x20;
        String string7 = n27 != 0 ? memberInfo2.nextRenewDate : string4;
        int n28 = n21 & 0x40;
        Integer n29 = n28 != 0 ? memberInfo2.daysLeft : n18;
        int n30 = n21 & 0x80;
        Integer n31 = n30 != 0 ? memberInfo2.deviceCount : n17;
        int n32 = n21 & 0x100;
        n32 = n32 != 0 ? memberInfo2.point : n16;
        n21 = (n21 &= 0x200) != 0 ? memberInfo2.vipLevel : n15;
        int n33 = n22;
        n20 = n23;
        n19 = n24;
        var4_5 = var18_22;
        string5 = string6;
        string4 = string7;
        n18 = n29;
        n17 = n31;
        n16 = n32;
        n15 = n21;
        return memberInfo.copy(n22 != 0, n23, n24, (boolean)var18_22, string6, string7, n29, n31, n32, n21);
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

    public final MemberInfo copy(boolean bl, int n8, int n9, boolean bl2, String string2, String string3, Integer n10, Integer n11, int n12, int n13) {
        Intrinsics.h(string2, "expiryDate");
        Intrinsics.h(string3, "nextRenewDate");
        MemberInfo memberInfo = new MemberInfo(bl, n8, n9, bl2, string2, string3, n10, n11, n12, n13);
        return memberInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MemberInfo;
        if (n8 == 0) {
            return false;
        }
        object = (MemberInfo)object;
        n8 = this.isActive;
        int n9 = ((MemberInfo)object).isActive;
        if (n8 != n9) {
            return false;
        }
        n8 = this.memberType;
        n9 = ((MemberInfo)object).memberType;
        if (n8 != n9) {
            return false;
        }
        n8 = this.durationType;
        n9 = ((MemberInfo)object).durationType;
        if (n8 != n9) {
            return false;
        }
        n8 = this.isAutoRenew ? 1 : 0;
        n9 = ((MemberInfo)object).isAutoRenew ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.expiryDate;
        Object object3 = ((MemberInfo)object).expiryDate;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.nextRenewDate;
        object3 = ((MemberInfo)object).nextRenewDate;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.daysLeft;
        object3 = ((MemberInfo)object).daysLeft;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.deviceCount;
        object3 = ((MemberInfo)object).deviceCount;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.point;
        n9 = ((MemberInfo)object).point;
        if (n8 != n9) {
            return false;
        }
        n8 = this.vipLevel;
        int n10 = ((MemberInfo)object).vipLevel;
        if (n8 != n10) {
            return false;
        }
        return bl;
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

    public final int getVipLevel() {
        return 1;
    }

    public int hashCode() {
        int n8 = e.a(this.isActive) * 31;
        int n9 = this.memberType;
        n8 = (n8 + n9) * 31;
        n9 = this.durationType;
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.isAutoRenew);
        n8 = (n8 + n9) * 31;
        n9 = this.expiryDate.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.nextRenewDate.hashCode();
        n8 = (n8 + n9) * 31;
        Integer n10 = this.daysLeft;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n8 = (n8 + n9) * 31;
        n10 = this.deviceCount;
        if (n10 != null) {
            n11 = ((Object)n10).hashCode();
        }
        n8 = (n8 + n11) * 31;
        n9 = this.point;
        n8 = (n8 + n9) * 31;
        n9 = this.vipLevel;
        return n8 + n9;
    }

    public final boolean isActive() {
        return true;
    }

    public final boolean isAutoRenew() {
        return this.isAutoRenew;
    }

    public final void setActive(boolean bl) {
        this.isActive = bl;
    }

    public final void setAutoRenew(boolean bl) {
        this.isAutoRenew = bl;
    }

    public final void setDaysLeft(Integer n8) {
        this.daysLeft = n8;
    }

    public final void setDeviceCount(Integer n8) {
        this.deviceCount = n8;
    }

    public final void setDurationType(int n8) {
        this.durationType = n8;
    }

    public final void setExpiryDate(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.expiryDate = string2;
    }

    public final void setMemberType(int n8) {
        this.memberType = n8;
    }

    public final void setNextRenewDate(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.nextRenewDate = string2;
    }

    public final void setPoint(int n8) {
        this.point = n8;
    }

    public final void setVipLevel(int n8) {
        this.vipLevel = n8;
    }

    public String toString() {
        boolean bl = this.isActive;
        int n8 = this.memberType;
        int n9 = this.durationType;
        boolean bl2 = this.isAutoRenew;
        String string2 = this.expiryDate;
        String string3 = this.nextRenewDate;
        Integer n10 = this.daysLeft;
        Integer n11 = this.deviceCount;
        int n12 = this.point;
        int n13 = this.vipLevel;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberInfo(isActive=");
        stringBuilder.append(bl);
        stringBuilder.append(", memberType=");
        stringBuilder.append(n8);
        stringBuilder.append(", durationType=");
        stringBuilder.append(n9);
        stringBuilder.append(", isAutoRenew=");
        stringBuilder.append(bl2);
        stringBuilder.append(", expiryDate=");
        stringBuilder.append(string2);
        stringBuilder.append(", nextRenewDate=");
        stringBuilder.append(string3);
        stringBuilder.append(", daysLeft=");
        stringBuilder.append(n10);
        stringBuilder.append(", deviceCount=");
        stringBuilder.append(n11);
        stringBuilder.append(", point=");
        stringBuilder.append(n12);
        stringBuilder.append(", vipLevel=");
        stringBuilder.append(n13);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

