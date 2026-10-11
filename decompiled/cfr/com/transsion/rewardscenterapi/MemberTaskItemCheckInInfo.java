/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskItemCheckInInfo
implements Serializable {
    private final String date;
    private boolean hasCheckIn;
    private final boolean isToday;
    private final String rewardAmount;
    private final int rewardType;

    public MemberTaskItemCheckInInfo() {
        this(0, null, false, false, null, 31, null);
    }

    public MemberTaskItemCheckInInfo(int n8, String string2, boolean bl, boolean bl2, String string3) {
        this.rewardType = n8;
        this.rewardAmount = string2;
        this.isToday = bl;
        this.hasCheckIn = bl2;
        this.date = string3;
    }

    public /* synthetic */ MemberTaskItemCheckInInfo(int n8, String string2, boolean bl, boolean bl2, String string3, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        String string4;
        int n10 = n9 & 1;
        boolean bl3 = false;
        n10 = n10 != 0 ? 0 : n8;
        n8 = n9 & 2;
        String string5 = n8 != 0 ? null : string2;
        n8 = n9 & 4;
        boolean bl4 = n8 != 0 ? false : bl;
        n8 = n9 & 8;
        if (n8 == 0) {
            bl3 = bl2;
        }
        n8 = n9 & 0x10;
        if (n8 != 0) {
            n9 = 0;
            string4 = null;
        } else {
            string4 = string3;
        }
        bl2 = bl4;
        this(n10, string5, bl4, bl3, string4);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ MemberTaskItemCheckInInfo copy$default(MemberTaskItemCheckInInfo memberTaskItemCheckInInfo, int n8, String object, boolean bl, boolean bl2, String string2, int n9, Object object2) {
        String string3;
        boolean bl3;
        boolean bl4;
        void var6_8;
        int n10 = var6_8 & 1;
        if (n10 != 0) {
            n8 = memberTaskItemCheckInInfo.rewardType;
        }
        if ((n10 = var6_8 & 2) != 0) {
            object = memberTaskItemCheckInInfo.rewardAmount;
        }
        Object object3 = object;
        int n11 = var6_8 & 4;
        if (n11 != 0) {
            bl4 = memberTaskItemCheckInInfo.isToday;
        }
        void var10_12 = bl4;
        n11 = var6_8 & 8;
        if (n11 != 0) {
            bl3 = memberTaskItemCheckInInfo.hasCheckIn;
        }
        void var11_13 = bl3;
        n11 = var6_8 & 0x10;
        if (n11 != 0) {
            string3 = memberTaskItemCheckInInfo.date;
        }
        object = memberTaskItemCheckInInfo;
        int n12 = n8;
        Object object4 = object3;
        var6_8 = var11_13;
        object3 = string3;
        return memberTaskItemCheckInInfo.copy(n8, (String)object4, (boolean)var10_12, (boolean)var11_13, string3);
    }

    public final int component1() {
        return this.rewardType;
    }

    public final String component2() {
        return this.rewardAmount;
    }

    public final boolean component3() {
        return this.isToday;
    }

    public final boolean component4() {
        return this.hasCheckIn;
    }

    public final String component5() {
        return this.date;
    }

    public final MemberTaskItemCheckInInfo copy(int n8, String string2, boolean bl, boolean bl2, String string3) {
        MemberTaskItemCheckInInfo memberTaskItemCheckInInfo = new MemberTaskItemCheckInInfo(n8, string2, bl, bl2, string3);
        return memberTaskItemCheckInInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MemberTaskItemCheckInInfo;
        if (n8 == 0) {
            return false;
        }
        object = (MemberTaskItemCheckInInfo)object;
        n8 = this.rewardType;
        int n9 = ((MemberTaskItemCheckInInfo)object).rewardType;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.rewardAmount;
        String string3 = ((MemberTaskItemCheckInInfo)object).rewardAmount;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.isToday ? 1 : 0;
        n9 = ((MemberTaskItemCheckInInfo)object).isToday ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.hasCheckIn ? 1 : 0;
        n9 = ((MemberTaskItemCheckInInfo)object).hasCheckIn ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        string2 = this.date;
        object = ((MemberTaskItemCheckInInfo)object).date;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getDate() {
        return this.date;
    }

    public final boolean getHasCheckIn() {
        return this.hasCheckIn;
    }

    public final String getRewardAmount() {
        return this.rewardAmount;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    public int hashCode() {
        int n8;
        int n9 = this.rewardType * 31;
        String string2 = this.rewardAmount;
        int n10 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.isToday);
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.hasCheckIn);
        n9 = (n9 + n8) * 31;
        string2 = this.date;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n9 + n10;
    }

    public final boolean isToday() {
        return this.isToday;
    }

    public final void setHasCheckIn(boolean bl) {
        this.hasCheckIn = bl;
    }

    public String toString() {
        int n8 = this.rewardType;
        String string2 = this.rewardAmount;
        boolean bl = this.isToday;
        boolean bl2 = this.hasCheckIn;
        String string3 = this.date;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberTaskItemCheckInInfo(rewardType=");
        stringBuilder.append(n8);
        stringBuilder.append(", rewardAmount=");
        stringBuilder.append(string2);
        stringBuilder.append(", isToday=");
        stringBuilder.append(bl);
        stringBuilder.append(", hasCheckIn=");
        stringBuilder.append(bl2);
        stringBuilder.append(", date=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

