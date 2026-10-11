/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class n {
    private String a;
    private String b;
    private String c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;
    private int i;
    private int j;

    public n() {
        this(null, null, null, 0L, 0L, 0L, 0L, 0L, 0, 0, 1023, null);
    }

    public n(String string2, String string3, String string4, long l8, long l9, long l10, long l11, long l12, int n8, int n9) {
        this.a = string2;
        this.b = string3;
        this.c = string4;
        this.d = l8;
        this.e = l9;
        this.f = l10;
        this.g = l11;
        this.h = l12;
        this.i = n8;
        this.j = n9;
    }

    public /* synthetic */ n(String object, String string2, String string3, long l8, long l9, long l10, long l11, long l12, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        String string4;
        String string5;
        int n11 = n10;
        int n12 = n10 & 1;
        String string6 = null;
        if (n12 != 0) {
            n12 = 0;
            string5 = null;
        } else {
            string5 = object;
        }
        int n13 = n11 & 2;
        if (n13 != 0) {
            n13 = 0;
            string4 = null;
        } else {
            string4 = string2;
        }
        int n14 = n11 & 4;
        if (n14 == 0) {
            string6 = string3;
        }
        n14 = n11 & 8;
        long l13 = 0L;
        long l14 = n14 != 0 ? l13 : l8;
        n14 = n11 & 0x10;
        long l15 = n14 != 0 ? l13 : l9;
        n14 = n11 & 0x20;
        long l16 = n14 != 0 ? l13 : l10;
        n14 = n11 & 0x40;
        long l17 = n14 != 0 ? l13 : l11;
        n14 = n11 & 0x80;
        if (n14 == 0) {
            l13 = l12;
        }
        n14 = n11 & 0x100;
        int n15 = 0;
        n14 = n14 != 0 ? 0 : n8;
        if ((n11 &= 0x200) == 0) {
            n15 = n9;
        }
        object = this;
        string2 = string5;
        string3 = string4;
        n9 = n14;
        n10 = n15;
        this(string5, string4, string6, l14, l15, l16, l17, l13, n14, n15);
    }

    public final int a() {
        return this.j;
    }

    public final long b() {
        return this.g;
    }

    public final long c() {
        return this.h;
    }

    public final String d() {
        return this.a;
    }

    public final String e() {
        return this.b;
    }

    public final long f() {
        return this.e;
    }

    public final long g() {
        return this.d;
    }

    public final String h() {
        return this.c;
    }

    public final long i() {
        return this.f;
    }

    public final int j() {
        return this.i;
    }

    public final void k(int n8) {
        this.j = n8;
    }

    public final void l(long l8) {
        this.g = l8;
    }

    public final void m(long l8) {
        this.h = l8;
    }

    public final void n(String string2) {
        this.b = string2;
    }

    public final void o(long l8) {
        this.e = l8;
    }

    public final void p(long l8) {
        this.d = l8;
    }

    public final void q(String string2) {
        this.c = string2;
    }

    public final void r(long l8) {
        this.f = l8;
    }

    public final void s(int n8) {
        this.i = n8;
    }
}

