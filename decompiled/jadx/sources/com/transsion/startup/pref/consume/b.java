package com.transsion.startup.pref.consume;

import androidx.collection.s;
import androidx.compose.foundation.e;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final long f66717a;

    /* renamed from: b  reason: collision with root package name */
    private final long f66718b;

    /* renamed from: c  reason: collision with root package name */
    private final long f66719c;

    /* renamed from: d  reason: collision with root package name */
    private final long f66720d;

    /* renamed from: e  reason: collision with root package name */
    private final long f66721e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f66722f;

    public b(long j11, long j12, long j13, long j14, long j15, boolean z10) {
        this.f66717a = j11;
        this.f66718b = j12;
        this.f66719c = j13;
        this.f66720d = j14;
        this.f66721e = j15;
        this.f66722f = z10;
    }

    public final long a() {
        return this.f66718b;
    }

    public final boolean b() {
        return this.f66722f;
    }

    public final long c() {
        return this.f66719c;
    }

    public final long d() {
        return this.f66721e;
    }

    public final long e() {
        return this.f66717a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f66717a == bVar.f66717a && this.f66718b == bVar.f66718b && this.f66719c == bVar.f66719c && this.f66720d == bVar.f66720d && this.f66721e == bVar.f66721e && this.f66722f == bVar.f66722f) {
            return true;
        }
        return false;
    }

    public final long f() {
        return this.f66720d;
    }

    public int hashCode() {
        return (((((((((s.a(this.f66717a) * 31) + s.a(this.f66718b)) * 31) + s.a(this.f66719c)) * 31) + s.a(this.f66720d)) * 31) + s.a(this.f66721e)) * 31) + e.a(this.f66722f);
    }

    public String toString() {
        long j11 = this.f66717a;
        long j12 = this.f66718b;
        long j13 = this.f66719c;
        long j14 = this.f66720d;
        long j15 = this.f66721e;
        boolean z10 = this.f66722f;
        return "StartupMetrics(splashTTID=" + j11 + ", adWaitDuration=" + j12 + ", mainActivityTTID=" + j13 + ", totalTTFD=" + j14 + ", realTTFD=" + j15 + ", hasAd=" + z10 + ")";
    }
}
