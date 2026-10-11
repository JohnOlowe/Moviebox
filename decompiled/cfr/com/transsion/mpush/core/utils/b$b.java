/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.utils;

import kotlin.jvm.internal.Intrinsics;

final class b$b {
    private final String a;
    private final int b;

    public b$b(String string2, int n8) {
        Intrinsics.h(string2, "raw");
        this.a = string2;
        this.b = n8;
    }

    public final int a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof b$b;
        if (n8 == 0) {
            return false;
        }
        object = (b$b)object;
        String string2 = this.a;
        String string3 = ((b$b)object).a;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.b;
        int n9 = ((b$b)object).b;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = this.b;
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        int n8 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DeviceCandidate(raw=");
        stringBuilder.append(string2);
        stringBuilder.append(", priority=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

