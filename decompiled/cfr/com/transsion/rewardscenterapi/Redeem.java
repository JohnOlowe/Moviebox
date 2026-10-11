/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import androidx.compose.foundation.e;
import com.transsion.rewardscenterapi.LotteryPrize;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Redeem
implements Serializable {
    private final boolean hasPaid;
    private final LotteryPrize lotteryPrize;
    private final List skuPointList;

    public Redeem() {
        this(null, null, false, 7, null);
    }

    public Redeem(List list2, LotteryPrize lotteryPrize, boolean bl) {
        this.skuPointList = list2;
        this.lotteryPrize = lotteryPrize;
        this.hasPaid = bl;
    }

    public /* synthetic */ Redeem(List list2, LotteryPrize lotteryPrize, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            lotteryPrize = null;
        }
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        this(list2, lotteryPrize, bl);
    }

    public static /* synthetic */ Redeem copy$default(Redeem redeem2, List list2, LotteryPrize lotteryPrize, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = redeem2.skuPointList;
        }
        if ((n9 = n8 & 2) != 0) {
            lotteryPrize = redeem2.lotteryPrize;
        }
        if ((n8 &= 4) != 0) {
            bl = redeem2.hasPaid;
        }
        return redeem2.copy(list2, lotteryPrize, bl);
    }

    public final List component1() {
        return this.skuPointList;
    }

    public final LotteryPrize component2() {
        return this.lotteryPrize;
    }

    public final boolean component3() {
        return this.hasPaid;
    }

    public final Redeem copy(List list2, LotteryPrize lotteryPrize, boolean bl) {
        Redeem redeem2 = new Redeem(list2, lotteryPrize, bl);
        return redeem2;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Redeem;
        if (!bl2) {
            return false;
        }
        object = (Redeem)object;
        Object object2 = this.skuPointList;
        Object object3 = ((Redeem)object).skuPointList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lotteryPrize;
        object3 = ((Redeem)object).lotteryPrize;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.hasPaid;
        boolean bl3 = ((Redeem)object).hasPaid;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final boolean getHasPaid() {
        return this.hasPaid;
    }

    public final LotteryPrize getLotteryPrize() {
        return this.lotteryPrize;
    }

    public final List getSkuPointList() {
        return this.skuPointList;
    }

    public int hashCode() {
        int n8;
        List list2 = this.skuPointList;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        LotteryPrize lotteryPrize = this.lotteryPrize;
        if (lotteryPrize != null) {
            n9 = lotteryPrize.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.hasPaid);
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.skuPointList;
        LotteryPrize lotteryPrize = this.lotteryPrize;
        boolean bl = this.hasPaid;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Redeem(skuPointList=");
        stringBuilder.append(list2);
        stringBuilder.append(", lotteryPrize=");
        stringBuilder.append(lotteryPrize);
        stringBuilder.append(", hasPaid=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

