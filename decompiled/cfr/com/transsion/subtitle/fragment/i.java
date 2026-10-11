/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import kotlin.jvm.internal.Intrinsics;

public final class i {
    private final String a;
    private final int b;
    private final int c;

    public i(String string2, int n8, int n9) {
        Intrinsics.h(string2, "name");
        this.a = string2;
        this.b = n8;
        this.c = n9;
    }

    public final int a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof i;
        if (n8 == 0) {
            return false;
        }
        object = (i)object;
        String string2 = this.a;
        String string3 = ((i)object).a;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.b;
        int n9 = ((i)object).b;
        if (n8 != n9) {
            return false;
        }
        n8 = this.c;
        int n10 = ((i)object).c;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = this.b;
        n8 = (n8 + n9) * 31;
        n9 = this.c;
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        int n8 = this.b;
        int n9 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubtitleSearchKeyword(name=");
        stringBuilder.append(string2);
        stringBuilder.append(", season=");
        stringBuilder.append(n8);
        stringBuilder.append(", episode=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

