/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.consume;

import androidx.collection.s;
import androidx.compose.foundation.e;

public final class b {
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final boolean f;

    public b(long l8, long l9, long l10, long l11, long l12, boolean bl) {
        this.a = l8;
        this.b = l9;
        this.c = l10;
        this.d = l11;
        this.e = l12;
        this.f = bl;
    }

    public final long a() {
        return this.b;
    }

    public final boolean b() {
        return this.f;
    }

    public final long c() {
        return this.c;
    }

    public final long d() {
        return this.e;
    }

    public final long e() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof b;
        if (!n8) {
            return false;
        }
        object = (b)object;
        long l8 = this.a;
        long l9 = ((b)object).a;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.b;
        l9 = ((b)object).b;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.c;
        l9 = ((b)object).c;
        long l12 = l8 - l9;
        n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.d;
        l9 = ((b)object).d;
        long l13 = l8 - l9;
        n8 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.e;
        l9 = ((b)object).e;
        long l14 = l8 - l9;
        n8 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        n8 = this.f;
        int n9 = ((b)object).f;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final long f() {
        return this.d;
    }

    public int hashCode() {
        int n8 = s.a(this.a) * 31;
        int n9 = s.a(this.b);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.c);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.d);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.e);
        n8 = (n8 + n9) * 31;
        n9 = androidx.compose.foundation.e.a(this.f);
        return n8 + n9;
    }

    public String toString() {
        long l8 = this.a;
        long l9 = this.b;
        long l10 = this.c;
        long l11 = this.d;
        long l12 = this.e;
        boolean bl = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StartupMetrics(splashTTID=");
        stringBuilder.append(l8);
        stringBuilder.append(", adWaitDuration=");
        stringBuilder.append(l9);
        stringBuilder.append(", mainActivityTTID=");
        stringBuilder.append(l10);
        stringBuilder.append(", totalTTFD=");
        stringBuilder.append(l11);
        stringBuilder.append(", realTTFD=");
        stringBuilder.append(l12);
        stringBuilder.append(", hasAd=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

