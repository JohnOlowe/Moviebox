/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import kotlin.jvm.internal.Intrinsics;

public final class AdUrlParameterManager$a {
    private final String a;
    private final String b;
    private final String c;

    public AdUrlParameterManager$a(String string2, String string3, String string4) {
        Intrinsics.h(string2, "key");
        Intrinsics.h(string3, "value");
        Intrinsics.h(string4, "type");
        this.a = string2;
        this.b = string3;
        this.c = string4;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AdUrlParameterManager$a;
        if (!bl2) {
            return false;
        }
        object = (AdUrlParameterManager$a)object;
        String string2 = this.a;
        String string3 = ((AdUrlParameterManager$a)object).a;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.b;
        string3 = ((AdUrlParameterManager$a)object).b;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.c;
        object = ((AdUrlParameterManager$a)object).c;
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
        stringBuilder.append("UrlParameterReplaceEntity(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(string3);
        stringBuilder.append(", type=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

