/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import kotlin.jvm.internal.Intrinsics;

final class b {
    private final String a;
    private final String b;
    private final String c;

    public b(String string2, String string3, String string4) {
        Intrinsics.h(string2, "hostApi");
        Intrinsics.h(string3, "apiKey");
        Intrinsics.h(string4, "ua");
        this.a = string2;
        this.b = string3;
        this.c = string4;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof b;
        if (!bl2) {
            return false;
        }
        object = (b)object;
        String string2 = this.a;
        String string3 = ((b)object).a;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.b;
        string3 = ((b)object).b;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.c;
        object = ((b)object).c;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = this.b.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.c.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        String string3 = this.b;
        String string4 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OpenSubtitleRequestConfig(hostApi=");
        stringBuilder.append(string2);
        stringBuilder.append(", apiKey=");
        stringBuilder.append(string3);
        stringBuilder.append(", ua=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

