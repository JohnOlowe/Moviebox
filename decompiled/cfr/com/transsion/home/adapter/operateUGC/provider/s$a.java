/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class s$a {
    private Integer a;
    private List b;

    public s$a(Integer n8, List list2) {
        Intrinsics.h(list2, "contentList");
        this.a = n8;
        this.b = list2;
    }

    public final List a() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof s$a;
        if (!bl2) {
            return false;
        }
        object = (s$a)object;
        Object object2 = this.a;
        Integer n8 = ((s$a)object).a;
        bl2 = Intrinsics.c(object2, n8);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object = ((s$a)object).b;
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
        stringBuilder.append(", contentList=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

