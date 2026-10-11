/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Group
implements Serializable {
    private final Integer count;
    private final List groups;

    public Group() {
        this(null, null, 3, null);
    }

    public Group(Integer n8, List list2) {
        Intrinsics.h(list2, "groups");
        this.count = n8;
        this.groups = list2;
    }

    public /* synthetic */ Group(Integer n8, List list2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = 0;
        }
        if ((n9 &= 2) != 0) {
        }
        this(n8, list2);
    }

    public static /* synthetic */ Group copy$default(Group group, Integer n8, List list2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = group.count;
        }
        if ((n9 &= 2) != 0) {
            list2 = group.groups;
        }
        return group.copy(n8, list2);
    }

    public final Integer component1() {
        return this.count;
    }

    public final List component2() {
        return this.groups;
    }

    public final Group copy(Integer n8, List list2) {
        Intrinsics.h(list2, "groups");
        Group group = new Group(n8, list2);
        return group;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Group;
        if (!bl2) {
            return false;
        }
        object = (Group)object;
        Object object2 = this.count;
        Integer n8 = ((Group)object).count;
        bl2 = Intrinsics.c(object2, n8);
        if (!bl2) {
            return false;
        }
        object2 = this.groups;
        object = ((Group)object).groups;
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
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        int n10 = ((Object)this.groups).hashCode();
        return (n8 *= 31) + n10;
    }

    public String toString() {
        Integer n8 = this.count;
        List list2 = this.groups;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Group(count=");
        stringBuilder.append(n8);
        stringBuilder.append(", groups=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

