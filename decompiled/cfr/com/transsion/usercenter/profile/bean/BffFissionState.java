/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import kotlin.jvm.internal.Intrinsics;

public final class BffFissionState {
    private final String boundInviteCode;
    private final Boolean isNew;

    public BffFissionState(Boolean bl, String string2) {
        this.isNew = bl;
        this.boundInviteCode = string2;
    }

    public static /* synthetic */ BffFissionState copy$default(BffFissionState bffFissionState, Boolean bl, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = bffFissionState.isNew;
        }
        if ((n8 &= 2) != 0) {
            string2 = bffFissionState.boundInviteCode;
        }
        return bffFissionState.copy(bl, string2);
    }

    public final Boolean component1() {
        return this.isNew;
    }

    public final String component2() {
        return this.boundInviteCode;
    }

    public final BffFissionState copy(Boolean bl, String string2) {
        BffFissionState bffFissionState = new BffFissionState(bl, string2);
        return bffFissionState;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffFissionState;
        if (!bl2) {
            return false;
        }
        object = (BffFissionState)object;
        Object object2 = this.isNew;
        Boolean bl3 = ((BffFissionState)object).isNew;
        bl2 = Intrinsics.c(object2, bl3);
        if (!bl2) {
            return false;
        }
        object2 = this.boundInviteCode;
        object = ((BffFissionState)object).boundInviteCode;
        boolean bl4 = Intrinsics.c(object2, object);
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
        Boolean bl = this.isNew;
        int n9 = 0;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            n8 = ((Object)bl).hashCode();
        }
        n8 *= 31;
        String string2 = this.boundInviteCode;
        if (string2 != null) {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public final Boolean isNew() {
        return this.isNew;
    }

    public String toString() {
        Boolean bl = this.isNew;
        String string2 = this.boundInviteCode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffFissionState(isNew=");
        stringBuilder.append(bl);
        stringBuilder.append(", boundInviteCode=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

