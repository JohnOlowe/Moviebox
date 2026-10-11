/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskItemCheckInInfo
implements Serializable {
    private final String date;
    private boolean hasCheckIn;
    private final boolean isToday;
    private final int rewardAmount;
    private final int rewardType;

    public MemberTaskItemCheckInInfo(String string2, boolean bl, boolean bl2, int n8, int n9) {
        Intrinsics.h(string2, "date");
        this.date = string2;
        this.isToday = bl;
        this.hasCheckIn = bl2;
        this.rewardType = n8;
        this.rewardAmount = n9;
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ MemberTaskItemCheckInInfo copy$default(MemberTaskItemCheckInInfo memberTaskItemCheckInInfo, String string2, boolean bl, boolean bl2, int n8, int n9, int n10, Object object) {
        int n11;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        void var6_10;
        boolean bl6 = var6_10 & true;
        if (bl6) {
            string2 = memberTaskItemCheckInInfo.date;
        }
        if (bl6 = var6_10 & 2) {
            bl5 = memberTaskItemCheckInInfo.isToday;
        }
        bl6 = bl5;
        int n12 = var6_10 & 4;
        if (n12 != 0) {
            bl4 = memberTaskItemCheckInInfo.hasCheckIn;
        }
        void var9_13 = bl4;
        int n13 = var6_10 & 8;
        if (n13 != 0) {
            bl3 = memberTaskItemCheckInInfo.rewardType;
        }
        void var10_14 = bl3;
        int n14 = var6_10 & 0x10;
        if (n14 != 0) {
            n11 = memberTaskItemCheckInInfo.rewardAmount;
        }
        void var11_15 = n11;
        bl3 = bl6;
        n11 = var9_13;
        var6_10 = var10_14;
        bl6 = var11_15;
        return memberTaskItemCheckInInfo.copy(string2, bl3, (boolean)var9_13, (int)var10_14, (int)var11_15);
    }

    public final String component1() {
        return this.date;
    }

    public final boolean component2() {
        return this.isToday;
    }

    public final boolean component3() {
        return this.hasCheckIn;
    }

    public final int component4() {
        return this.rewardType;
    }

    public final int component5() {
        return this.rewardAmount;
    }

    public final MemberTaskItemCheckInInfo copy(String string2, boolean bl, boolean bl2, int n8, int n9) {
        Intrinsics.h(string2, "date");
        MemberTaskItemCheckInInfo memberTaskItemCheckInInfo = new MemberTaskItemCheckInInfo(string2, bl, bl2, n8, n9);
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
        String string2 = this.date;
        String string3 = ((MemberTaskItemCheckInInfo)object).date;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.isToday;
        int n9 = ((MemberTaskItemCheckInInfo)object).isToday;
        if (n8 != n9) {
            return false;
        }
        n8 = this.hasCheckIn;
        n9 = ((MemberTaskItemCheckInInfo)object).hasCheckIn;
        if (n8 != n9) {
            return false;
        }
        n8 = this.rewardType;
        n9 = ((MemberTaskItemCheckInInfo)object).rewardType;
        if (n8 != n9) {
            return false;
        }
        n8 = this.rewardAmount;
        int n10 = ((MemberTaskItemCheckInInfo)object).rewardAmount;
        if (n8 != n10) {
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

    public final int getRewardAmount() {
        return this.rewardAmount;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    public int hashCode() {
        int n8 = this.date.hashCode() * 31;
        int n9 = e.a(this.isToday);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.hasCheckIn);
        n8 = (n8 + n9) * 31;
        n9 = this.rewardType;
        n8 = (n8 + n9) * 31;
        n9 = this.rewardAmount;
        return n8 + n9;
    }

    public final boolean isToday() {
        return this.isToday;
    }

    public final void setHasCheckIn(boolean bl) {
        this.hasCheckIn = bl;
    }

    public String toString() {
        String string2 = this.date;
        boolean bl = this.isToday;
        boolean bl2 = this.hasCheckIn;
        int n8 = this.rewardType;
        int n9 = this.rewardAmount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberTaskItemCheckInInfo(date=");
        stringBuilder.append(string2);
        stringBuilder.append(", isToday=");
        stringBuilder.append(bl);
        stringBuilder.append(", hasCheckIn=");
        stringBuilder.append(bl2);
        stringBuilder.append(", rewardType=");
        stringBuilder.append(n8);
        stringBuilder.append(", rewardAmount=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

