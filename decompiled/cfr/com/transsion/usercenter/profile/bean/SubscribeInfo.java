/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubscribeInfo
implements Serializable {
    private Integer followerCount;
    private Integer subscribeCount;

    public SubscribeInfo() {
        this(null, null, 3, null);
    }

    public SubscribeInfo(Integer n8, Integer n9) {
        this.subscribeCount = n8;
        this.followerCount = n9;
    }

    public /* synthetic */ SubscribeInfo(Integer n8, Integer n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        Integer n12 = 0;
        if (n11 != 0) {
            n8 = n12;
        }
        if ((n10 &= 2) != 0) {
            n9 = n12;
        }
        this(n8, n9);
    }

    public static /* synthetic */ SubscribeInfo copy$default(SubscribeInfo subscribeInfo, Integer n8, Integer n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = subscribeInfo.subscribeCount;
        }
        if ((n10 &= 2) != 0) {
            n9 = subscribeInfo.followerCount;
        }
        return subscribeInfo.copy(n8, n9);
    }

    public final Integer component1() {
        return this.subscribeCount;
    }

    public final Integer component2() {
        return this.followerCount;
    }

    public final SubscribeInfo copy(Integer n8, Integer n9) {
        SubscribeInfo subscribeInfo = new SubscribeInfo(n8, n9);
        return subscribeInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubscribeInfo;
        if (!bl2) {
            return false;
        }
        object = (SubscribeInfo)object;
        Integer n8 = this.subscribeCount;
        Integer n9 = ((SubscribeInfo)object).subscribeCount;
        bl2 = Intrinsics.c(n8, n9);
        if (!bl2) {
            return false;
        }
        n8 = this.followerCount;
        object = ((SubscribeInfo)object).followerCount;
        boolean bl3 = Intrinsics.c(n8, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getFollowerCount() {
        return this.followerCount;
    }

    public final Integer getSubscribeCount() {
        return this.subscribeCount;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.subscribeCount;
        int n10 = 0;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        n8 *= 31;
        Integer n11 = this.followerCount;
        if (n11 != null) {
            n10 = ((Object)n11).hashCode();
        }
        return n8 + n10;
    }

    public final void setFollowerCount(Integer n8) {
        this.followerCount = n8;
    }

    public final void setSubscribeCount(Integer n8) {
        this.subscribeCount = n8;
    }

    public String toString() {
        Integer n8 = this.subscribeCount;
        Integer n9 = this.followerCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubscribeInfo(subscribeCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", followerCount=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

