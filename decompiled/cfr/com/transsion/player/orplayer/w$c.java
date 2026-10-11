/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import androidx.collection.s;

final class w$c {
    private final long a;
    private final long b;

    public w$c(long l8, long l9) {
        this.a = l8;
        this.b = l9;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof w$c;
        if (!n8) {
            return false;
        }
        object = (w$c)object;
        long l8 = this.a;
        long l9 = ((w$c)object).a;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.b;
        l9 = ((w$c)object).b;
        long l11 = l8 - l9;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 != false) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = s.a(this.a) * 31;
        int n9 = s.a(this.b);
        return n8 + n9;
    }

    public String toString() {
        long l8 = this.a;
        long l9 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WatchRange(startMs=");
        stringBuilder.append(l8);
        stringBuilder.append(", endMs=");
        stringBuilder.append(l9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

