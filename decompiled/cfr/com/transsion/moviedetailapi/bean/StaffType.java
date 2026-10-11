/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class StaffType
implements Serializable {
    private final int id;
    private final String name;

    public StaffType(int n8, String string2) {
        this.id = n8;
        this.name = string2;
    }

    public static /* synthetic */ StaffType copy$default(StaffType staffType, int n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = staffType.id;
        }
        if ((n9 &= 2) != 0) {
            string2 = staffType.name;
        }
        return staffType.copy(n8, string2);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final StaffType copy(int n8, String string2) {
        StaffType staffType = new StaffType(n8, string2);
        return staffType;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof StaffType;
        if (n8 == 0) {
            return false;
        }
        object = (StaffType)object;
        n8 = this.id;
        int n9 = ((StaffType)object).id;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.name;
        object = ((StaffType)object).name;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int n8;
        int n9 = this.id * 31;
        String string2 = this.name;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n9 + n8;
    }

    public String toString() {
        int n8 = this.id;
        String string2 = this.name;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StaffType(id=");
        stringBuilder.append(n8);
        stringBuilder.append(", name=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

