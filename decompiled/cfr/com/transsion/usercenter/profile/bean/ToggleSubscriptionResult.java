/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ToggleSubscriptionResult {
    private final boolean isSubscribed;

    public ToggleSubscriptionResult() {
        this(false, 1, null);
    }

    public ToggleSubscriptionResult(boolean bl) {
        this.isSubscribed = bl;
    }

    public /* synthetic */ ToggleSubscriptionResult(boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl);
    }

    public static /* synthetic */ ToggleSubscriptionResult copy$default(ToggleSubscriptionResult toggleSubscriptionResult, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = toggleSubscriptionResult.isSubscribed;
        }
        return toggleSubscriptionResult.copy(bl);
    }

    public final boolean component1() {
        return this.isSubscribed;
    }

    public final ToggleSubscriptionResult copy(boolean bl) {
        ToggleSubscriptionResult toggleSubscriptionResult = new ToggleSubscriptionResult(bl);
        return toggleSubscriptionResult;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ToggleSubscriptionResult;
        if (!bl2) {
            return false;
        }
        object = (ToggleSubscriptionResult)object;
        bl2 = this.isSubscribed;
        boolean bl3 = ((ToggleSubscriptionResult)object).isSubscribed;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return e.a(this.isSubscribed);
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public String toString() {
        boolean bl = this.isSubscribed;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ToggleSubscriptionResult(isSubscribed=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

