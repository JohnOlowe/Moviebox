package com.transsion.search.fragment.hot.adapter;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final int f60875a;

    /* renamed from: b  reason: collision with root package name */
    private final String f60876b;

    public a(int i11, String str) {
        Intrinsics.h(str, "strVal");
        this.f60875a = i11;
        this.f60876b = str;
    }

    public final String a() {
        return this.f60876b;
    }

    public final int b() {
        return this.f60875a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f60875a == aVar.f60875a && Intrinsics.c(this.f60876b, aVar.f60876b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f60875a * 31) + this.f60876b.hashCode();
    }

    public String toString() {
        int i11 = this.f60875a;
        String str = this.f60876b;
        return "HistoryVal(type=" + i11 + ", strVal=" + str + ")";
    }
}
