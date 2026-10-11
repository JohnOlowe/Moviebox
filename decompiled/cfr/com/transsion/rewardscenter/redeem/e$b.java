/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenterapi.SkuPoint;
import kotlin.jvm.internal.Intrinsics;

public final class e$b
extends e {
    private final SkuPoint a;
    private final boolean b;

    public e$b(SkuPoint skuPoint, boolean bl) {
        Intrinsics.h(skuPoint, "skuPoint");
        super(null);
        this.a = skuPoint;
        this.b = bl;
    }

    public final boolean a() {
        return this.b;
    }

    public final SkuPoint b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof e$b;
        if (!bl2) {
            return false;
        }
        object = (e$b)object;
        SkuPoint skuPoint = this.a;
        SkuPoint skuPoint2 = ((e$b)object).a;
        bl2 = Intrinsics.c(skuPoint, skuPoint2);
        if (!bl2) {
            return false;
        }
        bl2 = this.b;
        boolean bl3 = ((e$b)object).b;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = androidx.compose.foundation.e.a(this.b);
        return n8 + n9;
    }

    public String toString() {
        SkuPoint skuPoint = this.a;
        boolean bl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuItem(skuPoint=");
        stringBuilder.append(skuPoint);
        stringBuilder.append(", hasPaid=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

