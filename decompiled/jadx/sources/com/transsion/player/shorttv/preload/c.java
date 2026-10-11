package com.transsion.player.shorttv.preload;

import androidx.collection.s;
import androidx.compose.foundation.e;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f57407a;

    /* renamed from: b  reason: collision with root package name */
    private final long f57408b;

    public c(boolean z10, long j11) {
        this.f57407a = z10;
        this.f57408b = j11;
    }

    public final boolean a() {
        return this.f57407a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f57407a == cVar.f57407a && this.f57408b == cVar.f57408b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (e.a(this.f57407a) * 31) + s.a(this.f57408b);
    }

    public String toString() {
        boolean z10 = this.f57407a;
        long j11 = this.f57408b;
        return "VideoPreloadConfig(enable=" + z10 + ", cacheByte=" + j11 + ")";
    }
}
