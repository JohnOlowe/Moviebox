/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class FilterVal
implements Serializable {
    public static final int $stable;
    private final String id;
    private final String name;

    public FilterVal(String string2, String string3) {
        Intrinsics.h(string2, "id");
        Intrinsics.h(string3, "name");
        this.id = string2;
        this.name = string3;
    }

    public static /* synthetic */ FilterVal copy$default(FilterVal filterVal, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = filterVal.id;
        }
        if ((n8 &= 2) != 0) {
            string3 = filterVal.name;
        }
        return filterVal.copy(string2, string3);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final FilterVal copy(String string2, String string3) {
        Intrinsics.h(string2, "id");
        Intrinsics.h(string3, "name");
        FilterVal filterVal = new FilterVal(string2, string3);
        return filterVal;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof FilterVal;
        if (!bl2) {
            return false;
        }
        object = (FilterVal)object;
        String string2 = this.id;
        String string3 = ((FilterVal)object).id;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.name;
        object = ((FilterVal)object).name;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int n8 = this.id.hashCode() * 31;
        int n9 = this.name.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.name;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilterVal(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

