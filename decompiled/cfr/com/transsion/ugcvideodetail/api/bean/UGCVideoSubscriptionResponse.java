/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class UGCVideoSubscriptionResponse
implements Serializable {
    private final boolean isSubscribed;

    public UGCVideoSubscriptionResponse(boolean bl) {
        this.isSubscribed = bl;
    }

    public static /* synthetic */ UGCVideoSubscriptionResponse copy$default(UGCVideoSubscriptionResponse uGCVideoSubscriptionResponse, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = uGCVideoSubscriptionResponse.isSubscribed;
        }
        return uGCVideoSubscriptionResponse.copy(bl);
    }

    public final boolean component1() {
        return this.isSubscribed;
    }

    public final UGCVideoSubscriptionResponse copy(boolean bl) {
        UGCVideoSubscriptionResponse uGCVideoSubscriptionResponse = new UGCVideoSubscriptionResponse(bl);
        return uGCVideoSubscriptionResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoSubscriptionResponse;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoSubscriptionResponse)object;
        bl2 = this.isSubscribed;
        boolean bl3 = ((UGCVideoSubscriptionResponse)object).isSubscribed;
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
        stringBuilder.append("UGCVideoSubscriptionResponse(isSubscribed=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

