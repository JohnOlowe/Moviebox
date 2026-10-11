/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import com.transsion.usercenter.profile.bean.EntranceInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileEntranceInfo
implements Serializable {
    private final EntranceInfo entranceInfo;

    public ProfileEntranceInfo(EntranceInfo entranceInfo) {
        this.entranceInfo = entranceInfo;
    }

    public static /* synthetic */ ProfileEntranceInfo copy$default(ProfileEntranceInfo profileEntranceInfo, EntranceInfo entranceInfo, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            entranceInfo = profileEntranceInfo.entranceInfo;
        }
        return profileEntranceInfo.copy(entranceInfo);
    }

    public final EntranceInfo component1() {
        return this.entranceInfo;
    }

    public final ProfileEntranceInfo copy(EntranceInfo entranceInfo) {
        ProfileEntranceInfo profileEntranceInfo = new ProfileEntranceInfo(entranceInfo);
        return profileEntranceInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ProfileEntranceInfo;
        if (!bl2) {
            return false;
        }
        object = (ProfileEntranceInfo)object;
        EntranceInfo entranceInfo = this.entranceInfo;
        object = ((ProfileEntranceInfo)object).entranceInfo;
        boolean bl3 = Intrinsics.c(entranceInfo, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final EntranceInfo getEntranceInfo() {
        return this.entranceInfo;
    }

    public int hashCode() {
        int n8;
        EntranceInfo entranceInfo = this.entranceInfo;
        if (entranceInfo == null) {
            n8 = 0;
            entranceInfo = null;
        } else {
            n8 = entranceInfo.hashCode();
        }
        return n8;
    }

    public String toString() {
        EntranceInfo entranceInfo = this.entranceInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProfileEntranceInfo(entranceInfo=");
        stringBuilder.append(entranceInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

