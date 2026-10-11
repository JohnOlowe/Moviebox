/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class BffMyGroup {
    private final Integer count;
    private final List groups;

    public BffMyGroup(Integer n8, List list2) {
        this.count = n8;
        this.groups = list2;
    }

    public static /* synthetic */ BffMyGroup copy$default(BffMyGroup bffMyGroup, Integer n8, List list2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = bffMyGroup.count;
        }
        if ((n9 &= 2) != 0) {
            list2 = bffMyGroup.groups;
        }
        return bffMyGroup.copy(n8, list2);
    }

    public final Integer component1() {
        return this.count;
    }

    public final List component2() {
        return this.groups;
    }

    public final BffMyGroup copy(Integer n8, List list2) {
        BffMyGroup bffMyGroup = new BffMyGroup(n8, list2);
        return bffMyGroup;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffMyGroup;
        if (!bl2) {
            return false;
        }
        object = (BffMyGroup)object;
        Object object2 = this.count;
        Integer n8 = ((BffMyGroup)object).count;
        bl2 = Intrinsics.c(object2, n8);
        if (!bl2) {
            return false;
        }
        object2 = this.groups;
        object = ((BffMyGroup)object).groups;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final List getGroups() {
        return this.groups;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.count;
        int n10 = 0;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        n8 *= 31;
        List list2 = this.groups;
        if (list2 != null) {
            n10 = ((Object)list2).hashCode();
        }
        return n8 + n10;
    }

    public String toString() {
        Integer n8 = this.count;
        List list2 = this.groups;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffMyGroup(count=");
        stringBuilder.append(n8);
        stringBuilder.append(", groups=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

