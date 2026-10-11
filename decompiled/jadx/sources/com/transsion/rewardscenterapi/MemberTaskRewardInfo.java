package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/transsion/rewardscenterapi/MemberTaskRewardInfo;", "Ljava/io/Serializable;", "duration", "", "description", "", "<init>", "(ILjava/lang/String;)V", "getDuration", "()I", "getDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberTaskRewardInfo implements Serializable {
    private final String description;
    private final int duration;

    public MemberTaskRewardInfo() {
        this(0, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MemberTaskRewardInfo copy$default(MemberTaskRewardInfo memberTaskRewardInfo, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = memberTaskRewardInfo.duration;
        }
        if ((i12 & 2) != 0) {
            str = memberTaskRewardInfo.description;
        }
        return memberTaskRewardInfo.copy(i11, str);
    }

    public final int component1() {
        return this.duration;
    }

    public final String component2() {
        return this.description;
    }

    public final MemberTaskRewardInfo copy(int i11, String str) {
        return new MemberTaskRewardInfo(i11, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberTaskRewardInfo)) {
            return false;
        }
        MemberTaskRewardInfo memberTaskRewardInfo = (MemberTaskRewardInfo) obj;
        if (this.duration == memberTaskRewardInfo.duration && Intrinsics.c(this.description, memberTaskRewardInfo.description)) {
            return true;
        }
        return false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDuration() {
        return this.duration;
    }

    public int hashCode() {
        int i11;
        int i12 = this.duration * 31;
        String str = this.description;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return i12 + i11;
    }

    public String toString() {
        int i11 = this.duration;
        String str = this.description;
        return "MemberTaskRewardInfo(duration=" + i11 + ", description=" + str + ")";
    }

    public MemberTaskRewardInfo(int i11, String str) {
        this.duration = i11;
        this.description = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MemberTaskRewardInfo(int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? null : str);
    }
}
