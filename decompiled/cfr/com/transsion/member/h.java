/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.i;
import kotlin.jvm.internal.Intrinsics;

public final class h {
    private final String a;
    private final String b;
    private final String c;
    private final i d;
    private final i e;

    public h(String string2, String string3, String string4, i i8, i i9) {
        Intrinsics.h(string2, "icon");
        Intrinsics.h(string3, "name");
        Intrinsics.h(string4, "showQuestion");
        Intrinsics.h(i8, "basic");
        Intrinsics.h(i9, "pro");
        this.a = string2;
        this.b = string3;
        this.c = string4;
        this.d = i8;
        this.e = i9;
    }

    public final i a() {
        return this.d;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final i d() {
        return this.e;
    }

    public final String e() {
        return this.c;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof h;
        if (!bl2) {
            return false;
        }
        object = (h)object;
        Object object2 = this.a;
        Object object3 = ((h)object).a;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object3 = ((h)object).b;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.c;
        object3 = ((h)object).c;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.d;
        object3 = ((h)object).d;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.e;
        object = ((h)object).e;
        boolean bl3 = Intrinsics.c(object2, object);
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
        n8 = (n8 + n9) * 31;
        n9 = this.d.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.e.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        String string3 = this.b;
        String string4 = this.c;
        i i8 = this.d;
        i i9 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberFeatureUiModel(icon=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", showQuestion=");
        stringBuilder.append(string4);
        stringBuilder.append(", basic=");
        stringBuilder.append(i8);
        stringBuilder.append(", pro=");
        stringBuilder.append(i9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

