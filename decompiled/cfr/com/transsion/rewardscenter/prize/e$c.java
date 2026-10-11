/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import com.transsion.rewardscenter.prize.e;
import com.transsion.rewardscenterapi.DrawResult;
import kotlin.jvm.internal.Intrinsics;

public final class e$c
extends e {
    private final DrawResult a;

    public e$c(DrawResult drawResult) {
        Intrinsics.h(drawResult, "data");
        super(null);
        this.a = drawResult;
    }

    public final DrawResult a() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof e$c;
        if (!bl2) {
            return false;
        }
        object = (e$c)object;
        DrawResult drawResult = this.a;
        object = ((e$c)object).a;
        boolean bl3 = Intrinsics.c(drawResult, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        DrawResult drawResult = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Row(data=");
        stringBuilder.append(drawResult);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

