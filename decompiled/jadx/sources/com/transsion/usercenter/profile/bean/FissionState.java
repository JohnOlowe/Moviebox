package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/transsion/usercenter/profile/bean/FissionState;", "Ljava/io/Serializable;", "isNew", "", "boundInviteCode", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "setNew", "(Z)V", "getBoundInviteCode", "()Ljava/lang/String;", "setBoundInviteCode", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class FissionState implements Serializable {
    private String boundInviteCode;
    private boolean isNew;

    public FissionState(boolean z10, String str) {
        this.isNew = z10;
        this.boundInviteCode = str;
    }

    public static /* synthetic */ FissionState copy$default(FissionState fissionState, boolean z10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = fissionState.isNew;
        }
        if ((i11 & 2) != 0) {
            str = fissionState.boundInviteCode;
        }
        return fissionState.copy(z10, str);
    }

    public final boolean component1() {
        return this.isNew;
    }

    public final String component2() {
        return this.boundInviteCode;
    }

    public final FissionState copy(boolean z10, String str) {
        return new FissionState(z10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FissionState)) {
            return false;
        }
        FissionState fissionState = (FissionState) obj;
        if (this.isNew == fissionState.isNew && Intrinsics.c(this.boundInviteCode, fissionState.boundInviteCode)) {
            return true;
        }
        return false;
    }

    public final String getBoundInviteCode() {
        return this.boundInviteCode;
    }

    public int hashCode() {
        int i11;
        int a11 = e.a(this.isNew) * 31;
        String str = this.boundInviteCode;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return a11 + i11;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final void setBoundInviteCode(String str) {
        this.boundInviteCode = str;
    }

    public final void setNew(boolean z10) {
        this.isNew = z10;
    }

    public String toString() {
        boolean z10 = this.isNew;
        String str = this.boundInviteCode;
        return "FissionState(isNew=" + z10 + ", boundInviteCode=" + str + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FissionState(boolean z10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, str);
    }
}
