/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import androidx.collection.s;
import kotlin.jvm.internal.Intrinsics;

public final class w$a {
    private final long a;
    private final long b;
    private final Double c;

    public w$a(long l8, long l9, Double d9) {
        this.a = l8;
        this.b = l9;
        this.c = d9;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final Double c() {
        return this.c;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof w$a;
        if (!n8) {
            return false;
        }
        object = (w$a)object;
        long l8 = this.a;
        long l9 = ((w$a)object).a;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.b;
        l9 = ((w$a)object).b;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        Double d9 = this.c;
        object = ((w$a)object).c;
        boolean bl2 = Intrinsics.c(d9, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        long l8 = this.a;
        int n8 = s.a(l8) * 31;
        long l9 = this.b;
        int n9 = s.a(l9);
        n8 = (n8 + n9) * 31;
        Double d9 = this.c;
        if (d9 == null) {
            n9 = 0;
            d9 = null;
        } else {
            n9 = ((Object)d9).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        long l8 = this.a;
        long l9 = this.b;
        Double d9 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BandwidthStats(downloadBytes=");
        stringBuilder.append(l8);
        stringBuilder.append(", consumedBytesEstimated=");
        stringBuilder.append(l9);
        stringBuilder.append(", redundancyRate=");
        stringBuilder.append(d9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

