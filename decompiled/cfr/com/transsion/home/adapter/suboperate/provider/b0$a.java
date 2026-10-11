/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class b0$a {
    private Integer a;
    private List b;

    public b0$a(Integer n8, List list2) {
        Intrinsics.h(list2, "subjects");
        this.a = n8;
        this.b = list2;
    }

    public final Integer a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof b0$a;
        if (!bl2) {
            return false;
        }
        object = (b0$a)object;
        Object object2 = this.a;
        Integer n8 = ((b0$a)object).a;
        bl2 = Intrinsics.c(object2, n8);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object = ((b0$a)object).b;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.a;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        int n10 = ((Object)this.b).hashCode();
        return (n8 *= 31) + n10;
    }

    public String toString() {
        Integer n8 = this.a;
        List list2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MusicRankData(index=");
        stringBuilder.append(n8);
        stringBuilder.append(", subjects=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

