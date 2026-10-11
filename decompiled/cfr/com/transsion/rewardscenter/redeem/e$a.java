/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenterapi.LotteryPrize;
import com.transsion.rewardscenterapi.SkuPoint;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class e$a
extends e {
    private final LotteryPrize a;
    private final boolean b;
    private final SkuPoint c;

    public e$a(LotteryPrize lotteryPrize, boolean bl, SkuPoint skuPoint) {
        Intrinsics.h(lotteryPrize, "lotteryPrize");
        super(null);
        this.a = lotteryPrize;
        this.b = bl;
        this.c = skuPoint;
    }

    public final boolean a() {
        return this.b;
    }

    public final LotteryPrize b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof e$a;
        if (!bl2) {
            return false;
        }
        object = (e$a)object;
        Serializable serializable = this.a;
        LotteryPrize lotteryPrize = ((e$a)object).a;
        bl2 = Intrinsics.c(serializable, lotteryPrize);
        if (!bl2) {
            return false;
        }
        bl2 = this.b;
        boolean bl3 = ((e$a)object).b;
        if (bl2 != bl3) {
            return false;
        }
        serializable = this.c;
        object = ((e$a)object).c;
        boolean bl4 = Intrinsics.c(serializable, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        LotteryPrize lotteryPrize = this.a;
        int n8 = lotteryPrize.hashCode() * 31;
        int n9 = androidx.compose.foundation.e.a(this.b);
        n8 = (n8 + n9) * 31;
        SkuPoint skuPoint = this.c;
        if (skuPoint == null) {
            n9 = 0;
            skuPoint = null;
        } else {
            n9 = skuPoint.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        LotteryPrize lotteryPrize = this.a;
        boolean bl = this.b;
        SkuPoint skuPoint = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryItem(lotteryPrize=");
        stringBuilder.append(lotteryPrize);
        stringBuilder.append(", hasPaid=");
        stringBuilder.append(bl);
        stringBuilder.append(", skuPoint=");
        stringBuilder.append(skuPoint);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

