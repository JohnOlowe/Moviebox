/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskRewardInfo
implements Serializable {
    private final String description;
    private final int duration;

    public MemberTaskRewardInfo(String string2, int n8) {
        Intrinsics.h(string2, "description");
        this.description = string2;
        this.duration = n8;
    }

    public static /* synthetic */ MemberTaskRewardInfo copy$default(MemberTaskRewardInfo memberTaskRewardInfo, String string2, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = memberTaskRewardInfo.description;
        }
        if ((n9 &= 2) != 0) {
            n8 = memberTaskRewardInfo.duration;
        }
        return memberTaskRewardInfo.copy(string2, n8);
    }

    public final String component1() {
        return this.description;
    }

    public final int component2() {
        return this.duration;
    }

    public final MemberTaskRewardInfo copy(String string2, int n8) {
        Intrinsics.h(string2, "description");
        MemberTaskRewardInfo memberTaskRewardInfo = new MemberTaskRewardInfo(string2, n8);
        return memberTaskRewardInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MemberTaskRewardInfo;
        if (n8 == 0) {
            return false;
        }
        object = (MemberTaskRewardInfo)object;
        String string2 = this.description;
        String string3 = ((MemberTaskRewardInfo)object).description;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.duration;
        int n9 = ((MemberTaskRewardInfo)object).duration;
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

    public int hashCode() {
        int n8 = this.description.hashCode() * 31;
        int n9 = this.duration;
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.description;
        int n8 = this.duration;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberTaskRewardInfo(description=");
        stringBuilder.append(string2);
        stringBuilder.append(", duration=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

