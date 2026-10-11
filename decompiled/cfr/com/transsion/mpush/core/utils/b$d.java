/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.utils;

public final class b$d {
    private final int a;
    private final int b;
    private final int c;
    private final int d;

    public b$d(int n8, int n9, int n10, int n11) {
        this.a = n8;
        this.b = n9;
        this.c = n10;
        this.d = n11;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final boolean d() {
        int n8 = this.a;
        int n9 = this.c;
        n8 = n8 >= n9 ? 1 : 0;
        return n8 != 0;
    }

    public final int e() {
        return this.d;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof b$d;
        if (n8 == 0) {
            return false;
        }
        object = (b$d)object;
        n8 = this.a;
        int n9 = ((b$d)object).a;
        if (n8 != n9) {
            return false;
        }
        n8 = this.b;
        n9 = ((b$d)object).b;
        if (n8 != n9) {
            return false;
        }
        n8 = this.c;
        n9 = ((b$d)object).c;
        if (n8 != n9) {
            return false;
        }
        n8 = this.d;
        int n10 = ((b$d)object).d;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a * 31;
        int n9 = this.b;
        n8 = (n8 + n9) * 31;
        n9 = this.c;
        n8 = (n8 + n9) * 31;
        n9 = this.d;
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.a;
        int n9 = this.b;
        int n10 = this.c;
        int n11 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SecondRequestWindow(nowSeconds=");
        stringBuilder.append(n8);
        stringBuilder.append(", offsetSeconds=");
        stringBuilder.append(n9);
        stringBuilder.append(", hashedStartSeconds=");
        stringBuilder.append(n10);
        stringBuilder.append(", seedPriority=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

