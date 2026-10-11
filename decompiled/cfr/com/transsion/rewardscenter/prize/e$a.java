/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import com.transsion.rewardscenter.prize.e;
import com.transsion.rewardscenterapi.DrawChance;
import kotlin.jvm.internal.Intrinsics;

public final class e$a
extends e {
    private final DrawChance a;

    public e$a(DrawChance drawChance) {
        Intrinsics.h(drawChance, "data");
        super(null);
        this.a = drawChance;
    }

    public final DrawChance a() {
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
        DrawChance drawChance = this.a;
        object = ((e$a)object).a;
        boolean bl3 = Intrinsics.c(drawChance, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        DrawChance drawChance = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DrawChanceItem(data=");
        stringBuilder.append(drawChance);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

