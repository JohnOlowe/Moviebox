package com.transsion.memberapi;

import androidx.annotation.Keep;
import com.hisavana.common.tracking.TrackingKey;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/transsion/memberapi/RewardInfo;", "Ljava/io/Serializable;", "description", "", "notice", "duration", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getNotice", "setNotice", "getDuration", "()I", "setDuration", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RewardInfo implements Serializable {
    private String description;
    private int duration;
    private String notice;

    public RewardInfo(String str, String str2, int i11) {
        Intrinsics.h(str, TrackingKey.DESCRIPTION);
        Intrinsics.h(str2, "notice");
        this.description = str;
        this.notice = str2;
        this.duration = i11;
    }

    public static /* synthetic */ RewardInfo copy$default(RewardInfo rewardInfo, String str, String str2, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = rewardInfo.description;
        }
        if ((i12 & 2) != 0) {
            str2 = rewardInfo.notice;
        }
        if ((i12 & 4) != 0) {
            i11 = rewardInfo.duration;
        }
        return rewardInfo.copy(str, str2, i11);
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

    public final RewardInfo copy(String str, String str2, int i11) {
        Intrinsics.h(str, TrackingKey.DESCRIPTION);
        Intrinsics.h(str2, "notice");
        return new RewardInfo(str, str2, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RewardInfo)) {
            return false;
        }
        RewardInfo rewardInfo = (RewardInfo) obj;
        if (Intrinsics.c(this.description, rewardInfo.description) && Intrinsics.c(this.notice, rewardInfo.notice) && this.duration == rewardInfo.duration) {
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

    public final String getNotice() {
        return this.notice;
    }

    public int hashCode() {
        return (((this.description.hashCode() * 31) + this.notice.hashCode()) * 31) + this.duration;
    }

    public final void setDescription(String str) {
        Intrinsics.h(str, "<set-?>");
        this.description = str;
    }

    public final void setDuration(int i11) {
        this.duration = i11;
    }

    public final void setNotice(String str) {
        Intrinsics.h(str, "<set-?>");
        this.notice = str;
    }

    public String toString() {
        String str = this.description;
        String str2 = this.notice;
        int i11 = this.duration;
        return "RewardInfo(description=" + str + ", notice=" + str2 + ", duration=" + i11 + ")";
    }
}
