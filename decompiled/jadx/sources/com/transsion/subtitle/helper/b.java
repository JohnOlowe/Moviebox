package com.transsion.subtitle.helper;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f67035a;

    /* renamed from: b  reason: collision with root package name */
    private final String f67036b;

    /* renamed from: c  reason: collision with root package name */
    private final String f67037c;

    public b(String str, String str2, String str3) {
        Intrinsics.h(str, "hostApi");
        Intrinsics.h(str2, "apiKey");
        Intrinsics.h(str3, "ua");
        this.f67035a = str;
        this.f67036b = str2;
        this.f67037c = str3;
    }

    public final String a() {
        return this.f67036b;
    }

    public final String b() {
        return this.f67035a;
    }

    public final String c() {
        return this.f67037c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.c(this.f67035a, bVar.f67035a) && Intrinsics.c(this.f67036b, bVar.f67036b) && Intrinsics.c(this.f67037c, bVar.f67037c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.f67035a.hashCode() * 31) + this.f67036b.hashCode()) * 31) + this.f67037c.hashCode();
    }

    public String toString() {
        String str = this.f67035a;
        String str2 = this.f67036b;
        String str3 = this.f67037c;
        return "OpenSubtitleRequestConfig(hostApi=" + str + ", apiKey=" + str2 + ", ua=" + str3 + ")";
    }
}
