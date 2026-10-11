/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import com.transsion.baseui.util.k;
import kotlin.jvm.internal.Intrinsics;

public final class k$b
extends k {
    private final String a;
    private final Integer b;

    public k$b(String string2, Integer n8) {
        Intrinsics.h(string2, "content");
        super(null);
        this.a = string2;
        this.b = n8;
    }

    public final String a() {
        return this.a;
    }

    public final Integer b() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof k$b;
        if (!bl2) {
            return false;
        }
        object = (k$b)object;
        Object object2 = this.a;
        String string2 = ((k$b)object).a;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object = ((k$b)object).b;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8;
        String string2 = this.a;
        int n9 = string2.hashCode() * 31;
        Integer n10 = this.b;
        if (n10 == null) {
            n8 = 0;
            n10 = null;
        } else {
            n8 = ((Object)n10).hashCode();
        }
        return n9 + n8;
    }

    public String toString() {
        String string2 = this.a;
        Integer n8 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Text(content=");
        stringBuilder.append(string2);
        stringBuilder.append(", textColorRes=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

