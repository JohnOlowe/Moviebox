package com.transsion.subtitle.fragment;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final String f67011a;

    /* renamed from: b  reason: collision with root package name */
    private final int f67012b;

    /* renamed from: c  reason: collision with root package name */
    private final int f67013c;

    public i(String str, int i11, int i12) {
        Intrinsics.h(str, "name");
        this.f67011a = str;
        this.f67012b = i11;
        this.f67013c = i12;
    }

    public final int a() {
        return this.f67013c;
    }

    public final String b() {
        return this.f67011a;
    }

    public final int c() {
        return this.f67012b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (Intrinsics.c(this.f67011a, iVar.f67011a) && this.f67012b == iVar.f67012b && this.f67013c == iVar.f67013c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.f67011a.hashCode() * 31) + this.f67012b) * 31) + this.f67013c;
    }

    public String toString() {
        String str = this.f67011a;
        int i11 = this.f67012b;
        int i12 = this.f67013c;
        return "SubtitleSearchKeyword(name=" + str + ", season=" + i11 + ", episode=" + i12 + ")";
    }
}
