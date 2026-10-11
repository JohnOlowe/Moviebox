/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class BffSubscribeInfo {
    private final Integer followerCount;
    private final List followerItems;
    private final Boolean isSubscribed;
    private final Integer publishCount;
    private final Integer subscribeCount;
    private final List subscribeItems;

    public BffSubscribeInfo(Integer n8, Integer n9, List list2, List list3, Boolean bl, Integer n10) {
        this.subscribeCount = n8;
        this.followerCount = n9;
        this.subscribeItems = list2;
        this.followerItems = list3;
        this.isSubscribed = bl;
        this.publishCount = n10;
    }

    public static /* synthetic */ BffSubscribeInfo copy$default(BffSubscribeInfo bffSubscribeInfo, Integer n8, Integer object, List object2, List object3, Boolean object4, Integer object5, int n9, Object object6) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = bffSubscribeInfo.subscribeCount;
        }
        if ((n10 = n9 & 2) != 0) {
            object = bffSubscribeInfo.followerCount;
        }
        object6 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            object2 = bffSubscribeInfo.subscribeItems;
        }
        List list2 = object2;
        n11 = n9 & 8;
        if (n11 != 0) {
            object3 = bffSubscribeInfo.followerItems;
        }
        List list3 = object3;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            object4 = bffSubscribeInfo.isSubscribed;
        }
        Boolean bl = object4;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            object5 = bffSubscribeInfo.publishCount;
        }
        Integer n12 = object5;
        object = bffSubscribeInfo;
        object2 = n8;
        object3 = object6;
        object4 = list2;
        object5 = list3;
        object6 = n12;
        return bffSubscribeInfo.copy(n8, (Integer)object3, list2, list3, bl, n12);
    }

    public final Integer component1() {
        return this.subscribeCount;
    }

    public final Integer component2() {
        return this.followerCount;
    }

    public final List component3() {
        return this.subscribeItems;
    }

    public final List component4() {
        return this.followerItems;
    }

    public final Boolean component5() {
        return this.isSubscribed;
    }

    public final Integer component6() {
        return this.publishCount;
    }

    public final BffSubscribeInfo copy(Integer n8, Integer n9, List list2, List list3, Boolean bl, Integer n10) {
        BffSubscribeInfo bffSubscribeInfo = new BffSubscribeInfo(n8, n9, list2, list3, bl, n10);
        return bffSubscribeInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffSubscribeInfo;
        if (!bl2) {
            return false;
        }
        object = (BffSubscribeInfo)object;
        Object object2 = this.subscribeCount;
        Object object3 = ((BffSubscribeInfo)object).subscribeCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.followerCount;
        object3 = ((BffSubscribeInfo)object).followerCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subscribeItems;
        object3 = ((BffSubscribeInfo)object).subscribeItems;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.followerItems;
        object3 = ((BffSubscribeInfo)object).followerItems;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.isSubscribed;
        object3 = ((BffSubscribeInfo)object).isSubscribed;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.publishCount;
        object = ((BffSubscribeInfo)object).publishCount;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getFollowerCount() {
        return this.followerCount;
    }

    public final List getFollowerItems() {
        return this.followerItems;
    }

    public final Integer getPublishCount() {
        return this.publishCount;
    }

    public final Integer getSubscribeCount() {
        return this.subscribeCount;
    }

    public final List getSubscribeItems() {
        return this.subscribeItems;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.subscribeCount;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.followerCount;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subscribeItems;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.followerItems;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.isSubscribed;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.publishCount;
        if (object != null) {
            n11 = object.hashCode();
        }
        return n9 + n11;
    }

    public final Boolean isSubscribed() {
        return this.isSubscribed;
    }

    public String toString() {
        Integer n8 = this.subscribeCount;
        Integer n9 = this.followerCount;
        List list2 = this.subscribeItems;
        List list3 = this.followerItems;
        Boolean bl = this.isSubscribed;
        Integer n10 = this.publishCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffSubscribeInfo(subscribeCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", followerCount=");
        stringBuilder.append(n9);
        stringBuilder.append(", subscribeItems=");
        stringBuilder.append(list2);
        stringBuilder.append(", followerItems=");
        stringBuilder.append(list3);
        stringBuilder.append(", isSubscribed=");
        stringBuilder.append(bl);
        stringBuilder.append(", publishCount=");
        stringBuilder.append(n10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

