/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskSubmitCheckInRes
implements Serializable {
    private final String date;
    private final int rewardAmount;
    private final int rewardType;

    public MemberTaskSubmitCheckInRes(String string2, int n8, int n9) {
        Intrinsics.h(string2, "date");
        this.date = string2;
        this.rewardType = n8;
        this.rewardAmount = n9;
    }

    public static /* synthetic */ MemberTaskSubmitCheckInRes copy$default(MemberTaskSubmitCheckInRes memberTaskSubmitCheckInRes, String string2, int n8, int n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = memberTaskSubmitCheckInRes.date;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = memberTaskSubmitCheckInRes.rewardType;
        }
        if ((n10 &= 4) != 0) {
            n9 = memberTaskSubmitCheckInRes.rewardAmount;
        }
        return memberTaskSubmitCheckInRes.copy(string2, n8, n9);
    }

    public final String component1() {
        return this.date;
    }

    public final int component2() {
        return this.rewardType;
    }

    public final int component3() {
        return this.rewardAmount;
    }

    public final MemberTaskSubmitCheckInRes copy(String string2, int n8, int n9) {
        Intrinsics.h(string2, "date");
        MemberTaskSubmitCheckInRes memberTaskSubmitCheckInRes = new MemberTaskSubmitCheckInRes(string2, n8, n9);
        return memberTaskSubmitCheckInRes;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MemberTaskSubmitCheckInRes;
        if (n8 == 0) {
            return false;
        }
        object = (MemberTaskSubmitCheckInRes)object;
        String string2 = this.date;
        String string3 = ((MemberTaskSubmitCheckInRes)object).date;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.rewardType;
        int n9 = ((MemberTaskSubmitCheckInRes)object).rewardType;
        if (n8 != n9) {
            return false;
        }
        n8 = this.rewardAmount;
        int n10 = ((MemberTaskSubmitCheckInRes)object).rewardAmount;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final String getDate() {
        return this.date;
    }

    public final int getRewardAmount() {
        return this.rewardAmount;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    public int hashCode() {
        int n8 = this.date.hashCode() * 31;
        int n9 = this.rewardType;
        n8 = (n8 + n9) * 31;
        n9 = this.rewardAmount;
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.date;
        int n8 = this.rewardType;
        int n9 = this.rewardAmount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberTaskSubmitCheckInRes(date=");
        stringBuilder.append(string2);
        stringBuilder.append(", rewardType=");
        stringBuilder.append(n8);
        stringBuilder.append(", rewardAmount=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

