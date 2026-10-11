/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class RewardInfo
implements Serializable {
    private String description;
    private int duration;
    private String notice;

    public RewardInfo(String string2, String string3, int n8) {
        Intrinsics.h(string2, "description");
        Intrinsics.h(string3, "notice");
        this.description = string2;
        this.notice = string3;
        this.duration = n8;
    }

    public static /* synthetic */ RewardInfo copy$default(RewardInfo rewardInfo, String string2, String string3, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = rewardInfo.description;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = rewardInfo.notice;
        }
        if ((n9 &= 4) != 0) {
            n8 = rewardInfo.duration;
        }
        return rewardInfo.copy(string2, string3, n8);
    }

    public final String component1() {
        return this.description;
    }

    public final String component2() {
        return this.notice;
    }

    public final int component3() {
        return this.duration;
    }

    public final RewardInfo copy(String string2, String string3, int n8) {
        Intrinsics.h(string2, "description");
        Intrinsics.h(string3, "notice");
        RewardInfo rewardInfo = new RewardInfo(string2, string3, n8);
        return rewardInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof RewardInfo;
        if (n8 == 0) {
            return false;
        }
        object = (RewardInfo)object;
        String string2 = this.description;
        String string3 = ((RewardInfo)object).description;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.notice;
        string3 = ((RewardInfo)object).notice;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.duration;
        int n9 = ((RewardInfo)object).duration;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getNotice() {
        return this.notice;
    }

    public int hashCode() {
        int n8 = this.description.hashCode() * 31;
        int n9 = this.notice.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.duration;
        return n8 + n9;
    }

    public final void setDescription(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.description = string2;
    }

    public final void setDuration(int n8) {
        this.duration = n8;
    }

    public final void setNotice(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.notice = string2;
    }

    public String toString() {
        String string2 = this.description;
        String string3 = this.notice;
        int n8 = this.duration;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RewardInfo(description=");
        stringBuilder.append(string2);
        stringBuilder.append(", notice=");
        stringBuilder.append(string3);
        stringBuilder.append(", duration=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

