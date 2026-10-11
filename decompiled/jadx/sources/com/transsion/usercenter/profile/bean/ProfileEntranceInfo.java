package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/transsion/usercenter/profile/bean/ProfileEntranceInfo;", "Ljava/io/Serializable;", "entranceInfo", "Lcom/transsion/usercenter/profile/bean/EntranceInfo;", "<init>", "(Lcom/transsion/usercenter/profile/bean/EntranceInfo;)V", "getEntranceInfo", "()Lcom/transsion/usercenter/profile/bean/EntranceInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileEntranceInfo implements Serializable {
    private final EntranceInfo entranceInfo;

    public ProfileEntranceInfo(EntranceInfo entranceInfo2) {
        this.entranceInfo = entranceInfo2;
    }

    public static /* synthetic */ ProfileEntranceInfo copy$default(ProfileEntranceInfo profileEntranceInfo, EntranceInfo entranceInfo2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            entranceInfo2 = profileEntranceInfo.entranceInfo;
        }
        return profileEntranceInfo.copy(entranceInfo2);
    }

    public final EntranceInfo component1() {
        return this.entranceInfo;
    }

    public final ProfileEntranceInfo copy(EntranceInfo entranceInfo2) {
        return new ProfileEntranceInfo(entranceInfo2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ProfileEntranceInfo) && Intrinsics.c(this.entranceInfo, ((ProfileEntranceInfo) obj).entranceInfo)) {
            return true;
        }
        return false;
    }

    public final EntranceInfo getEntranceInfo() {
        return this.entranceInfo;
    }

    public int hashCode() {
        EntranceInfo entranceInfo2 = this.entranceInfo;
        if (entranceInfo2 == null) {
            return 0;
        }
        return entranceInfo2.hashCode();
    }

    public String toString() {
        EntranceInfo entranceInfo2 = this.entranceInfo;
        return "ProfileEntranceInfo(entranceInfo=" + entranceInfo2 + ")";
    }
}
