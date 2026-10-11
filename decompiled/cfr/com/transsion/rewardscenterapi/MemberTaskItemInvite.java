/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskItemInvite
implements Serializable {
    private final int friendSeq;
    private final int rewardAmount;
    private final String rewardId;
    private final int rewardType;
    private int status;

    public MemberTaskItemInvite(String string2, int n8, int n9, int n10, int n11) {
        Intrinsics.h(string2, "rewardId");
        this.rewardId = string2;
        this.rewardType = n8;
        this.rewardAmount = n9;
        this.friendSeq = n10;
        this.status = n11;
    }

    public /* synthetic */ MemberTaskItemInvite(String string2, int n8, int n9, int n10, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        int n13 = n12 & 2;
        int n14 = n13 != 0 ? 0 : n8;
        n8 = n12 & 4;
        int n15 = n8 != 0 ? 0 : n9;
        n8 = n12 & 8;
        int n16 = n8 != 0 ? 0 : n10;
        n8 = n12 & 0x10;
        int n17 = n8 != 0 ? 0 : n11;
        this(string2, n14, n15, n16, n17);
    }

    public static /* synthetic */ MemberTaskItemInvite copy$default(MemberTaskItemInvite memberTaskItemInvite, String string2, int n8, int n9, int n10, int n11, int n12, Object object) {
        int n13 = n12 & 1;
        if (n13 != 0) {
            string2 = memberTaskItemInvite.rewardId;
        }
        if ((n13 = n12 & 2) != 0) {
            n8 = memberTaskItemInvite.rewardType;
        }
        n13 = n8;
        n8 = n12 & 4;
        if (n8 != 0) {
            n9 = memberTaskItemInvite.rewardAmount;
        }
        int n14 = n9;
        n8 = n12 & 8;
        if (n8 != 0) {
            n10 = memberTaskItemInvite.friendSeq;
        }
        int n15 = n10;
        n8 = n12 & 0x10;
        if (n8 != 0) {
            n11 = memberTaskItemInvite.status;
        }
        int n16 = n11;
        n10 = n13;
        n11 = n14;
        n12 = n15;
        n13 = n16;
        return memberTaskItemInvite.copy(string2, n10, n14, n15, n16);
    }

    public final String component1() {
        return this.rewardId;
    }

    public final int component2() {
        return this.rewardType;
    }

    public final int component3() {
        return this.rewardAmount;
    }

    public final int component4() {
        return this.friendSeq;
    }

    public final int component5() {
        return this.status;
    }

    public final MemberTaskItemInvite copy(String string2, int n8, int n9, int n10, int n11) {
        Intrinsics.h(string2, "rewardId");
        MemberTaskItemInvite memberTaskItemInvite = new MemberTaskItemInvite(string2, n8, n9, n10, n11);
        return memberTaskItemInvite;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MemberTaskItemInvite;
        if (n8 == 0) {
            return false;
        }
        object = (MemberTaskItemInvite)object;
        String string2 = this.rewardId;
        String string3 = ((MemberTaskItemInvite)object).rewardId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.rewardType;
        int n9 = ((MemberTaskItemInvite)object).rewardType;
        if (n8 != n9) {
            return false;
        }
        n8 = this.rewardAmount;
        n9 = ((MemberTaskItemInvite)object).rewardAmount;
        if (n8 != n9) {
            return false;
        }
        n8 = this.friendSeq;
        n9 = ((MemberTaskItemInvite)object).friendSeq;
        if (n8 != n9) {
            return false;
        }
        n8 = this.status;
        int n10 = ((MemberTaskItemInvite)object).status;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getFriendSeq() {
        return this.friendSeq;
    }

    public final int getRewardAmount() {
        return this.rewardAmount;
    }

    public final String getRewardId() {
        return this.rewardId;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int n8 = this.rewardId.hashCode() * 31;
        int n9 = this.rewardType;
        n8 = (n8 + n9) * 31;
        n9 = this.rewardAmount;
        n8 = (n8 + n9) * 31;
        n9 = this.friendSeq;
        n8 = (n8 + n9) * 31;
        n9 = this.status;
        return n8 + n9;
    }

    public final void setStatus(int n8) {
        this.status = n8;
    }

    public String toString() {
        String string2 = this.rewardId;
        int n8 = this.rewardType;
        int n9 = this.rewardAmount;
        int n10 = this.friendSeq;
        int n11 = this.status;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberTaskItemInvite(rewardId=");
        stringBuilder.append(string2);
        stringBuilder.append(", rewardType=");
        stringBuilder.append(n8);
        stringBuilder.append(", rewardAmount=");
        stringBuilder.append(n9);
        stringBuilder.append(", friendSeq=");
        stringBuilder.append(n10);
        stringBuilder.append(", status=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

