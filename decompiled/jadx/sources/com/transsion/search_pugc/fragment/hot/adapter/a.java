package com.transsion.search_pugc.fragment.hot.adapter;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final int f64581a;

    /* renamed from: b  reason: collision with root package name */
    private final String f64582b;

    public a(int i11, String str) {
        Intrinsics.h(str, "strVal");
        this.f64581a = i11;
        this.f64582b = str;
    }

    public final String a() {
        return this.f64582b;
    }

    public final int b() {
        return this.f64581a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f64581a == aVar.f64581a && Intrinsics.c(this.f64582b, aVar.f64582b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f64581a * 31) + this.f64582b.hashCode();
    }

    public String toString() {
        int i11 = this.f64581a;
        String str = this.f64582b;
        return "HistoryVal(type=" + i11 + ", strVal=" + str + ")";
    }
}
