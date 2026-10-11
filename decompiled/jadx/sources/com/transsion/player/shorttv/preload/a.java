package com.transsion.player.shorttv.preload;

import androidx.collection.s;
import androidx.compose.foundation.e;
import androidx.media3.exoplayer.offline.DownloadRequest;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f57398a;

    /* renamed from: b  reason: collision with root package name */
    private final String f57399b;

    /* renamed from: c  reason: collision with root package name */
    private final DownloadRequest f57400c;

    /* renamed from: d  reason: collision with root package name */
    private long f57401d;

    /* renamed from: e  reason: collision with root package name */
    private long f57402e;

    /* renamed from: f  reason: collision with root package name */
    private long f57403f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f57404g;

    public a(String str, String str2, DownloadRequest downloadRequest, long j11, long j12, long j13, boolean z10) {
        Intrinsics.h(str, "id");
        Intrinsics.h(str2, "url");
        Intrinsics.h(downloadRequest, "request");
        this.f57398a = str;
        this.f57399b = str2;
        this.f57400c = downloadRequest;
        this.f57401d = j11;
        this.f57402e = j12;
        this.f57403f = j13;
        this.f57404g = z10;
    }

    public final long a() {
        return this.f57401d;
    }

    public final long b() {
        return this.f57402e;
    }

    public final String c() {
        return this.f57398a;
    }

    public final long d() {
        return this.f57403f;
    }

    public final DownloadRequest e() {
        return this.f57400c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.c(this.f57398a, aVar.f57398a) && Intrinsics.c(this.f57399b, aVar.f57399b) && Intrinsics.c(this.f57400c, aVar.f57400c) && this.f57401d == aVar.f57401d && this.f57402e == aVar.f57402e && this.f57403f == aVar.f57403f && this.f57404g == aVar.f57404g) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.f57404g;
    }

    public final void g(long j11) {
        this.f57401d = j11;
    }

    public final void h(long j11) {
        this.f57402e = j11;
    }

    public int hashCode() {
        return (((((((((((this.f57398a.hashCode() * 31) + this.f57399b.hashCode()) * 31) + this.f57400c.hashCode()) * 31) + s.a(this.f57401d)) * 31) + s.a(this.f57402e)) * 31) + s.a(this.f57403f)) * 31) + e.a(this.f57404g);
    }

    public final void i(long j11) {
        this.f57403f = j11;
    }

    public String toString() {
        String str = this.f57398a;
        String str2 = this.f57399b;
        DownloadRequest downloadRequest = this.f57400c;
        long j11 = this.f57401d;
        long j12 = this.f57402e;
        long j13 = this.f57403f;
        boolean z10 = this.f57404g;
        return "VideoDownloadBean(id=" + str + ", url=" + str2 + ", request=" + downloadRequest + ", contentLength=" + j11 + ", downloadLength=" + j12 + ", maxLength=" + j13 + ", isAdd=" + z10 + ")";
    }
}
