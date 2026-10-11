/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import com.transsion.rewardscenter.redeem.e;
import kotlin.jvm.internal.Intrinsics;

public final class e$c
extends e {
    private final String a;

    public e$c(String string2) {
        Intrinsics.h(string2, "title");
        super(null);
        this.a = string2;
    }

    public final String a() {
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
        String string2 = this.a;
        object = ((e$c)object).a;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        String string2 = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TitleItem(title=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

