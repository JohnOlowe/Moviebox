/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import com.transsion.rewardscenter.prize.e;

public final class e$b
extends e {
    private final boolean a;

    public e$b(boolean bl) {
        super(null);
        this.a = bl;
    }

    public final boolean a() {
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
        bl2 = this.a;
        boolean bl3 = ((e$b)object).a;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return androidx.compose.foundation.e.a(this.a);
    }

    public String toString() {
        boolean bl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FooterItem(isExpanded=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

