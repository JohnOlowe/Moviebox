/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import androidx.collection.s;
import androidx.compose.foundation.e;

final class ShowOnNetworkStateHandler$a$a {
    private final boolean a;
    private final long b;

    public ShowOnNetworkStateHandler$a$a(boolean bl, long l8) {
        this.a = bl;
        this.b = l8;
    }

    public final boolean a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShowOnNetworkStateHandler$a$a;
        if (!bl2) {
            return false;
        }
        object = (ShowOnNetworkStateHandler$a$a)object;
        bl2 = this.a;
        boolean bl3 = ((ShowOnNetworkStateHandler$a$a)object).a;
        if (bl2 != bl3) {
            return false;
        }
        long l8 = this.b;
        long l9 = ((ShowOnNetworkStateHandler$a$a)object).b;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = e.a(this.a) * 31;
        int n9 = s.a(this.b);
        return n8 + n9;
    }

    public String toString() {
        boolean bl = this.a;
        long l8 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NetworkCache(status=");
        stringBuilder.append(bl);
        stringBuilder.append(", timestamp=");
        stringBuilder.append(l8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

