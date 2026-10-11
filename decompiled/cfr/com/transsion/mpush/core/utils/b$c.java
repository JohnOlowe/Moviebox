/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.utils;

public final class b$c {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;

    public b$c(int n8, int n9, int n10, int n11, int n12) {
        this.a = n8;
        this.b = n9;
        this.c = n10;
        this.d = n11;
        this.e = n12;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.d;
    }

    public final int c() {
        return this.a;
    }

    public final int d() {
        return this.c;
    }

    public final boolean e() {
        int n8 = this.a;
        int n9 = this.d;
        n8 = n8 >= n9 ? 1 : 0;
        return n8 != 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof b$c;
        if (n8 == 0) {
            return false;
        }
        object = (b$c)object;
        n8 = this.a;
        int n9 = ((b$c)object).a;
        if (n8 != n9) {
            return false;
        }
        n8 = this.b;
        n9 = ((b$c)object).b;
        if (n8 != n9) {
            return false;
        }
        n8 = this.c;
        n9 = ((b$c)object).c;
        if (n8 != n9) {
            return false;
        }
        n8 = this.d;
        n9 = ((b$c)object).d;
        if (n8 != n9) {
            return false;
        }
        n8 = this.e;
        int n10 = ((b$c)object).e;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int f() {
        return this.e;
    }

    public int hashCode() {
        int n8 = this.a * 31;
        int n9 = this.b;
        n8 = (n8 + n9) * 31;
        n9 = this.c;
        n8 = (n8 + n9) * 31;
        n9 = this.d;
        n8 = (n8 + n9) * 31;
        n9 = this.e;
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.a;
        int n9 = this.b;
        int n10 = this.c;
        int n11 = this.d;
        int n12 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RequestWindow(nowMinutes=");
        stringBuilder.append(n8);
        stringBuilder.append(", baseStartMinutes=");
        stringBuilder.append(n9);
        stringBuilder.append(", offsetMinutes=");
        stringBuilder.append(n10);
        stringBuilder.append(", hashedStartMinutes=");
        stringBuilder.append(n11);
        stringBuilder.append(", seedPriority=");
        stringBuilder.append(n12);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

