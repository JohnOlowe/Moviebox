/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot.adapter;

import kotlin.jvm.internal.Intrinsics;

public final class a {
    private final int a;
    private final String b;

    public a(int n8, String string2) {
        Intrinsics.h(string2, "strVal");
        this.a = n8;
        this.b = string2;
    }

    public final String a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof a;
        if (n8 == 0) {
            return false;
        }
        object = (a)object;
        n8 = this.a;
        int n9 = ((a)object).a;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.b;
        object = ((a)object).b;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a * 31;
        int n9 = this.b.hashCode();
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.a;
        String string2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HistoryVal(type=");
        stringBuilder.append(n8);
        stringBuilder.append(", strVal=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

