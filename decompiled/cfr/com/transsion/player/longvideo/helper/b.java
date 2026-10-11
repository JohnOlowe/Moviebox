/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;

    public b() {
        this(null, null, null, null, null, null, null, null, 0, 0, 0, 0, 4095, null);
    }

    public b(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n8, int n9, int n10, int n11) {
        this.a = string2;
        this.b = string3;
        this.c = string4;
        this.d = string5;
        this.e = string6;
        this.f = string7;
        this.g = string8;
        this.h = string9;
        this.i = n8;
        this.j = n9;
        this.k = n10;
        this.l = n11;
    }

    public /* synthetic */ b(String object, String string2, String string3, String string4, String string5, String string6, String string7, String string8, int n8, int n9, int n10, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        int n13 = n12;
        int n14 = n12 & 1;
        String string16 = null;
        if (n14 != 0) {
            n14 = 0;
            string15 = null;
        } else {
            string15 = object;
        }
        int n15 = n13 & 2;
        if (n15 != 0) {
            n15 = 0;
            string14 = null;
        } else {
            string14 = string2;
        }
        int n16 = n13 & 4;
        if (n16 != 0) {
            n16 = 0;
            string13 = null;
        } else {
            string13 = string3;
        }
        int n17 = n13 & 8;
        if (n17 != 0) {
            n17 = 0;
            string12 = null;
        } else {
            string12 = string4;
        }
        int n18 = n13 & 0x10;
        if (n18 != 0) {
            n18 = 0;
            string11 = null;
        } else {
            string11 = string5;
        }
        int n19 = n13 & 0x20;
        if (n19 != 0) {
            n19 = 0;
            string10 = null;
        } else {
            string10 = string6;
        }
        int n20 = n13 & 0x40;
        if (n20 != 0) {
            n20 = 0;
            string9 = null;
        } else {
            string9 = string7;
        }
        int n21 = n13 & 0x80;
        if (n21 == 0) {
            string16 = string8;
        }
        n21 = n13 & 0x100;
        int n22 = 3;
        n21 = n21 != 0 ? n22 : n8;
        int n23 = n13 & 0x200;
        if (n23 == 0) {
            n22 = n9;
        }
        n23 = n13 & 0x400;
        n23 = n23 != 0 ? 24 : n10;
        n13 = (n13 &= 0x800) != 0 ? 10 : n11;
        object = this;
        string2 = string15;
        string3 = string14;
        string4 = string13;
        string5 = string12;
        string6 = string11;
        string7 = string10;
        string8 = string9;
        n9 = n21;
        n10 = n22;
        n11 = n23;
        n12 = n13;
        this(string15, string14, string13, string12, string11, string10, string9, string16, n21, n22, n23, n13);
    }

    public final String a() {
        return this.f;
    }

    public final String b() {
        return this.g;
    }

    public final int c() {
        return this.k;
    }

    public final int d() {
        return this.j;
    }

    public final String e() {
        return this.c;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof b;
        if (n8 == 0) {
            return false;
        }
        object = (b)object;
        String string2 = this.a;
        String string3 = ((b)object).a;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.b;
        string3 = ((b)object).b;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.c;
        string3 = ((b)object).c;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.d;
        string3 = ((b)object).d;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.e;
        string3 = ((b)object).e;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.f;
        string3 = ((b)object).f;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.g;
        string3 = ((b)object).g;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.h;
        string3 = ((b)object).h;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.i;
        int n9 = ((b)object).i;
        if (n8 != n9) {
            return false;
        }
        n8 = this.j;
        n9 = ((b)object).j;
        if (n8 != n9) {
            return false;
        }
        n8 = this.k;
        n9 = ((b)object).k;
        if (n8 != n9) {
            return false;
        }
        n8 = this.l;
        int n10 = ((b)object).l;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final String f() {
        return this.b;
    }

    public final String g() {
        return this.a;
    }

    public final String h() {
        return this.h;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.a;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.b;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.c;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.d;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.e;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.f;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.g;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.h;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = this.i;
        n9 = (n9 + n10) * 31;
        n10 = this.j;
        n9 = (n9 + n10) * 31;
        n10 = this.k;
        n9 = (n9 + n10) * 31;
        n10 = this.l;
        return n9 + n10;
    }

    public final int i() {
        return this.i;
    }

    public final int j() {
        return this.l;
    }

    public final String k() {
        return this.e;
    }

    public final String l() {
        return this.d;
    }

    public String toString() {
        String string2 = this.a;
        String string3 = this.b;
        String string4 = this.c;
        String string5 = this.d;
        String string6 = this.e;
        String string7 = this.f;
        String string8 = this.g;
        String string9 = this.h;
        int n8 = this.i;
        int n9 = this.j;
        int n10 = this.k;
        int n11 = this.l;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DataOperator(layoutTitle=");
        stringBuilder.append(string2);
        stringBuilder.append(", layoutTips=");
        stringBuilder.append(string3);
        stringBuilder.append(", layoutButton=");
        stringBuilder.append(string4);
        stringBuilder.append(", title=");
        stringBuilder.append(string5);
        stringBuilder.append(", tips=");
        stringBuilder.append(string6);
        stringBuilder.append(", button=");
        stringBuilder.append(string7);
        stringBuilder.append(", buttonIcon=");
        stringBuilder.append(string8);
        stringBuilder.append(", link=");
        stringBuilder.append(string9);
        stringBuilder.append(", normalDelay=");
        stringBuilder.append(n8);
        stringBuilder.append(", fullscreenDelay=");
        stringBuilder.append(n9);
        stringBuilder.append(", displayInterval=");
        stringBuilder.append(n10);
        stringBuilder.append(", showDuration=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

