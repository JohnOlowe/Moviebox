package com.transsnet.downloader.widget;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f72145a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f72146b;

    public e(String str, boolean z10) {
        Intrinsics.h(str, "name");
        this.f72145a = str;
        this.f72146b = z10;
    }

    public final String a() {
        return this.f72145a;
    }

    public final boolean b() {
        return this.f72146b;
    }

    public final void c(boolean z10) {
        this.f72146b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.c(this.f72145a, eVar.f72145a) && this.f72146b == eVar.f72146b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f72145a.hashCode() * 31) + androidx.compose.foundation.e.a(this.f72146b);
    }

    public String toString() {
        String str = this.f72145a;
        boolean z10 = this.f72146b;
        return "DownloadGridTabBean(name=" + str + ", isSelected=" + z10 + ")";
    }
}
