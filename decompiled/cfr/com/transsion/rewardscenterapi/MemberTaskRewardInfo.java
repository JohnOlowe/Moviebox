/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskRewardInfo
implements Serializable {
    private final String description;
    private final int duration;

    public MemberTaskRewardInfo() {
        this(0, null, 3, null);
    }

    public MemberTaskRewardInfo(int n8, String string2) {
        this.duration = n8;
        this.description = string2;
    }

    public /* synthetic */ MemberTaskRewardInfo(int n8, String string2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = 0;
        }
        if ((n9 &= 2) != 0) {
            string2 = null;
        }
        this(n8, string2);
    }

    public static /* synthetic */ MemberTaskRewardInfo copy$default(MemberTaskRewardInfo memberTaskRewardInfo, int n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = memberTaskRewardInfo.duration;
        }
        if ((n9 &= 2) != 0) {
            string2 = memberTaskRewardInfo.description;
        }
        return memberTaskRewardInfo.copy(n8, string2);
    }

    public final int component1() {
        return this.duration;
    }

    public final String component2() {
        return this.description;
    }

    public final MemberTaskRewardInfo copy(int n8, String string2) {
        MemberTaskRewardInfo memberTaskRewardInfo = new MemberTaskRewardInfo(n8, string2);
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
        n8 = this.duration;
        int n9 = ((MemberTaskRewardInfo)object).duration;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.description;
        object = ((MemberTaskRewardInfo)object).description;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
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
        int n8;
        int n9 = this.duration * 31;
        String string2 = this.description;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n9 + n8;
    }

    public String toString() {
        int n8 = this.duration;
        String string2 = this.description;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberTaskRewardInfo(duration=");
        stringBuilder.append(n8);
        stringBuilder.append(", description=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

