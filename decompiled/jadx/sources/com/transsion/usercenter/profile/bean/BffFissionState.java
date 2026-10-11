package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0002\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/transsion/usercenter/profile/bean/BffFissionState;", "", "isNew", "", "boundInviteCode", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBoundInviteCode", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;)Lcom/transsion/usercenter/profile/bean/BffFissionState;", "equals", "other", "hashCode", "", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BffFissionState {
    @SerializedName("boundInviteCode")
    private final String boundInviteCode;
    @SerializedName("isNew")
    private final Boolean isNew;

    public BffFissionState(Boolean bool, String str) {
        this.isNew = bool;
        this.boundInviteCode = str;
    }

    public static /* synthetic */ BffFissionState copy$default(BffFissionState bffFissionState, Boolean bool, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = bffFissionState.isNew;
        }
        if ((i11 & 2) != 0) {
            str = bffFissionState.boundInviteCode;
        }
        return bffFissionState.copy(bool, str);
    }

    public final Boolean component1() {
        return this.isNew;
    }

    public final String component2() {
        return this.boundInviteCode;
    }

    public final BffFissionState copy(Boolean bool, String str) {
        return new BffFissionState(bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BffFissionState)) {
            return false;
        }
        BffFissionState bffFissionState = (BffFissionState) obj;
        if (Intrinsics.c(this.isNew, bffFissionState.isNew) && Intrinsics.c(this.boundInviteCode, bffFissionState.boundInviteCode)) {
            return true;
        }
        return false;
    }

    public final String getBoundInviteCode() {
        return this.boundInviteCode;
    }

    public int hashCode() {
        int i11;
        Boolean bool = this.isNew;
        int i12 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i13 = i11 * 31;
        String str = this.boundInviteCode;
        if (str != null) {
            i12 = str.hashCode();
        }
        return i13 + i12;
    }

    public final Boolean isNew() {
        return this.isNew;
    }

    public String toString() {
        Boolean bool = this.isNew;
        String str = this.boundInviteCode;
        return "BffFissionState(isNew=" + bool + ", boundInviteCode=" + str + ")";
    }
}
