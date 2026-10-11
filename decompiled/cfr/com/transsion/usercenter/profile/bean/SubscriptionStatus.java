/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SubscriptionStatus {
    private final boolean isMutual;
    private final boolean isSubscribed;

    public SubscriptionStatus() {
        this(false, false, 3, null);
    }

    public SubscriptionStatus(boolean bl, boolean bl2) {
        this.isSubscribed = bl;
        this.isMutual = bl2;
    }

    public /* synthetic */ SubscriptionStatus(boolean bl, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = false;
        }
        if ((n8 &= 2) != 0) {
            bl2 = false;
        }
        this(bl, bl2);
    }

    public static /* synthetic */ SubscriptionStatus copy$default(SubscriptionStatus subscriptionStatus, boolean bl, boolean bl2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = subscriptionStatus.isSubscribed;
        }
        if ((n8 &= 2) != 0) {
            bl2 = subscriptionStatus.isMutual;
        }
        return subscriptionStatus.copy(bl, bl2);
    }

    public final boolean component1() {
        return this.isSubscribed;
    }

    public final boolean component2() {
        return this.isMutual;
    }

    public final SubscriptionStatus copy(boolean bl, boolean bl2) {
        SubscriptionStatus subscriptionStatus = new SubscriptionStatus(bl, bl2);
        return subscriptionStatus;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubscriptionStatus;
        if (!bl2) {
            return false;
        }
        object = (SubscriptionStatus)object;
        bl2 = this.isSubscribed;
        boolean bl3 = ((SubscriptionStatus)object).isSubscribed;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.isMutual;
        boolean bl4 = ((SubscriptionStatus)object).isMutual;
        if (bl2 != bl4) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = e.a(this.isSubscribed) * 31;
        int n9 = e.a(this.isMutual);
        return n8 + n9;
    }

    public final boolean isMutual() {
        return this.isMutual;
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public String toString() {
        boolean bl = this.isSubscribed;
        boolean bl2 = this.isMutual;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubscriptionStatus(isSubscribed=");
        stringBuilder.append(bl);
        stringBuilder.append(", isMutual=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

