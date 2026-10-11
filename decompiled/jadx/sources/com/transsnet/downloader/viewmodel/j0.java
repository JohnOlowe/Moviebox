package com.transsnet.downloader.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    private int f72049a;

    /* renamed from: b  reason: collision with root package name */
    private String f72050b;

    /* renamed from: c  reason: collision with root package name */
    private String f72051c;

    /* renamed from: d  reason: collision with root package name */
    private String f72052d;

    /* renamed from: e  reason: collision with root package name */
    private Long f72053e;

    /* renamed from: f  reason: collision with root package name */
    private Long f72054f;

    /* renamed from: g  reason: collision with root package name */
    private Long f72055g;

    /* renamed from: h  reason: collision with root package name */
    private int f72056h;

    /* renamed from: i  reason: collision with root package name */
    private int f72057i;

    public j0(int i11, String str, String str2, String str3, Long l11, Long l12, Long l13, int i12, int i13) {
        this.f72049a = i11;
        this.f72050b = str;
        this.f72051c = str2;
        this.f72052d = str3;
        this.f72053e = l11;
        this.f72054f = l12;
        this.f72055g = l13;
        this.f72056h = i12;
        this.f72057i = i13;
    }

    public final Long a() {
        return this.f72055g;
    }

    public final int b() {
        return this.f72057i;
    }

    public final int c() {
        return this.f72049a;
    }

    public final String d() {
        return this.f72051c;
    }

    public final String e() {
        return this.f72050b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        if (this.f72049a == j0Var.f72049a && Intrinsics.c(this.f72050b, j0Var.f72050b) && Intrinsics.c(this.f72051c, j0Var.f72051c) && Intrinsics.c(this.f72052d, j0Var.f72052d) && Intrinsics.c(this.f72053e, j0Var.f72053e) && Intrinsics.c(this.f72054f, j0Var.f72054f) && Intrinsics.c(this.f72055g, j0Var.f72055g) && this.f72056h == j0Var.f72056h && this.f72057i == j0Var.f72057i) {
            return true;
        }
        return false;
    }

    public final int f() {
        return this.f72056h;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = this.f72049a * 31;
        String str = this.f72050b;
        int i17 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i18 = (i16 + i11) * 31;
        String str2 = this.f72051c;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        String str3 = this.f72052d;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        Long l11 = this.f72053e;
        if (l11 == null) {
            i14 = 0;
        } else {
            i14 = l11.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        Long l12 = this.f72054f;
        if (l12 == null) {
            i15 = 0;
        } else {
            i15 = l12.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        Long l13 = this.f72055g;
        if (l13 != null) {
            i17 = l13.hashCode();
        }
        return ((((i22 + i17) * 31) + this.f72056h) * 31) + this.f72057i;
    }

    public String toString() {
        int i11 = this.f72049a;
        String str = this.f72050b;
        String str2 = this.f72051c;
        String str3 = this.f72052d;
        Long l11 = this.f72053e;
        Long l12 = this.f72054f;
        Long l13 = this.f72055g;
        int i12 = this.f72056h;
        int i13 = this.f72057i;
        return "Video(id=" + i11 + ", path=" + str + ", name=" + str2 + ", resolution=" + str3 + ", size=" + l11 + ", date=" + l12 + ", duration=" + l13 + ", width=" + i12 + ", height=" + i13 + ")";
    }
}
