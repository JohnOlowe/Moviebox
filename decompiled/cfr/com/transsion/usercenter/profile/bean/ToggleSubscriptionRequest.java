/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import androidx.compose.foundation.e;
import kotlin.jvm.internal.Intrinsics;

public final class ToggleSubscriptionRequest {
    private final boolean subscribe;
    private final String targetUID;

    public ToggleSubscriptionRequest(String string2, boolean bl) {
        Intrinsics.h(string2, "targetUID");
        this.targetUID = string2;
        this.subscribe = bl;
    }

    public static /* synthetic */ ToggleSubscriptionRequest copy$default(ToggleSubscriptionRequest toggleSubscriptionRequest, String string2, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = toggleSubscriptionRequest.targetUID;
        }
        if ((n8 &= 2) != 0) {
            bl = toggleSubscriptionRequest.subscribe;
        }
        return toggleSubscriptionRequest.copy(string2, bl);
    }

    public final String component1() {
        return this.targetUID;
    }

    public final boolean component2() {
        return this.subscribe;
    }

    public final ToggleSubscriptionRequest copy(String string2, boolean bl) {
        Intrinsics.h(string2, "targetUID");
        ToggleSubscriptionRequest toggleSubscriptionRequest = new ToggleSubscriptionRequest(string2, bl);
        return toggleSubscriptionRequest;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ToggleSubscriptionRequest;
        if (!bl2) {
            return false;
        }
        object = (ToggleSubscriptionRequest)object;
        String string2 = this.targetUID;
        String string3 = ((ToggleSubscriptionRequest)object).targetUID;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.subscribe;
        boolean bl3 = ((ToggleSubscriptionRequest)object).subscribe;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final boolean getSubscribe() {
        return this.subscribe;
    }

    public final String getTargetUID() {
        return this.targetUID;
    }

    public int hashCode() {
        int n8 = this.targetUID.hashCode() * 31;
        int n9 = e.a(this.subscribe);
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.targetUID;
        boolean bl = this.subscribe;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ToggleSubscriptionRequest(targetUID=");
        stringBuilder.append(string2);
        stringBuilder.append(", subscribe=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

