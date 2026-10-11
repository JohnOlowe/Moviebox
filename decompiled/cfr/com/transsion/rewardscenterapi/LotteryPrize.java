/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryPrize
implements Serializable {
    private final String activityId;
    private final int pointCost;
    private final String prizeId;
    private final String prizeName;
    private final String prizeUrl;

    public LotteryPrize() {
        this(null, null, null, null, 0, 31, null);
    }

    public LotteryPrize(String string2, String string3, String string4, String string5, int n8) {
        this.activityId = string2;
        this.prizeId = string3;
        this.prizeName = string4;
        this.prizeUrl = string5;
        this.pointCost = n8;
    }

    public /* synthetic */ LotteryPrize(String object, String object2, String string2, String string3, int n8, int n9, DefaultConstructorMarker object3) {
        int n10 = n9 & 1;
        String string4 = null;
        if (n10 != 0) {
            n10 = 0;
            object3 = null;
        } else {
            object3 = object;
        }
        int n11 = n9 & 2;
        Object object4 = n11 != 0 ? null : object2;
        n11 = n9 & 4;
        String string5 = n11 != 0 ? null : string2;
        n11 = n9 & 8;
        if (n11 == 0) {
            string4 = string3;
        }
        n11 = n9 & 0x10;
        if (n11 != 0) {
            n8 = 0;
        }
        n9 = n8;
        object = this;
        object2 = object3;
        string2 = object4;
        string3 = string5;
        this((String)object3, (String)object4, string5, string4, n8);
    }

    public static /* synthetic */ LotteryPrize copy$default(LotteryPrize lotteryPrize, String string2, String object, String string3, String object2, int n8, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = lotteryPrize.activityId;
        }
        if ((n10 = n9 & 2) != 0) {
            object = lotteryPrize.prizeId;
        }
        object3 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            string3 = lotteryPrize.prizeName;
        }
        String string4 = string3;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = lotteryPrize.prizeUrl;
        }
        String string5 = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            n8 = lotteryPrize.pointCost;
        }
        object = lotteryPrize;
        string3 = string2;
        object2 = object3;
        n10 = n8;
        return lotteryPrize.copy(string2, (String)object3, string4, string5, n8);
    }

    public final String component1() {
        return this.activityId;
    }

    public final String component2() {
        return this.prizeId;
    }

    public final String component3() {
        return this.prizeName;
    }

    public final String component4() {
        return this.prizeUrl;
    }

    public final int component5() {
        return this.pointCost;
    }

    public final LotteryPrize copy(String string2, String string3, String string4, String string5, int n8) {
        LotteryPrize lotteryPrize = new LotteryPrize(string2, string3, string4, string5, n8);
        return lotteryPrize;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof LotteryPrize;
        if (n8 == 0) {
            return false;
        }
        object = (LotteryPrize)object;
        String string2 = this.activityId;
        String string3 = ((LotteryPrize)object).activityId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.prizeId;
        string3 = ((LotteryPrize)object).prizeId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.prizeName;
        string3 = ((LotteryPrize)object).prizeName;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.prizeUrl;
        string3 = ((LotteryPrize)object).prizeUrl;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.pointCost;
        int n9 = ((LotteryPrize)object).pointCost;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final int getPointCost() {
        return this.pointCost;
    }

    public final String getPrizeId() {
        return this.prizeId;
    }

    public final String getPrizeName() {
        return this.prizeName;
    }

    public final String getPrizeUrl() {
        return this.prizeUrl;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.activityId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.prizeId;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.prizeName;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.prizeUrl;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = this.pointCost;
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.activityId;
        String string3 = this.prizeId;
        String string4 = this.prizeName;
        String string5 = this.prizeUrl;
        int n8 = this.pointCost;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryPrize(activityId=");
        stringBuilder.append(string2);
        stringBuilder.append(", prizeId=");
        stringBuilder.append(string3);
        stringBuilder.append(", prizeName=");
        stringBuilder.append(string4);
        stringBuilder.append(", prizeUrl=");
        stringBuilder.append(string5);
        stringBuilder.append(", pointCost=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

