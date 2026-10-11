package com.transsnet.downloader.viewmodel;

import androidx.compose.foundation.e;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f72045a;

    /* renamed from: b  reason: collision with root package name */
    private final String f72046b;

    /* renamed from: c  reason: collision with root package name */
    private final DownloadBean f72047c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f72048d;

    public b(int i11, String str, DownloadBean downloadBean, boolean z10) {
        Intrinsics.h(str, "formatSize");
        Intrinsics.h(downloadBean, "downloadBean");
        this.f72045a = i11;
        this.f72046b = str;
        this.f72047c = downloadBean;
        this.f72048d = z10;
    }

    public final int a() {
        return this.f72045a;
    }

    public final DownloadBean b() {
        return this.f72047c;
    }

    public final String c() {
        return this.f72046b;
    }

    public final boolean d() {
        return this.f72048d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f72045a == bVar.f72045a && Intrinsics.c(this.f72046b, bVar.f72046b) && Intrinsics.c(this.f72047c, bVar.f72047c) && this.f72048d == bVar.f72048d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f72045a * 31) + this.f72046b.hashCode()) * 31) + this.f72047c.hashCode()) * 31) + e.a(this.f72048d);
    }

    public String toString() {
        int i11 = this.f72045a;
        String str = this.f72046b;
        DownloadBean downloadBean = this.f72047c;
        boolean z10 = this.f72048d;
        return "Download2ResultContent(count=" + i11 + ", formatSize=" + str + ", downloadBean=" + downloadBean + ", isCancel=" + z10 + ")";
    }
}
