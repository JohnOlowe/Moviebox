/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FissionState
implements Serializable {
    private String boundInviteCode;
    private boolean isNew;

    public FissionState(boolean bl, String string2) {
        this.isNew = bl;
        this.boundInviteCode = string2;
    }

    public /* synthetic */ FissionState(boolean bl, String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl, string2);
    }

    public static /* synthetic */ FissionState copy$default(FissionState fissionState, boolean bl, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = fissionState.isNew;
        }
        if ((n8 &= 2) != 0) {
            string2 = fissionState.boundInviteCode;
        }
        return fissionState.copy(bl, string2);
    }

    public final boolean component1() {
        return this.isNew;
    }

    public final String component2() {
        return this.boundInviteCode;
    }

    public final FissionState copy(boolean bl, String string2) {
        FissionState fissionState = new FissionState(bl, string2);
        return fissionState;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof FissionState;
        if (!bl2) {
            return false;
        }
        object = (FissionState)object;
        bl2 = this.isNew;
        boolean bl3 = ((FissionState)object).isNew;
        if (bl2 != bl3) {
            return false;
        }
        String string2 = this.boundInviteCode;
        object = ((FissionState)object).boundInviteCode;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getBoundInviteCode() {
        return this.boundInviteCode;
    }

    public int hashCode() {
        int n8;
        int n9 = e.a(this.isNew) * 31;
        String string2 = this.boundInviteCode;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n9 + n8;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final void setBoundInviteCode(String string2) {
        this.boundInviteCode = string2;
    }

    public final void setNew(boolean bl) {
        this.isNew = bl;
    }

    public String toString() {
        boolean bl = this.isNew;
        String string2 = this.boundInviteCode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FissionState(isNew=");
        stringBuilder.append(bl);
        stringBuilder.append(", boundInviteCode=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

