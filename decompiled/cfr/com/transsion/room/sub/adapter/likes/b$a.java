/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.likes;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

public final class b$a {
    private final String a;
    private final Fragment b;

    public b$a(String string2, Fragment fragment) {
        Intrinsics.h(string2, "title");
        Intrinsics.h(fragment, "fragment");
        this.a = string2;
        this.b = fragment;
    }

    public final Fragment a() {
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
        boolean bl2 = object instanceof b$a;
        if (!bl2) {
            return false;
        }
        object = (b$a)object;
        Object object2 = this.a;
        String string2 = ((b$a)object).a;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object = ((b$a)object).b;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = this.b.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        Fragment fragment = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TabInfo(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", fragment=");
        stringBuilder.append(fragment);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

