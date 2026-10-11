/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.shorttv.preload;

import androidx.collection.s;
import androidx.compose.foundation.e;
import androidx.media3.exoplayer.offline.DownloadRequest;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    private final String a;
    private final String b;
    private final DownloadRequest c;
    private long d;
    private long e;
    private long f;
    private final boolean g;

    public a(String string2, String string3, DownloadRequest downloadRequest, long l8, long l9, long l10, boolean bl) {
        Intrinsics.h(string2, "id");
        Intrinsics.h(string3, "url");
        Intrinsics.h(downloadRequest, "request");
        this.a = string2;
        this.b = string3;
        this.c = downloadRequest;
        this.d = l8;
        this.e = l9;
        this.f = l10;
        this.g = bl;
    }

    public final long a() {
        return this.d;
    }

    public final long b() {
        return this.e;
    }

    public final String c() {
        return this.a;
    }

    public final long d() {
        return this.f;
    }

    public final DownloadRequest e() {
        return this.c;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof a;
        if (!n8) {
            return false;
        }
        object = (a)object;
        Object object2 = this.a;
        Object object3 = ((a)object).a;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.b;
        object3 = ((a)object).b;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.c;
        object3 = ((a)object).c;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        long l8 = this.d;
        long l9 = ((a)object).d;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.e;
        l9 = ((a)object).e;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.f;
        l9 = ((a)object).f;
        long l12 = l8 - l9;
        n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        n8 = this.g;
        int n9 = ((a)object).g;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final boolean f() {
        return this.g;
    }

    public final void g(long l8) {
        this.d = l8;
    }

    public final void h(long l8) {
        this.e = l8;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = this.b.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.c.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.d);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.e);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.f);
        n8 = (n8 + n9) * 31;
        n9 = androidx.compose.foundation.e.a(this.g);
        return n8 + n9;
    }

    public final void i(long l8) {
        this.f = l8;
    }

    public String toString() {
        String string2 = this.a;
        String string3 = this.b;
        DownloadRequest downloadRequest = this.c;
        long l8 = this.d;
        long l9 = this.e;
        long l10 = this.f;
        boolean bl = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VideoDownloadBean(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", url=");
        stringBuilder.append(string3);
        stringBuilder.append(", request=");
        stringBuilder.append(downloadRequest);
        stringBuilder.append(", contentLength=");
        stringBuilder.append(l8);
        stringBuilder.append(", downloadLength=");
        stringBuilder.append(l9);
        stringBuilder.append(", maxLength=");
        stringBuilder.append(l10);
        stringBuilder.append(", isAdd=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

