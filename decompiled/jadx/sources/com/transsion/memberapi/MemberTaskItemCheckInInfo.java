package com.transsion.memberapi;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000e\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006 "}, d2 = {"Lcom/transsion/memberapi/MemberTaskItemCheckInInfo;", "Ljava/io/Serializable;", "date", "", "isToday", "", "hasCheckIn", "rewardType", "", "rewardAmount", "<init>", "(Ljava/lang/String;ZZII)V", "getDate", "()Ljava/lang/String;", "()Z", "getHasCheckIn", "setHasCheckIn", "(Z)V", "getRewardType", "()I", "getRewardAmount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberTaskItemCheckInInfo implements Serializable {
    private final String date;
    private boolean hasCheckIn;
    private final boolean isToday;
    private final int rewardAmount;
    private final int rewardType;

    public MemberTaskItemCheckInInfo(String str, boolean z10, boolean z11, int i11, int i12) {
        Intrinsics.h(str, "date");
        this.date = str;
        this.isToday = z10;
        this.hasCheckIn = z11;
        this.rewardType = i11;
        this.rewardAmount = i12;
    }

    public static /* synthetic */ MemberTaskItemCheckInInfo copy$default(MemberTaskItemCheckInInfo memberTaskItemCheckInInfo, String str, boolean z10, boolean z11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = memberTaskItemCheckInInfo.date;
        }
        if ((i13 & 2) != 0) {
            z10 = memberTaskItemCheckInInfo.isToday;
        }
        boolean z12 = z10;
        if ((i13 & 4) != 0) {
            z11 = memberTaskItemCheckInInfo.hasCheckIn;
        }
        boolean z13 = z11;
        if ((i13 & 8) != 0) {
            i11 = memberTaskItemCheckInInfo.rewardType;
        }
        int i14 = i11;
        if ((i13 & 16) != 0) {
            i12 = memberTaskItemCheckInInfo.rewardAmount;
        }
        return memberTaskItemCheckInInfo.copy(str, z12, z13, i14, i12);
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

    public final MemberTaskItemCheckInInfo copy(String str, boolean z10, boolean z11, int i11, int i12) {
        Intrinsics.h(str, "date");
        return new MemberTaskItemCheckInInfo(str, z10, z11, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberTaskItemCheckInInfo)) {
            return false;
        }
        MemberTaskItemCheckInInfo memberTaskItemCheckInInfo = (MemberTaskItemCheckInInfo) obj;
        if (Intrinsics.c(this.date, memberTaskItemCheckInInfo.date) && this.isToday == memberTaskItemCheckInInfo.isToday && this.hasCheckIn == memberTaskItemCheckInInfo.hasCheckIn && this.rewardType == memberTaskItemCheckInInfo.rewardType && this.rewardAmount == memberTaskItemCheckInInfo.rewardAmount) {
            return true;
        }
        return false;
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
        return (((((((this.date.hashCode() * 31) + e.a(this.isToday)) * 31) + e.a(this.hasCheckIn)) * 31) + this.rewardType) * 31) + this.rewardAmount;
    }

    public final boolean isToday() {
        return this.isToday;
    }

    public final void setHasCheckIn(boolean z10) {
        this.hasCheckIn = z10;
    }

    public String toString() {
        String str = this.date;
        boolean z10 = this.isToday;
        boolean z11 = this.hasCheckIn;
        int i11 = this.rewardType;
        int i12 = this.rewardAmount;
        return "MemberTaskItemCheckInInfo(date=" + str + ", isToday=" + z10 + ", hasCheckIn=" + z11 + ", rewardType=" + i11 + ", rewardAmount=" + i12 + ")";
    }
}
